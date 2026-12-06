#!/usr/bin/env bash
# Gradle wrapper startup script for ExpenseTracker
set -e

if command -v gradle >/dev/null 2>&1; then
  exec gradle "$@"
else
  echo "ERROR: 'gradle' command not found on PATH." >&2
  echo "Install Gradle or run via GitHub Actions." >&2
  exit 1
fi
