#!/usr/bin/env python3
"""Unpacks the Greenfoot project's pictures and sounds into assets/.

    pip install pillow            (and ffmpeg on the PATH, for the sounds)
    python tools/convert_assets.py STRAFER.gfar

Animated GIFs become strips of frames, or one file per frame when they are big. images/index.txt lists every picture:
name|width|height|columns|delays in ms|files. Pictures with Romanian text are there twice, the English one as en:name. Only pictures and sounds that the game's code mentions are taken.
"""
import io, re, subprocess, sys, tempfile, zipfile
from pathlib import Path
from PIL import Image, ImageDraw, ImageFont, ImageSequence
from english import english

ROOT = Path(__file__).resolve().parent.parent
OUT, SND, FNT = ROOT / "assets/images", ROOT / "assets/sounds", ROOT / "assets/fonts"
code = "".join(p.read_text("utf-8") for p in (ROOT / "core/src/strafer").glob("*.java"))
used = lambda n: f'"{n}"' in code
z = zipfile.ZipFile(sys.argv[1])
for d in (OUT, SND, FNT):
    d.mkdir(parents=True, exist_ok=True)
    for f in d.iterdir(): f.unlink()

def save(im, name):
    """Small files, exact colours: a palette when there are at most 256 colours."""
    colours = im.getcolors(256)
    if colours:
        flat = [c for _, c in colours]; look = {c: i for i, c in enumerate(flat)}
        p = Image.new("P", im.size); p.putpalette([v for c in flat for v in c[:3]]); p.putdata([look[c] for c in im.getdata()])
        p.save(OUT / name, optimize=True, transparency=bytes(c[3] for c in flat))
    else: im.save(OUT / name, optimize=True)

lines = []
def add(name, frames, delays):
    w, h = frames[0].size
    base = re.sub(r"[^A-Za-z0-9_-]", "_", name.rsplit(".", 1)[0]) + ("_gif" if name.endswith(".gif") else "")
    if len(frames) > 1 and w * h > 300000:
        columns, files, seen = 1, [], {}
        for i, f in enumerate(frames):
            key = f.tobytes()
            if key not in seen: seen[key] = f"{base}_{i:02}.png"; save(f, seen[key])
            files.append(seen[key])
    else:
        columns = max(1, min(len(frames), 2048 // w)); rows = -(-len(frames) // columns)
        strip = Image.new("RGBA", (w * columns, h * rows))
        for i, f in enumerate(frames): strip.paste(f, (i % columns * w, i // columns * h))
        files = [base + ".png"]; save(strip, files[0])
    lines.append("|".join([name, str(w), str(h), str(columns), ",".join(map(str, delays)), ",".join(files)]))
for info in sorted(z.infolist(), key=lambda i: i.filename):
    m = re.search(r"/images/([^/]+)$", info.filename)
    if not m or not used(m[1]): continue
    name, im = m[1], Image.open(io.BytesIO(z.read(info)))
    frames, delays = [], []
    for f in ImageSequence.Iterator(im):
        a = f.convert("RGBA"); a = Image.composite(a, Image.new("RGBA", a.size), a.getchannel("A").point(lambda v: 255 if v else 0))
        frames.append(a); delays.append(int(f.info.get("duration", 100)) or 100)
    add(name, frames, delays)
    translated = english(name, frames)
    if translated: add("en:" + name, translated, delays if len(translated) == len(frames) else delays[:1])
(OUT / "index.txt").write_text("\n".join(lines) + "\n", "utf-8")

for info in z.infolist():
    m = re.search(r"/sounds/([^/]+)$", info.filename)
    if not m or not used(m[1]): continue
    with tempfile.NamedTemporaryFile(suffix=Path(m[1]).suffix) as t:
        t.write(z.read(info)); t.flush()
        out = SND / (Path(m[1]).stem + ".mp3")
        if m[1].endswith(".mp3"): out.write_bytes(z.read(info))
        else: subprocess.run(["ffmpeg", "-loglevel", "error", "-y", "-i", t.name, "-b:a", "128k", str(out)], check=True)

# letters for the texts on the screen (Liberation Sans, SIL Open Font License)
font = ImageFont.truetype("LiberationSans-Regular.ttf", 21)
sheet = Image.new("RGBA", (16 * 32, 6 * 32)); d = ImageDraw.Draw(sheet); wide = []
for c in range(32, 127):
    i = c - 32; d.text((i % 16 * 32, i // 16 * 32 + 1), chr(c), font=font, fill="white"); wide.append(round(d.textlength(chr(c), font=font)))
sheet.save(FNT / "text.png", optimize=True); (FNT / "text.txt").write_text(",".join(map(str, wide)))
print(len(lines), "pictures,", sum(f.stat().st_size for d in (OUT, SND, FNT) for f in d.iterdir()) // 1024, "KB")
