<#
  Skrip bantu compile dan run proyek Java Kelompok 20 (Windows PowerShell).
  Otomatis mencari javac/java di PATH; jika belum terdaftar, mencari di ~/.jdks/.

  Contoh pemakaian:
    .\scripts\run.ps1              # membuka menu interaktif
    .\scripts\run.ps1 --verify     # verifikasi otomatis 10/10
    .\scripts\run.ps1 --benchmark  # jalankan benchmark 24 + 32 skenario & ekspor CSV
    .\scripts\run.ps1 --generate   # cetak ringkasan & ekspor dataset 10.000 baris
#>

param(
    [Parameter(ValueFromRemainingArguments = $true)]
    [string[]]$AppArgs
)

$ErrorActionPreference = "Stop"
$RepoRoot = Resolve-Path (Join-Path $PSScriptRoot "..")
Push-Location $RepoRoot

try {
    function Find-JdkTool([string]$ToolName) {
        $cmd = Get-Command $ToolName -ErrorAction SilentlyContinue
        if ($cmd) { return $cmd.Source }

        $jdkRoot = Join-Path $env:USERPROFILE ".jdks"
        if (Test-Path $jdkRoot) {
            $found = Get-ChildItem -Path $jdkRoot -Filter "$ToolName.exe" -Recurse -ErrorAction SilentlyContinue |
                Sort-Object FullName -Descending |
                Select-Object -First 1
            if ($found) { return $found.FullName }
        }

        throw "Tidak menemukan $ToolName. Pastikan JDK 17+ terpasang atau tambahkan bin/ JDK ke PATH."
    }

    $javac = Find-JdkTool "javac"
    $java = Find-JdkTool "java"

    if (-not (Test-Path "out")) {
        New-Item -ItemType Directory -Path "out" | Out-Null
    }

    $srcFiles = Get-ChildItem -Path "src" -Filter "*.java" | ForEach-Object { $_.FullName }
    & $javac -encoding UTF-8 -Xlint:all -d out $srcFiles
    if ($LASTEXITCODE -ne 0) {
        exit $LASTEXITCODE
    }

    & $java -cp out Main @AppArgs
    exit $LASTEXITCODE
}
finally {
    Pop-Location
}
