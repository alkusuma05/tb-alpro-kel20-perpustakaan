"""
Pembuat 6 grafik perbandingan hasil benchmark Kelompok 20 (Perpustakaan - Tahun Terbit)
dengan gaya hitam-putih / grayscale akademik agar seragam dengan laporan cetak.
Seluruh angka dibaca langsung dari CSV keluaran program Java di folder results/.
"""

import csv
from pathlib import Path
import matplotlib.pyplot as plt
import matplotlib.ticker as ticker

# Lokasi folder relatif terhadap root repositori.
ROOT = Path(__file__).resolve().parent.parent
RESULTS_DIR = ROOT / "results"
CHARTS_DIR = ROOT / "charts"

# Palet hitam-putih kontras tinggi (tanpa warna biru) untuk laporan formal.
WARNA_UTAMA = "#000000"   # hitam pekat (Selection Sort / Linear Search)
WARNA_KEDUA = "#666666"   # abu-abu sedang (Shell Sort / Interpolation Search)
WARNA_BATANG_2 = "#C8C8C8"  # abu-abu muda dengan tepi hitam untuk bar pembanding
WARNA_HIJAU = "#333333"   # abu-abu gelap untuk garis rata-rata / rasio
WARNA_ABU = "#555555"     # abu-abu teks catatan
WARNA_GRID = "#D9D9D9"    # abu-abu tipis garis grid

UKURAN_URUT = [100, 1000, 5000, 10000]
UKURAN_LABEL = ["100", "1.000", "5.000", "10.000"]


def baca_csv(path: Path) -> list[dict[str, str]]:
    """Membaca file CSV ke daftar dictionary sederhana."""
    with path.open(encoding="utf-8", newline="") as f:
        return list(csv.DictReader(f))


def atur_gaya_global() -> None:
    """Mengatur gaya matplotlib hitam-putih bersih dan mudah dibaca."""
    plt.rcParams.update({
        "figure.facecolor": "white",
        "axes.facecolor": "white",
        "axes.edgecolor": "#000000",
        "axes.linewidth": 0.9,
        "axes.titlesize": 11,
        "axes.titleweight": "bold",
        "axes.labelsize": 10,
        "axes.grid": True,
        "grid.color": WARNA_GRID,
        "grid.linewidth": 0.65,
        "grid.linestyle": "--",
        "xtick.labelsize": 9,
        "ytick.labelsize": 9,
        "legend.fontsize": 9,
        "legend.frameon": True,
        "legend.facecolor": "white",
        "legend.edgecolor": "#000000",
        "text.color": "#000000",
        "axes.labelcolor": "#000000",
        "xtick.color": "#000000",
        "ytick.color": "#000000",
        "font.family": "DejaVu Serif",
        "savefig.dpi": 300,
    })


def format_ribuan(val: float, desimal: int = 0) -> str:
    """Format angka gaya Indonesia (titik ribuan, koma desimal)."""
    s = f"{val:,.{desimal}f}"
    return s.replace(",", "_").replace(".", ",").replace("_", ".")


def seri_sorting(rows: list[dict[str, str]], algo: str, kondisi: str, kolom: str) -> list[float]:
    """Mengambil nilai terurut berdasarkan ukuran [100, 1000, 5000, 10000]."""
    peta = {
        int(r["ukuran"]): float(r[kolom])
        for r in rows
        if r["algoritma"] == algo and r["kondisi"] == kondisi
    }
    return [peta[n] for n in UKURAN_URUT]


def seri_searching(rows: list[dict[str, str]], algo: str, posisi: str, kolom: str) -> list[float]:
    """Mengambil nilai terurut berdasarkan ukuran [100, 1000, 5000, 10000]."""
    peta = {
        int(r["ukuran"]): float(r[kolom])
        for r in rows
        if r["algoritma"] == algo and r["posisi_target"] == posisi
    }
    return [peta[n] for n in UKURAN_URUT]


def buat_grafik_sorting_waktu(rows: list[dict[str, str]]) -> None:
    """Grafik 1: Waktu eksekusi Selection Sort vs Shell Sort (kondisi Random)."""
    x = list(range(len(UKURAN_LABEL)))
    sel_ns = seri_sorting(rows, "Selection Sort", "Random", "rata_rata_waktu_ns")
    shl_ns = seri_sorting(rows, "Shell Sort", "Random", "rata_rata_waktu_ns")
    sel_ms = [v / 1_000_000.0 for v in sel_ns]
    shl_ms = [v / 1_000_000.0 for v in shl_ns]
    sel_us = [v / 1_000.0 for v in sel_ns]
    shl_us = [v / 1_000.0 for v in shl_ns]

    fig, axes = plt.subplots(1, 2, figsize=(11.5, 4.6))
    fig.suptitle(
        "Perbandingan Waktu Eksekusi Sorting — Kondisi Random (Rata-rata 7 Run)",
        fontsize=12.5, fontweight="bold", y=0.98,
    )

    ax = axes[0]
    ax.plot(x, sel_ms, marker="o", linestyle="-", linewidth=2.0, color=WARNA_UTAMA, label="Selection Sort")
    ax.plot(x, shl_ms, marker="s", linestyle="--", linewidth=2.0, color=WARNA_KEDUA, label="Shell Sort")
    for xi, yv in zip(x, sel_ms):
        ax.annotate(format_ribuan(yv, 2), (xi, yv), xytext=(-6 if xi == 2 else 0, 10),
                    textcoords="offset points", ha="center", fontsize=8, color=WARNA_UTAMA)
    for xi, yv in zip(x, shl_ms):
        ax.annotate(format_ribuan(yv, 3 if yv < 0.1 else 2), (xi, yv), xytext=(0, -13),
                    textcoords="offset points", ha="center", fontsize=8, color=WARNA_ABU)
    ax.set_title("Skala Linear (ms)")
    ax.set_xlabel("Ukuran Data (n)")
    ax.set_ylabel("Rata-rata Waktu (milidetik)")
    ax.set_xticks(x, UKURAN_LABEL)
    ax.set_ylim(-5.5, max(sel_ms) * 1.18)
    ax.legend(loc="upper left")

    ax = axes[1]
    ax.plot(x, sel_us, marker="o", linestyle="-", linewidth=2.0, color=WARNA_UTAMA, label="Selection Sort")
    ax.plot(x, shl_us, marker="s", linestyle="--", linewidth=2.0, color=WARNA_KEDUA, label="Shell Sort")
    ax.set_yscale("log")
    for xi, yv in zip(x, sel_us):
        ax.annotate(f"{format_ribuan(yv, 0)} µs", (xi, yv), xytext=(0, 8),
                    textcoords="offset points", ha="center", fontsize=7.8, color=WARNA_UTAMA)
    for xi, yv in zip(x, shl_us):
        ax.annotate(f"{format_ribuan(yv, 1)} µs", (xi, yv), xytext=(0, -14),
                    textcoords="offset points", ha="center", fontsize=7.8, color=WARNA_ABU)
    ax.set_title("Skala Logaritmik (µs)")
    ax.set_xlabel("Ukuran Data (n)")
    ax.set_ylabel("Rata-rata Waktu (µs, skala log)")
    ax.set_xticks(x, UKURAN_LABEL)
    ax.set_ylim(0.4, max(sel_us) * 3.5)
    ax.legend(loc="upper left")

    plt.tight_layout(rect=[0, 0.01, 1, 0.93])
    fig.savefig(CHARTS_DIR / "01_sorting_waktu_random.png")
    plt.close(fig)


def buat_grafik_sorting_perbandingan(rows: list[dict[str, str]]) -> None:
    """Grafik 2: Jumlah perbandingan elemen Selection Sort vs Shell Sort (Random)."""
    x = list(range(len(UKURAN_LABEL)))
    sel_cmp = seri_sorting(rows, "Selection Sort", "Random", "perbandingan")
    shl_cmp = seri_sorting(rows, "Shell Sort", "Random", "perbandingan")

    fig, axes = plt.subplots(1, 2, figsize=(11.5, 4.6))
    fig.suptitle(
        "Perbandingan Jumlah Perbandingan Elemen Sorting — Kondisi Random",
        fontsize=12.5, fontweight="bold", y=0.98,
    )

    ax = axes[0]
    lebar = 0.36
    b1 = ax.bar([i - lebar / 2 for i in x], sel_cmp, width=lebar,
                color="#262626", edgecolor="#000000", linewidth=0.8, label="Selection Sort")
    b2 = ax.bar([i + lebar / 2 for i in x], shl_cmp, width=lebar,
                color=WARNA_BATANG_2, edgecolor="#000000", linewidth=0.8, hatch="///", label="Shell Sort")
    ax.set_yscale("log")
    for bar in b1:
        val = bar.get_height()
        ax.annotate(format_ribuan(val), (bar.get_x() + bar.get_width() / 2, val),
                    xytext=(0, 4), textcoords="offset points", ha="center", fontsize=7.3, color="#000000")
    for bar in b2:
        val = bar.get_height()
        ax.annotate(format_ribuan(val), (bar.get_x() + bar.get_width() / 2, val),
                    xytext=(0, 4), textcoords="offset points", ha="center", fontsize=7.3, color="#333333")
    ax.set_title("Jumlah Perbandingan (Skala Log)")
    ax.set_xlabel("Ukuran Data (n)")
    ax.set_ylabel("Jumlah Perbandingan (skala log)")
    ax.set_xticks(x, UKURAN_LABEL)
    ax.set_ylim(200, max(sel_cmp) * 4.0)
    ax.legend(loc="upper left")

    ax = axes[1]
    rasio = [s / h for s, h in zip(sel_cmp, shl_cmp)]
    bars = ax.bar(x, rasio, width=0.52, color="#666666", edgecolor="#000000", linewidth=0.8)
    for bar, r in zip(bars, rasio):
        ax.annotate(f"{format_ribuan(r, 1)}×", (bar.get_x() + bar.get_width() / 2, r),
                    xytext=(0, 5), textcoords="offset points", ha="center", fontsize=9, fontweight="bold")
    ax.set_title("Rasio Perbandingan (Selection ÷ Shell)")
    ax.set_xlabel("Ukuran Data (n)")
    ax.set_ylabel("Kelipatan Penghematan Shell Sort")
    ax.set_xticks(x, UKURAN_LABEL)
    ax.set_ylim(0, max(rasio) * 1.2)
    ax.yaxis.set_major_formatter(ticker.FormatStrFormatter("%d×"))

    plt.tight_layout(rect=[0, 0.01, 1, 0.93])
    fig.savefig(CHARTS_DIR / "02_sorting_perbandingan_random.png")
    plt.close(fig)


def buat_grafik_searching_grid(rows: list[dict[str, str]], kolom: str, judul: str, label_y: str,
                               nama_file: str, desimal: int = 0) -> None:
    """Helper untuk membuat grid 2x2 grafik Searching hitam-putih."""
    posisi_urutan = ["Awal", "Tengah", "Akhir", "Tidak ditemukan"]
    x = list(range(len(UKURAN_LABEL)))

    fig, axes = plt.subplots(2, 2, figsize=(11.4, 7.6), sharex=True)
    fig.suptitle(judul, fontsize=12.5, fontweight="bold", y=0.98)

    for ax, posisi in zip(axes.flat, posisi_urutan):
        y_lin = seri_searching(rows, "Linear Search", posisi, kolom)
        y_itp = seri_searching(rows, "Interpolation Search", posisi, kolom)

        ax.plot(x, y_lin, marker="o", linestyle="-", linewidth=2.0, color=WARNA_UTAMA, label="Linear Search")
        ax.plot(x, y_itp, marker="s", linestyle="--", linewidth=2.0, color=WARNA_KEDUA, label="Interpolation Search")

        batas_atas = max(max(y_lin), max(y_itp), 1.0)
        ax.set_ylim(-batas_atas * 0.18, batas_atas * 1.25)

        for xi, yl, yi in zip(x, y_lin, y_itp):
            dx_l, dx_i = 0, 0
            if abs(yl - yi) < batas_atas * 0.16:
                dy_l = 9 if yl >= yi else -12
                dy_i = -12 if yl >= yi else 9
                if yl >= yi and yi < batas_atas * 0.08:
                    dx_l = -4
            else:
                dy_l, dy_i = 8, 8
            ax.annotate(format_ribuan(yl, desimal), (xi, yl), xytext=(dx_l, dy_l),
                        textcoords="offset points", ha="center", fontsize=7.6, color="#000000")
            ax.annotate(format_ribuan(yi, desimal), (xi, yi), xytext=(dx_i, dy_i),
                        textcoords="offset points", ha="center", fontsize=7.6, color="#444444")

        ax.set_title(f"Target: {posisi}")
        ax.set_xticks(x, UKURAN_LABEL)
        ax.set_ylabel(label_y)

    axes[1, 0].set_xlabel("Ukuran Data (n)")
    axes[1, 1].set_xlabel("Ukuran Data (n)")

    handles, labels = axes[0, 0].get_legend_handles_labels()
    fig.legend(handles, labels, loc="upper center", ncol=2, bbox_to_anchor=(0.5, 0.935))

    plt.tight_layout(rect=[0, 0.01, 1, 0.90])
    fig.savefig(CHARTS_DIR / nama_file)
    plt.close(fig)


def buat_grafik_sorting_asc_desc(rows: list[dict[str, str]]) -> None:
    """Grafik 5: Pengaruh kondisi awal Random, Ascending, Descending (grayscale)."""
    x = list(range(len(UKURAN_LABEL)))
    gaya = [
        ("Selection Sort", "Random", "#000000", "-", "o", "Selection — Random"),
        ("Selection Sort", "Ascending", "#000000", "--", "^", "Selection — Ascending"),
        ("Selection Sort", "Descending", "#000000", ":", "v", "Selection — Descending"),
        ("Shell Sort", "Random", "#777777", "-", "s", "Shell — Random"),
        ("Shell Sort", "Ascending", "#777777", "--", "D", "Shell — Ascending"),
        ("Shell Sort", "Descending", "#777777", ":", "P", "Shell — Descending"),
    ]

    fig, axes = plt.subplots(1, 2, figsize=(12.2, 4.9))
    fig.suptitle(
        "Pengaruh Kondisi Awal Data (Random, Ascending, Descending) pada Sorting",
        fontsize=12.5, fontweight="bold", y=0.98,
    )

    ax = axes[0]
    for algo, kondisi, warna, ls, marker, label in gaya:
        y_us = [v / 1_000.0 for v in seri_sorting(rows, algo, kondisi, "rata_rata_waktu_ns")]
        ax.plot(x, y_us, color=warna, linestyle=ls, marker=marker,
                linewidth=1.8, markersize=5.5, label=label)
    ax.set_yscale("log")
    ax.set_title("Waktu Eksekusi (µs, Skala Log)")
    ax.set_xlabel("Ukuran Data (n)")
    ax.set_ylabel("Rata-rata Waktu (µs)")
    ax.set_xticks(x, UKURAN_LABEL)

    ax = axes[1]
    for algo, kondisi, warna, ls, marker, label in gaya:
        y_cmp = seri_sorting(rows, algo, kondisi, "perbandingan")
        ax.plot(x, y_cmp, color=warna, linestyle=ls, marker=marker,
                linewidth=1.8, markersize=5.5, label=label)
    ax.set_yscale("log")
    ax.set_title("Jumlah Perbandingan (Skala Log)")
    ax.set_xlabel("Ukuran Data (n)")
    ax.set_ylabel("Jumlah Perbandingan")
    ax.set_xticks(x, UKURAN_LABEL)

    handles, labels = axes[0].get_legend_handles_labels()
    fig.legend(handles, labels, loc="upper center", ncol=3, bbox_to_anchor=(0.5, 0.925), fontsize=8.4)

    plt.tight_layout(rect=[0, 0.01, 1, 0.85])
    fig.savefig(CHARTS_DIR / "05_sorting_kondisi_asc_desc.png")
    plt.close(fig)


def buat_grafik_distribusi_tahun(rows_dist: list[dict[str, str]]) -> None:
    """Grafik 6: Distribusi frekuensi 37 tahun terbit pada 10.000 data (hitam-putih)."""
    tahun = [int(r["tahun_terbit"]) for r in rows_dist]
    frek = [int(r["frekuensi"]) for r in rows_dist]
    rata = sum(frek) / len(frek)
    idx_min = frek.index(min(frek))
    idx_max = frek.index(max(frek))

    warna_bar = [
        "#000000" if i == idx_max else ("#D9D9D9" if i == idx_min else "#808080")
        for i in range(len(tahun))
    ]

    fig, ax = plt.subplots(figsize=(11.6, 4.4))
    ax.bar(tahun, frek, color=warna_bar, width=0.78, edgecolor="#000000", linewidth=0.55)
    ax.axhline(rata, color="#000000", linestyle="--", linewidth=1.5,
               label=f"Rata-rata ({format_ribuan(rata, 1)} buku/tahun)")

    ax.annotate(
        f"Tertinggi\n{tahun[idx_max]}: {frek[idx_max]}",
        xy=(tahun[idx_max], frek[idx_max]),
        xytext=(tahun[idx_max] - 2.6, frek[idx_max] + 22),
        arrowprops=dict(arrowstyle="->", color="#000000", lw=1.1),
        ha="center", fontsize=8.2, fontweight="bold", color="#000000",
    )
    ax.annotate(
        f"Terendah\n{tahun[idx_min]}: {frek[idx_min]}",
        xy=(tahun[idx_min], frek[idx_min]),
        xytext=(tahun[idx_min], frek[idx_min] + 74),
        arrowprops=dict(arrowstyle="->", color="#000000", lw=1.1),
        ha="center", fontsize=8.2, fontweight="bold", color="#000000",
    )

    ax.set_title("Distribusi Frekuensi Data Tahun Terbit Buku (n = 10.000, Random(42))", pad=12)
    ax.set_xlabel("Tahun Terbit")
    ax.set_ylabel("Jumlah Buku (Frekuensi)")
    ax.set_xticks(tahun[::2])
    ax.set_xlim(min(tahun) - 0.8, max(tahun) + 0.8)
    ax.set_ylim(0, max(frek) * 1.32)
    ax.legend(loc="upper center", bbox_to_anchor=(0.5, 0.99))

    plt.tight_layout(rect=[0, 0.01, 1, 1])
    fig.savefig(CHARTS_DIR / "06_distribusi_tahun_terbit.png")
    plt.close(fig)


def main() -> None:
    CHARTS_DIR.mkdir(parents=True, exist_ok=True)
    atur_gaya_global()

    rows_sort = baca_csv(RESULTS_DIR / "sorting_summary.csv")
    rows_search = baca_csv(RESULTS_DIR / "searching_summary.csv")
    rows_dist = baca_csv(RESULTS_DIR / "distribusi_tahun_10000.csv")

    buat_grafik_sorting_waktu(rows_sort)
    buat_grafik_sorting_perbandingan(rows_sort)
    buat_grafik_searching_grid(
        rows_search,
        kolom="rata_rata_waktu_ns",
        judul="Perbandingan Waktu Eksekusi Searching — Linear vs Interpolation Search",
        label_y="Rata-rata Waktu (ns)",
        nama_file="03_searching_waktu.png",
        desimal=1,
    )
    buat_grafik_searching_grid(
        rows_search,
        kolom="perbandingan",
        judul="Perbandingan Jumlah Perbandingan Searching — Linear vs Interpolation Search",
        label_y="Jumlah Perbandingan",
        nama_file="04_searching_perbandingan.png",
        desimal=0,
    )
    buat_grafik_sorting_asc_desc(rows_sort)
    buat_grafik_distribusi_tahun(rows_dist)

    print("Berhasil membuat 6 grafik hitam-putih di folder:", CHARTS_DIR)


if __name__ == "__main__":
    main()
