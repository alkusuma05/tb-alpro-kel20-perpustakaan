#!/usr/bin/env bash
set -euo pipefail

# Skrip bantu compile dan run proyek Java Kelompok 20 (Linux / macOS / Colab).
# Contoh pemakaian:
#   ./scripts/run.sh
#   ./scripts/run.sh --verify
#   ./scripts/run.sh --benchmark

REPO_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$REPO_ROOT"

mkdir -p out
javac -encoding UTF-8 -Xlint:all -d out src/*.java
java -cp out Main "$@"
