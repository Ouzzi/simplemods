# Security policy

## Supported versions

Only the newest beta of each Simple mod (currently `v2.0.0-beta.1`, Minecraft 26.3, Fabric) receives fixes. Older
versions, including the CC0 releases before 2.0, are not updated.

## Reporting a vulnerability

Please do **not** open a public issue for security problems. Report them privately through GitHub:
**Security → Report a vulnerability** on this repository (private vulnerability reporting). If that is not available,
open a short issue that only says you have a security report, without details, and you will be contacted.

Useful in a report: the mod and version, Minecraft and loader version, what an attacker can do, and steps to reproduce.
Never post passwords, tokens, server addresses or world files containing personal data in an issue.

## Scope

In scope are the mods in this repository and the tools shipped with them, for example:

- server-side features that a player could abuse (claims, permissions, commands, shops, packets sent by a modified client),
- the built-in web server of Simple Livemap and the data it serves,
- crashes or data loss that a player can trigger on someone else's server or world.

Out of scope: bugs in Minecraft, Fabric or other mods, and problems that need operator or file access to the server.
