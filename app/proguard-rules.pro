# Git Cheat Sheet — ProGuard / R8 rules.
#
# The app uses reflection-free, pure Kotlin + Compose code, so no keep rules
# are required. This file is kept as a stable extension point for future
# growth and documents why it is intentionally small.

# Compose and AndroidX ship consumer rules; nothing extra is needed.

# Default rules: keep nothing from the (minimized) app code.
