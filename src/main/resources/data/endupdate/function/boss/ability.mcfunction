execute as @e[tag=eu_sentinel] at @s if entity @a[distance=..20,gamemode=!creative,gamemode=!spectator] run effect give @a[distance=..10] minecraft:wither 4 1
execute as @e[tag=eu_sentinel] at @s if entity @a[distance=..20,gamemode=!creative,gamemode=!spectator] run particle minecraft:sculk_soul ~ ~1 ~ 4 0.5 4 0.05 150 force
execute as @e[tag=eu_behemoth] at @s if entity @a[distance=..20,gamemode=!creative,gamemode=!spectator] run effect give @s minecraft:speed 4 2
execute as @e[tag=eu_behemoth] at @s if entity @a[distance=..20,gamemode=!creative,gamemode=!spectator] run effect give @a[distance=..8] minecraft:levitation 1 4
execute as @e[tag=eu_behemoth] at @s if entity @a[distance=..20,gamemode=!creative,gamemode=!spectator] run playsound minecraft:entity.ravager.roar hostile @a[distance=..32] ~ ~ ~ 1 0.6
execute as @e[tag=eu_archon] at @s if entity @a[distance=..20,gamemode=!creative,gamemode=!spectator] run tp @s @a[distance=..20,gamemode=!creative,gamemode=!spectator,limit=1,sort=random]
execute as @e[tag=eu_archon] at @s if entity @a[distance=..20,gamemode=!creative,gamemode=!spectator] run effect give @a[distance=..6] minecraft:darkness 4 0
execute as @e[tag=eu_archon] at @s if entity @a[distance=..20,gamemode=!creative,gamemode=!spectator] run summon minecraft:vex ~ ~2 ~ {life_ticks:200}
