# Wolf Gear Expanded

Give your wolves better armor: six new tiers of wolf armor from copper to netherite, and an easy way to take it off again.

Available for NeoForge, Forge and Fabric.

## Features

- **Six new wolf armor tiers.** Copper, chainmail, iron, gold, diamond and netherite wolf armor, each with its own look on the wolf and in the inventory. The vanilla armadillo wolf armor stays as the first tier and works exactly as before.
- **Familiar recipes.** Craft each tier like the vanilla wolf armor, or upgrade diamond wolf armor to netherite at the smithing table.
- **Durability by material.** Each tier absorbs as much damage as the matching player armor material allows before it breaks.
- **Netherite keeps wolves safe from fire.** A wolf in netherite wolf armor takes no damage from fire or lava.
- **Take armor off by hand.** Sneak and right-click your wolf with an empty hand to take its armor straight into your hand.

## How it works

- **Tiers.** All six tiers work like the vanilla wolf armor: while a wolf wears one, the damage it takes goes to the armor's durability instead of the wolf, except damage that also passes through vanilla wolf armor (such as drowning, starving or magic). When the armor runs out of durability, it breaks. Worn armor shows cracks on the wolf as it gets damaged, as in vanilla. The new tiers cannot be dyed.

  | Tier | Durability | Armor | Toughness | Knockback resistance | Repaired with |
  |---|---|---|---|---|---|
  | Armadillo (vanilla) | 64 | 11 | 0 | 0 | Armadillo scute |
  | Copper | 176 | 4 | 0 | 0 | Copper ingot |
  | Chainmail | 240 | 4 | 0 | 0 | Iron ingot |
  | Iron | 240 | 5 | 0 | 0 | Iron ingot |
  | Gold | 112 | 7 | 0 | 0 | Gold ingot |
  | Diamond | 528 | 11 | 2 | 0 | Diamond |
  | Netherite | 592 | 11 | 3 | 0.1 | Netherite ingot |

- **Recipes.** Copper, chainmail, iron, gold and diamond wolf armor use the same crafting pattern as the vanilla wolf armor, with copper ingots, chains, iron ingots, gold ingots or diamonds in place of armadillo scutes. Netherite wolf armor is made at the smithing table from diamond wolf armor, a netherite upgrade smithing template and a netherite ingot; enchantments, the name and the damage carry over. Each recipe unlocks in the recipe book once you pick up its material.
- **Repairing.** Repair the new tiers in an anvil with their material, or combine two damaged pieces of the same tier, as with player armor. Feeding armadillo scutes to a sitting wolf only repairs the vanilla armadillo wolf armor.
- **Netherite and fire.** While a wolf wears netherite wolf armor, fire, lava, magma blocks, campfires and fireballs do not hurt it, and the armor loses no durability from them. As with Fire Resistance, a sitting wolf still stands up when fire or lava touches it. Netherite wolf armor also survives fire and lava as a dropped item.
- **Putting armor on.** Right-click your tamed adult wolf with any wolf armor, as in vanilla. Only the owner can do this, and only while the wolf wears no armor.
- **Taking armor off.**
  - Sneak and right-click your wolf with an empty main hand: its armor goes straight into your hand, and the wolf does not sit down or stand up.
  - If the wolf wears no armor, sneaking and right-clicking makes it sit or stand as usual.
  - Shears work as in vanilla and now take off every tier.
  - Both ways work for the vanilla armadillo wolf armor too. Only the owner can take armor off; for other players, the wolf behaves as in vanilla.
- **Dropped on death.** A wolf that dies drops its armor, as in vanilla.

## Requirements

| | NeoForge | Forge | Fabric |
|---|---|---|---|
| Minecraft | 1.21.1 | 1.21.1 | 1.21.1 |
| Loader | NeoForge 21.1.1 or newer | Forge 52.0.0 or newer | Fabric Loader 0.15.11 or newer |
| Other | | | Fabric API 0.102.0 or newer |
| Jar | `wolfgearexpanded-neoforge-1.21.1-<version>.jar` | `wolfgearexpanded-forge-1.21.1-<version>.jar` | `wolfgearexpanded-fabric-1.21.1-<version>.jar` |

On Minecraft 1.21.1, NeoForge and Forge are separate loaders that do not run each other's mods, so each has its own jar. Pick the jar that matches your loader.

### Client and server

The mod adds new items, so it must be installed on both the server and every client. Clients without the mod cannot join a server that has it.

In singleplayer, install it in your own game.

## Removing the mod

The world opens normally, but the new wolf armor items are gone: from inventories, containers and the wolves that wore them. Wolves keep the vanilla armadillo wolf armor.

## Compatibility

- **Wolf armor from other mods:** sneaking and right-clicking with an empty hand takes off whatever armor vanilla shears would take off.
- **Other mods that handle right-clicks on wolves:** the new behavior runs inside the vanilla wolf interaction, so a mod that cancels the right-click before it reaches the wolf also skips putting on and taking off armor.

## Building from source

```
./gradlew build
```

The jars are written to `neoforge/build/libs/`, `forge/build/libs/` and `fabric/build/libs/`.

## License

All Rights Reserved. See [LICENSE](LICENSE).
