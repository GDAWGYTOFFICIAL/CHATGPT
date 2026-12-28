setblock ~ ~ ~ minecraft:air
summon minecraft:ravager ~0.5 ~ ~0.5 {Tags:["eu_behemoth"],CustomName:"Shard Behemoth",PersistenceRequired:1b,Health:400f,DeathLootTable:"endupdate:bosses/behemoth",attributes:[{id:"minecraft:max_health",base:400},{id:"minecraft:attack_damage",base:16},{id:"minecraft:scale",base:1.4},{id:"minecraft:knockback_resistance",base:0.8},{id:"minecraft:follow_range",base:48}]}
bossbar add endupdate:behemoth "Shard Behemoth"
bossbar set endupdate:behemoth max 400
bossbar set endupdate:behemoth color pink
particle minecraft:explosion_emitter ~ ~1 ~
playsound minecraft:entity.wither.spawn hostile @a[distance=..48] ~ ~ ~ 1 0.7
