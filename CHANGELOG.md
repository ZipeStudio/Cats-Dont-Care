v1.0.1:
### Changes
- Changed carpet detection to use `instanceof`, improving compatibility with all carpets and carpet-like blocks from other mods that use `CarpetBlock` type.
- Simplified datapack customization by merging cozy spot definitions into a single `cozy_spots.json` tag file.
- Blocks added to `cozy_spots.json` are now automatically recognized by both cat sitting and sleeping behaviors.
- Cats no longer pile onto the same cozy spot — only one cat rests per block, and others settle on a neighbouring block instead.

### Fixes
- Fixed an entity ticking crash where villagers tried to claim cozy spots (barrels, furnaces, hay blocks) as their bed and crashed reading the `occupied` property those blocks do not have. The blocks were being added to the vanilla `#minecraft:beds` tag. (#1)

### Internal
- Cozy spots are no longer injected into the vanilla `#minecraft:beds` tag. Cat sitting and sleeping now read the `cats_dont_care:cozy_spots` tag directly through mixins on `CatSitOnBlockGoal` and `CatLieOnBedGoal`, leaving villager bed logic untouched.
- Added `CozySpotOccupancy` helper for the per-block occupancy check shared by both goals.