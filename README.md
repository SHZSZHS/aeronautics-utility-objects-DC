## Create Aeronautics: Transmission & Linkage for 1.20.1 Forge

This repository contains an unofficial 1.20.1 Forge adaptation of
[Create Aeronautics: Transmission & Linkage](https://github.com/userenxv/aeronautics-utility-objects).

This port not affiliated with or endorsed by the upstream team.

This port has only been partially tested in [DeceasedCraft](https://www.curseforge.com/minecraft/modpacks/deceasedcraft) under 1.20.1 Forge 47.4.10; other modpacks are untested. The game may crash at any time or corrupt saved worlds, so use it with caution and back up your worlds.

Requirements: 

- Minecraft 1.20.1
- Forge 47.4.0
- Create 6.0.8
- Flywheel 1.0.5
- Veil 1.0.0.296
- [Sable-DC](https://github.com/SHZSZHS/sable-DC) 2.0.6
- [Simulated-Project-DC](https://github.com/SHZSZHS/Simulated-Project-DC) 1.3.3
- Java 17

## Upstream README

# Create Aeronautics: Transmission & Linkage

Adds universal joints, hydraulic links, and kinetic conversion bearings for Aeronautics structures.

## Compatibility

Blueprint and tool integrations depend on registry ids and persistent link references, not internal Java
classes. The maintained contract is documented in
[docs/architecture/compatibility-contract.md](docs/architecture/compatibility-contract.md).

## Architecture

The Sable constraint and assembly-move lifecycle is documented in
[docs/architecture/sable-constraint-lifecycle.md](docs/architecture/sable-constraint-lifecycle.md).
Ownership boundaries for the main runtime components are documented in
[docs/architecture/component-ownership.md](docs/architecture/component-ownership.md).

## License

CC BY-NC 4.0. See [LICENSE](LICENSE).
