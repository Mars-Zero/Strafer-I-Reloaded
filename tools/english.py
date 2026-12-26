"""The English version of the pictures that have Romanian text in them. Used by convert_assets.py.

english(name, frames) gives new frames (RGBA), or None for a picture without text. The letters are monogram, by Vinícius
Menézio (CC0), spaced like the original's and with its kind of "a". Big letters are put together from the original ones.
"""
from pathlib import Path
import numpy as np
from PIL import Image, ImageDraw, ImageFont

FONT = ImageFont.truetype(str(Path(__file__).with_name("monogram.ttf")), 16)
YELLOW, PALE, BLACK = (255, 247, 0, 255), (255, 239, 178, 255), (0, 0, 0, 255)
OWN = {"a": ["", "", "", "", "", ".##.", "...#", ".###", "#..#", ".###", "", "", ""]}

def glyph(c):
    if c in OWN: return np.array([[x == "#" for x in r.ljust(4, ".")] for r in OWN[c]])
    im = Image.new("L", (12, 13)); d = ImageDraw.Draw(im); d.fontmode = "1"; d.text((1, -1), c, font=FONT, fill=255)
    a = np.asarray(im) > 0; xs = np.nonzero(a.any(0))[0]
    return a[:, xs[0]:xs[-1] + 1]

def line(s):
    """One line as a bitmap, 13 pixels high: 7 above the line where the letters stand, from row 3 to 9."""
    parts = []
    for c in s: parts += [np.zeros((13, 3), bool)] if c == " " else [glyph(c), np.zeros((13, 1), bool)]
    return np.concatenate(parts[:-1], 1)
BASE = 10                                                         # letters stand on this row

def write(im, s, x, y, kx, ky, colour, centre=False, limit=None):
    """Writes s with its first column at x and its feet at y, every pixel kx by ky big, or narrower if it has to
    fit into `limit` pixels."""
    b = line(s); kx = min(kx, limit / b.shape[1]) if limit else kx; w, h = round(b.shape[1] * kx), round(13 * ky)
    m = Image.fromarray((b * 255).astype(np.uint8)).resize((w, h), 0)
    im.paste(Image.new("RGBA", m.size, colour), (round(x - w / 2 if centre else x), round(y - BASE * ky)), m)

def stars(im, box):
    """Takes yellow letters off the starry sky."""
    a = np.asarray(im).copy(); p = a[box[1]:box[3], box[0]:box[2]]; r, g, b = (p[..., i].astype(int) for i in range(3))
    p[(r > 40) & (r > b)] = BLACK
    return Image.fromarray(a)

def dialog(frames, lines, box):
    """The green speech box: box is its inside; lines are (text, x, feet, kx, ky)."""
    out = []
    for f in frames:
        f = f.copy(); f.paste(f.getpixel((box[2] - 6, box[3] - 6)), box)
        for s, x, y, kx, ky in lines: write(f, s, x, y, kx, ky, BLACK, limit=box[2] - x - 14)
        out.append(f)
    return out

def button(im, lines, colour, k):
    im = im.copy(); im.paste(im.getpixel((3, im.height - 4)), (1, 1, im.width - 1, im.height - 1))
    for s, y in lines: write(im, s, im.width / 2, y, k, k, colour, True)
    return im

def the_end(im):
    """SFARSIT has the T; H, E, N and D are drawn to match."""
    out = Image.new("RGBA", im.size); m = Image.new("L", (im.width * 4, im.height * 4)); d = ImageDraw.Draw(m); T, B, W = 14, 116, 29
    R = lambda *b: d.rectangle([round(v * 4) for v in b], fill=255); P = lambda *p: d.polygon([(x * 4, y * 4) for x, y in p], fill=255)
    def t(x): R(x, T, x + 82, T + W); R(x + 27, T, x + 27 + W, B); return x + 82
    def h(x): R(x, T, x + W, B); R(x + 48, T, x + 48 + W, B); R(x, 51, x + 70, 77); return x + 48 + W
    def e(x): R(x, T, x + W, B); [R(x, y, x + 66, y + 26) for y in (T, 52, B - 26)]; return x + 66
    def n(x): R(x, T, x + W, B); R(x + 52, T, x + 52 + W, B); P((x, T), (x + 32, T), (x + 52 + W, B), (x + 49, B)); return x + 52 + W
    def dd(x):
        d.rounded_rectangle([x * 4, T * 4, (x + 82) * 4, B * 4], 40 * 4, fill=255); R(x, T, x + 40, B); X = (x + W) * 4
        d.rounded_rectangle([X, (T + 27) * 4, (x + 54) * 4, (B - 27) * 4], 14 * 4, fill=0); d.rectangle([X, (T + 27) * 4, X + 40, (B - 27) * 4], fill=0); return x + 82
    x = 10
    for f, gap in ((t, 5), (h, 6), (e, 34), (e, 6), (n, 6), (dd, 0)): x = f(x) + gap
    m = m.resize(im.size, Image.LANCZOS); edge = m.point(lambda v: 255 if v > 20 else 0)
    from PIL import ImageFilter
    out.paste((255, 255, 214, 255), (0, 0), edge.filter(ImageFilter.MaxFilter(3))); out.paste((255, 240, 0, 255), (0, 0), m)
    return out

def you_died(f):
    """TE-AI DUS, with its own E, D, U and I. The Y and the O are drawn on the same 9-pixel grid."""
    f = f.copy(); top, bottom = 100, 215; row = f.crop((300, top, 900, bottom)); red = f.getpixel((330, 120))
    cut = {"E": (88, 134), "I": (276, 299), "D": (368, 412), "U": (436, 481)}
    f.paste(BLACK, (300, top, 900, bottom)); x = 385
    for c in "YOU DIED":
        if c == " ": x += 34; continue
        if c in cut: p = row.crop((cut[c][0], 0, cut[c][1], bottom - top))
        else:
            p = Image.new("RGBA", (46, bottom - top), BLACK); q = ImageDraw.Draw(p); a, b = 13, 90
            if c == "O": q.rectangle((3, a, 42, b), fill=red); q.rectangle((21, a + 17, 24, b - 17), fill=BLACK)
            else: q.rectangle((3, a, 19, a + 42), fill=red); q.rectangle((26, a, 42, a + 42), fill=red); q.rectangle((3, a + 30, 42, a + 45), fill=red); q.rectangle((14, a + 45, 31, b), fill=red)
        f.paste(p, (x, top)); x += p.width + 12
    return f

def english(name, frames):
    one = frames[0]
    if name.startswith("ButonStart"):                             # "Start Joc" becomes "Start", in the middle
        start = one.crop((0, 0, 168, 44)); out = Image.new("RGBA", one.size, one.getpixel((303, 1))); out.paste(start, (68, 0)); return [out]
    if name == "ButonOk.png":
        out = Image.new("RGBA", one.size); write(out, "Continue", 1, 27, 2.6, 2.7, YELLOW, limit=118); return [out]
    if name.startswith("butonMeniuPrincipal"): return [button(one, [("Back to", 42), ("Menu", 88)], YELLOW if name[-5] != "1" else PALE, 5)]
    if name.startswith("butonResume"): return [button(one, [("Back to Game", 66)], YELLOW if name[-5] != "1" else PALE, 5)]
    if name == "meniuPauza.png":
        out = one.copy(); out.paste(one.getpixel((437, 40)), (436, 35, 760, 124)); write(out, "PAUSE", 598, 113, 11, 11, YELLOW, True); return [out]
    if name == "sfarsit.png": return [the_end(one)]
    if name == "FUNDALgameOver.gif":
        out = []
        for f in frames:
            f = you_died(f); f.paste(BLACK, (380, 422, 860, 490)); write(f, "Try again?", 590, 470, 5, 5, YELLOW, True); out.append(f)
        return out
    if name == "reguli1.png":
        out = Image.new("RGBA", one.size); write(out, "Use W A S D or the ARROWS to move the ship", 2, 34, 4.6, 5, YELLOW); write(out, "Use SPACE to fire the plasma cannon", 2, 74, 4.6, 5, YELLOW); return [out]
    if name == "tutorial2.gif":
        out = [stars(f, (0, 80, 1200, 190)) for f in frames]
        for f in out: write(f, "Use W A S D to walk", 600, 172, 9.5, 11, YELLOW, True)
        return out
    if name == "tutorialLaser.png":
        out = stars(one, (0, 30, 1200, 195)); write(out, "Use the ARROWS to aim", 70, 96, 7, 7, YELLOW); write(out, "and SPACE to fire the laser", 70, 177, 7, 7, YELLOW); return [out]
    if name == "tutorialSabie.png":
        out = stars(one, (0, 30, 1200, 145)); write(out, "Use the ARROWS to aim your attack", 70, 72, 6.6, 5, YELLOW, limit=1070); write(out, "and Q to use the sword", 70, 128, 6.6, 5, YELLOW); return [out]
    if name == "introducereDroid.gif":
        return dialog(frames, [("A strange flying object has appeared!", 372, 473, 3.6, 5), ("It looks dangerous, better be careful!", 372, 520, 3, 3.6)], (362, 416, 1058, 546))
    if name == "introducereGoblin.gif":
        return dialog(frames, [("A bizarre Goblin appears out of nowhere!", 376, 446, 3.4, 3.6), ("It has a sharp sword in its hand,", 376, 486, 3.4, 3.6), ("take it out FAST!", 376, 526, 3.4, 3.6)], (362, 416, 1058, 546))
    if name == "introducereQuierres1.gif":
        return dialog(frames, [("This is Quierres, the planet's leader.", 376, 462, 3.6, 4), ("Take his ship to go back home...", 376, 506, 3.6, 4)], (362, 416, 1058, 546))
    if name in ("introducereText.png", "TEXTintroducerePlaneta1.png"):   # long texts lie on their side; the game turns them
        out = Image.new("RGBA", (one.height, one.width))
        if name[0] == "i":
            for i, s in enumerate(("The year is 2420. The InterPlanetary", "Confederation for the Conquest and", "Colonization of Space is at war with the", "people of faraway planets. The ship SG-169",
                                   "carries plasma weapons. On its way to the", "planet Qui-Riez, it flies into an asteroid", "storm....")):
                write(out, s, 22, 4056 + i * 48, 4, 4.4, YELLOW, limit=910)
        else:
            for i, s in enumerate(("An asteroid has damaged your ship,", "and now you are on an unknown planet....")): write(out, s, 20, 1034 + i * 40, 3.6, 4, YELLOW)
        return [out.transpose(Image.ROTATE_270)]
    return None
