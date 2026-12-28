execute as @e[tag=eu_sentinel,limit=1] at @s run bossbar set endupdate:sentinel players @a[distance=..64]
execute as @e[tag=eu_sentinel,limit=1] store result bossbar endupdate:sentinel value run data get entity @s Health
execute unless entity @e[tag=eu_sentinel] run bossbar set endupdate:sentinel players
execute as @e[tag=eu_behemoth,limit=1] at @s run bossbar set endupdate:behemoth players @a[distance=..64]
execute as @e[tag=eu_behemoth,limit=1] store result bossbar endupdate:behemoth value run data get entity @s Health
execute unless entity @e[tag=eu_behemoth] run bossbar set endupdate:behemoth players
execute as @e[tag=eu_archon,limit=1] at @s run bossbar set endupdate:archon players @a[distance=..64]
execute as @e[tag=eu_archon,limit=1] store result bossbar endupdate:archon value run data get entity @s Health
execute unless entity @e[tag=eu_archon] run bossbar set endupdate:archon players
