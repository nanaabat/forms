#!/usr/bin/env bash
# Compile Form.java and start the form-filling CLI.
set -euo pipefail
cd "$(dirname "$0")"
javac Form.java
exec java Form
