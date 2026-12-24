#!/usr/bin/env python3
"""
Deterministic asset generator and validator for the Aincrad mod.
Generates Phase 1 base UI, tier 1 weapons, crystals, and validates all PNGs.
"""

import json
import os
from pathlib import Path
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parent.parent
ASSETS_ROOT = ROOT / "src" / "main" / "resources" / "assets" / "aincrad"
TEX_ROOT = ASSETS_ROOT / "textures"

HANDHELD_ITEMS = {"anneal_blade", "iron_rapier", "kobold_dagger", "elucidator"}
GENERATED_ITEMS = {"col_coin", "healing_crystal", "antidote_crystal", "teleport_crystal", "coat_of_midnight"}
CUBE_BLOCKS = {"city_stone", "dungeon_wall", "boss_door", "teleport_gate", "forge_anvil"}
CROSS_BLOCKS = {"wild_wheat", "azure_blossom", "white_starflower", "berry_bush"}
ALL_BLOCKS = sorted(CUBE_BLOCKS | CROSS_BLOCKS)
ALL_ITEMS = sorted(HANDHELD_ITEMS | GENERATED_ITEMS | CUBE_BLOCKS | CROSS_BLOCKS)

# Domain palettes (hex -> RGBA)
def hex_rgba(h: str, a: int = 255) -> tuple[int, int, int, int]:
    h = h.lstrip("#")
    return (int(h[0:2], 16), int(h[2:4], 16), int(h[4:6], 16), a)

OUTLINE = hex_rgba("#111827")
UI_BG = hex_rgba("#1B2026", 215)
UI_BORDER = hex_rgba("#F4F7FA", 230)
UI_ACCENT = hex_rgba("#38BDF8", 255)

GREEN_CURSOR = hex_rgba("#22C55E")
ORANGE_CURSOR = hex_rgba("#F59E0B")
RED_CURSOR = hex_rgba("#EF4444")

STEEL_LIGHT = hex_rgba("#E2E8F0")
STEEL_MID = hex_rgba("#94A3B8")
STEEL_DARK = hex_rgba("#475569")
GOLD_LIGHT = hex_rgba("#FDE047")
GOLD_MID = hex_rgba("#EAB308")
GOLD_DARK = hex_rgba("#A16207")
WOOD_MID = hex_rgba("#78350F")
WOOD_DARK = hex_rgba("#451A03")


def is_power_of_two(n: int) -> bool:
    return n > 0 and (n & (n - 1)) == 0


def save_png(img: Image.Image, rel_path: str) -> Path:
    out = TEX_ROOT / rel_path
    out.parent.mkdir(parents=True, exist_ok=True)
    img.save(out, "PNG")
    return out


def generate_ui_assets() -> list[str]:
    generated = []

    # 1. HUD Panel (16x16 9-slice base)
    panel = Image.new("RGBA", (16, 16), UI_BG)
    d = ImageDraw.Draw(panel)
    d.rectangle([0, 0, 15, 15], outline=UI_BORDER)
    save_png(panel, "gui/hud_panel.png")
    generated.append("gui/hud_panel.png")

    # 2. HUD Bar Frame (32x16)
    bar = Image.new("RGBA", (32, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(bar)
    d.rectangle([0, 2, 31, 13], fill=UI_BG, outline=UI_BORDER)
    d.line([1, 3, 30, 3], fill=UI_ACCENT)
    save_png(bar, "gui/hud_bar_frame.png")
    generated.append("gui/hud_bar_frame.png")

    # 3. Cursors (16x16 diamond/polygon)
    for name, color in [
        ("cursor_green", GREEN_CURSOR),
        ("cursor_orange", ORANGE_CURSOR),
        ("cursor_red", RED_CURSOR),
    ]:
        c = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
        d = ImageDraw.Draw(c)
        pts = [(8, 2), (14, 8), (8, 14), (2, 8)]
        d.polygon(pts, fill=color, outline=OUTLINE)
        save_png(c, f"gui/{name}.png")
        generated.append(f"gui/{name}.png")

    # 4. GUI Icons (16x16)
    # icon_col
    col = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(col)
    d.ellipse([2, 2, 13, 13], fill=GOLD_MID, outline=OUTLINE)
    d.ellipse([4, 4, 11, 11], fill=GOLD_LIGHT, outline=GOLD_DARK)
    save_png(col, "gui/icon_col.png")
    generated.append("gui/icon_col.png")

    # icon_sword
    sw = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(sw)
    d.line([3, 12, 12, 3], fill=STEEL_LIGHT, width=2)
    d.line([3, 9, 6, 12], fill=GOLD_MID, width=2)
    save_png(sw, "gui/icon_sword.png")
    generated.append("gui/icon_sword.png")

    # icon_party
    pt = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(pt)
    d.ellipse([5, 2, 10, 7], fill=UI_ACCENT, outline=OUTLINE)
    d.rectangle([4, 8, 11, 13], fill=UI_BORDER, outline=OUTLINE)
    save_png(pt, "gui/icon_party.png")
    generated.append("gui/icon_party.png")

    # icon_map
    mp = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(mp)
    d.rectangle([2, 2, 13, 13], fill=UI_BG, outline=UI_ACCENT)
    d.ellipse([6, 6, 9, 9], fill=UI_ACCENT)
    save_png(mp, "gui/icon_map.png")
    generated.append("gui/icon_map.png")

    # icon_stats
    st = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(st)
    d.rectangle([2, 9, 4, 13], fill=UI_ACCENT, outline=OUTLINE)
    d.rectangle([6, 5, 8, 13], fill=UI_BORDER, outline=OUTLINE)
    d.rectangle([10, 2, 12, 13], fill=UI_ACCENT, outline=OUTLINE)
    save_png(st, "gui/icon_stats.png")
    generated.append("gui/icon_stats.png")

    return generated


def draw_sword(blade_light, blade_mid, guard_col, hilt_col) -> Image.Image:
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()
    # Diagonal blade from (13,2) to (5,10)
    for i in range(9):
        x = 13 - i
        y = 2 + i
        px[x, y] = blade_light
        if x - 1 >= 0:
            px[x - 1, y] = blade_mid
        if y + 1 < 16:
            px[x, y + 1] = OUTLINE
    # Crossguard
    for gx, gy in [(3, 9), (4, 10), (5, 11), (6, 12)]:
        px[gx, gy] = guard_col
    # Hilt & Pommel
    px[3, 12] = hilt_col
    px[2, 13] = hilt_col
    px[1, 14] = OUTLINE
    return img


def generate_item_assets() -> list[str]:
    generated = []

    # Tier 1 Weapons
    save_png(draw_sword(STEEL_LIGHT, STEEL_MID, GOLD_MID, WOOD_MID), "item/anneal_blade.png")
    generated.append("item/anneal_blade.png")

    save_png(draw_sword(STEEL_LIGHT, UI_ACCENT, STEEL_DARK, WOOD_DARK), "item/iron_rapier.png")
    generated.append("item/iron_rapier.png")

    # Kobold Dagger (shorter blade)
    dag = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(dag)
    d.line([6, 9, 11, 4], fill=STEEL_LIGHT, width=2)
    d.line([4, 8, 7, 11], fill=STEEL_DARK, width=1)
    d.line([3, 12, 5, 10], fill=WOOD_MID, width=2)
    save_png(dag, "item/kobold_dagger.png")
    generated.append("item/kobold_dagger.png")

    # Crystals (16x16 diamond crystals)
    crystals = [
        ("healing_crystal", hex_rgba("#FCA5A5"), hex_rgba("#EF4444")),
        ("antidote_crystal", hex_rgba("#86EFAC"), hex_rgba("#22C55E")),
        ("teleport_crystal", hex_rgba("#93C5FD"), hex_rgba("#38BDF8")),
    ]
    for name, light, mid in crystals:
        c = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
        d = ImageDraw.Draw(c)
        d.polygon([(8, 1), (13, 8), (8, 14), (3, 8)], fill=mid, outline=OUTLINE)
        d.polygon([(8, 2), (10, 8), (8, 12), (5, 8)], fill=light)
        save_png(c, f"item/{name}.png")
        generated.append(f"item/{name}.png")

    # Col coin item
    col = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(col)
    d.ellipse([2, 2, 13, 13], fill=GOLD_MID, outline=OUTLINE)
    d.ellipse([4, 4, 11, 11], fill=GOLD_LIGHT, outline=GOLD_DARK)
    save_png(col, "item/col_coin.png")
    generated.append("item/col_coin.png")

    # Elucidator (dark obsidian blade with cyan/silver edge)
    save_png(draw_sword(hex_rgba("#CBD5E1"), hex_rgba("#1E293B"), hex_rgba("#334155"), hex_rgba("#0F172A")), "item/elucidator.png")
    generated.append("item/elucidator.png")

    # Coat of Midnight (16x16 dark coat)
    coat = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(coat)
    d.rectangle([4, 2, 11, 13], fill=hex_rgba("#1E293B"), outline=OUTLINE)
    d.rectangle([2, 3, 4, 11], fill=hex_rgba("#334155"), outline=OUTLINE)
    d.rectangle([11, 3, 13, 11], fill=hex_rgba("#334155"), outline=OUTLINE)
    d.line([7, 3, 7, 12], fill=UI_ACCENT)
    save_png(coat, "item/coat_of_midnight.png")
    generated.append("item/coat_of_midnight.png")

    # Death shard particle (16x16 triangular/diamond shard)
    shard = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(shard)
    d.polygon([(8, 1), (13, 8), (8, 14), (3, 8)], fill=hex_rgba("#E0F2FE"), outline=hex_rgba("#38BDF8"))
    save_png(shard, "particle/death_shard.png")
    generated.append("particle/death_shard.png")

    # Skill slash particle (16x16 diagonal arc)
    slash = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(slash)
    d.arc([1, 1, 14, 14], start=210, end=30, fill=UI_ACCENT, width=2)
    save_png(slash, "particle/skill_slash.png")
    generated.append("particle/skill_slash.png")

    # Block textures (16x16)
    block_colors = {
        "city_stone": (hex_rgba("#CBD5E1"), hex_rgba("#94A3B8")),
        "dungeon_wall": (hex_rgba("#475569"), hex_rgba("#334155")),
        "boss_door": (hex_rgba("#78350F"), hex_rgba("#F59E0B")),
        "teleport_gate": (hex_rgba("#1E293B"), hex_rgba("#38BDF8")),
        "forge_anvil": (hex_rgba("#334155"), hex_rgba("#64748B")),
    }
    for b_id, (fill_c, border_c) in block_colors.items():
        b = Image.new("RGBA", (16, 16), fill_c)
        d = ImageDraw.Draw(b)
        d.rectangle([0, 0, 15, 15], outline=border_c)
        save_png(b, f"block/{b_id}.png")
        generated.append(f"block/{b_id}.png")

    # Flora textures (16x16 cross)
    flora_colors = {
        "wild_wheat": (hex_rgba("#22C55E"), hex_rgba("#FDE047")),
        "azure_blossom": (hex_rgba("#15803D"), hex_rgba("#38BDF8")),
        "white_starflower": (hex_rgba("#22C55E"), hex_rgba("#F8FAFC")),
        "berry_bush": (hex_rgba("#166534"), hex_rgba("#EF4444")),
    }
    for f_id, (stem_c, bloom_c) in flora_colors.items():
        fl = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
        d = ImageDraw.Draw(fl)
        d.line([8, 15, 8, 6], fill=stem_c, width=2)
        d.line([5, 12, 8, 9], fill=stem_c, width=1)
        d.line([11, 11, 8, 8], fill=stem_c, width=1)
        d.ellipse([5, 2, 10, 7], fill=bloom_c)
        save_png(fl, f"block/{f_id}.png")
        generated.append(f"block/{f_id}.png")

    # Entity skin textures (64x64 RGBA)
    entity_palettes = {
        "frenzy_boar": (hex_rgba("#78350F"), hex_rgba("#EF4444")),
        "kobold_sentinel": (hex_rgba("#475569"), hex_rgba("#F59E0B")),
        "illfang_kobold_lord": (hex_rgba("#1E293B"), hex_rgba("#EF4444")),
        "merchant_npc": (hex_rgba("#0EA5E9"), hex_rgba("#FDE047")),
        "blacksmith_npc": (hex_rgba("#334155"), hex_rgba("#F97316")),
    }
    for ent_id, (body_c, accent_c) in entity_palettes.items():
        skin = Image.new("RGBA", (64, 64), body_c)
        d = ImageDraw.Draw(skin)
        # Eyes on head front (8,8..16,16)
        d.rectangle([9, 11, 10, 12], fill=accent_c)
        d.rectangle([13, 11, 14, 12], fill=accent_c)
        # Chest accent on torso front (20,20..28,32)
        d.rectangle([21, 22, 26, 25], fill=accent_c)
        save_png(skin, f"entity/{ent_id}.png")
        generated.append(f"entity/{ent_id}.png")

    return generated


def generate_item_jsons() -> None:
    for block_id in ALL_BLOCKS:
        bs_path = ASSETS_ROOT / "blockstates" / f"{block_id}.json"
        bs_path.parent.mkdir(parents=True, exist_ok=True)
        bs_path.write_text(json.dumps({
            "variants": {
                "": {"model": f"aincrad:block/{block_id}"}
            }
        }, indent=2) + "\n", encoding="utf-8")

        bm_path = ASSETS_ROOT / "models" / "block" / f"{block_id}.json"
        bm_path.parent.mkdir(parents=True, exist_ok=True)
        if block_id in CUBE_BLOCKS:
            bm_path.write_text(json.dumps({
                "parent": "minecraft:block/cube_all",
                "textures": {"all": f"aincrad:block/{block_id}"}
            }, indent=2) + "\n", encoding="utf-8")
        else:
            bm_path.write_text(json.dumps({
                "parent": "minecraft:block/cross",
                "textures": {"cross": f"aincrad:block/{block_id}"}
            }, indent=2) + "\n", encoding="utf-8")

    for item_id in ALL_ITEMS:
        item_def_path = ASSETS_ROOT / "items" / f"{item_id}.json"
        item_def_path.parent.mkdir(parents=True, exist_ok=True)
        item_def_path.write_text(json.dumps({
            "model": {
                "type": "minecraft:model",
                "model": f"aincrad:item/{item_id}"
            }
        }, indent=2) + "\n", encoding="utf-8")

        model_path = ASSETS_ROOT / "models" / "item" / f"{item_id}.json"
        model_path.parent.mkdir(parents=True, exist_ok=True)
        if item_id in CUBE_BLOCKS:
            model_path.write_text(json.dumps({
                "parent": f"aincrad:block/{item_id}"
            }, indent=2) + "\n", encoding="utf-8")
        elif item_id in CROSS_BLOCKS:
            model_path.write_text(json.dumps({
                "parent": "minecraft:item/generated",
                "textures": {"layer0": f"aincrad:block/{item_id}"}
            }, indent=2) + "\n", encoding="utf-8")
        else:
            parent = "minecraft:item/handheld" if item_id in HANDHELD_ITEMS else "minecraft:item/generated"
            model_path.write_text(json.dumps({
                "parent": parent,
                "textures": {"layer0": f"aincrad:item/{item_id}"}
            }, indent=2) + "\n", encoding="utf-8")


def validate_assets(expected_files: list[str]) -> bool:
    print("=== Aincrad Asset Validation Report ===")
    all_ok = True
    for rel in expected_files:
        path = TEX_ROOT / rel
        if not path.exists():
            print(f"[FAIL] Missing: {rel}")
            all_ok = False
            continue
        with Image.open(path) as img:
            w, h = img.size
            mode = img.mode
            pixels = list(img.getdata())
            non_empty = sum(1 for p in pixels if len(p) == 4 and p[3] > 0)
            pct = (non_empty / len(pixels)) * 100.0 if pixels else 0.0
            po2 = is_power_of_two(w) and is_power_of_two(h)
            ok = (mode == "RGBA") and po2 and (pct > 0.0)
            status = "OK" if ok else "FAIL"
            if not ok:
                all_ok = False
            print(f"[{status}] {rel} | {w}x{h} | {mode} | non-empty: {pct:.1f}%")

    for item_id in ALL_ITEMS:
        has_def = (ASSETS_ROOT / "items" / f"{item_id}.json").exists()
        has_model = (ASSETS_ROOT / "models" / "item" / f"{item_id}.json").exists()
        tex_rel = f"block/{item_id}.png" if item_id in ALL_BLOCKS else f"item/{item_id}.png"
        has_tex = (TEX_ROOT / tex_rel).exists()
        if not (has_def and has_model and has_tex):
            print(f"[FAIL] Item {item_id} incomplete: def={has_def}, model={has_model}, tex={has_tex}")
            all_ok = False
        else:
            print(f"[OK] Item {item_id}: items/{item_id}.json + models/item/{item_id}.json + textures/{tex_rel}")

    for block_id in ALL_BLOCKS:
        has_bs = (ASSETS_ROOT / "blockstates" / f"{block_id}.json").exists()
        has_bm = (ASSETS_ROOT / "models" / "block" / f"{block_id}.json").exists()
        if not (has_bs and has_bm):
            print(f"[FAIL] Block {block_id} incomplete: blockstate={has_bs}, block_model={has_bm}")
            all_ok = False
        else:
            print(f"[OK] Block {block_id}: blockstates/{block_id}.json + models/block/{block_id}.json")

    print(f"Total textures: {len(expected_files)} | Total items: {len(ALL_ITEMS)} | Status: {'PASS' if all_ok else 'FAIL'}")
    return all_ok


def main() -> int:
    files = []
    files.extend(generate_ui_assets())
    files.extend(generate_item_assets())
    generate_item_jsons()
    ok = validate_assets(files)
    return 0 if ok else 1


if __name__ == "__main__":
    raise SystemExit(main())
