setblock ~ ~ ~ minecraft:air
summon minecraft:evoker ~0.5 ~ ~0.5 {Tags:["eu_archon"],CustomName:"Rift Archon",PersistenceRequired:1b,Health:350f,DeathLootTable:"endupdate:bosses/archon",attributes:[{id:"minecraft:max_health",base:350},{id:"minecraft:attack_damage",base:6},{id:"minecraft:scale",base:1.7},{id:"minecraft:knockback_resistance",base:0.8},{id:"minecraft:follow_range",base:48}]}
bossbar add endupdate:archon "Rift Archon"
bossbar set endupdate:archon max 350
bossbar set endupdate:archon color blue
particle minecraft:explosion_emitter ~ ~1 ~
playsound minecraft:entity.wither.spawn hostile @a[distance=..48] ~ ~ ~ 1 0.7
