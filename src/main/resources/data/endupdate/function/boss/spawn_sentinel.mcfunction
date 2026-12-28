setblock ~ ~ ~ minecraft:air
summon minecraft:wither_skeleton ~0.5 ~ ~0.5 {Tags:["eu_sentinel"],CustomName:"Void Sentinel",PersistenceRequired:1b,Health:300f,DeathLootTable:"endupdate:bosses/sentinel",attributes:[{id:"minecraft:max_health",base:300},{id:"minecraft:attack_damage",base:12},{id:"minecraft:scale",base:1.8},{id:"minecraft:knockback_resistance",base:0.8},{id:"minecraft:follow_range",base:48}],equipment:{mainhand:{id:"minecraft:netherite_sword"}},drop_chances:{mainhand:0.0f}}
bossbar add endupdate:sentinel "Void Sentinel"
bossbar set endupdate:sentinel max 300
bossbar set endupdate:sentinel color purple
particle minecraft:explosion_emitter ~ ~1 ~
playsound minecraft:entity.wither.spawn hostile @a[distance=..48] ~ ~ ~ 1 0.7
