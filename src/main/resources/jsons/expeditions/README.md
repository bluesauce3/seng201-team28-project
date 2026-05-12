# Expedition file format

Create one JSON file per expedition in this folder.

## Required top-level fields
- `id` (string): unique identifier
- `name` (string): shown in expedition selection list
- `introText` (string): scene-setting text before choices
- `description` (string): short summary shown in side panel
- `backgroundImage` (string): resource path from `src/main/resources`, e.g. `Images/old_castle.png`
- `startNodeId` (string): node id where the expedition starts
- `minimumEvents` (number): target number of events for a full run
- `payMultiplier` (number): multiplier for total adventurer pay at expedition start
- `nodes` (array): all narrative nodes in this expedition

## Node format
Each node contains:
- `id` (string)
- `text` (string)
- `backgroundImage` (string)
- `endExpedition` (boolean, optional)
- `options` (array)

## Option format
Each option contains:
- `id` (string)
- `text` (string)
- `staminaCost` (number)
- `nextNodeId` (string, optional fallback path)
- `baseSuccessChance` (number): set to `-1` for no wheel roll
- `stat` (string): usually `Stamina` or `Perception`
- `statWeight` (number): added per stat point
- `minChance` and `maxChance` (number): chance clamps
- `success` object
- `failure` object

## Outcome object format (`success` or `failure`)
- `resultText` (string)
- `goldChange` (number)
- `staminaChange` (number)
- `nextNodeId` (string, optional)
- `endExpedition` (boolean)

## Chance calculation
`finalChance = clamp(baseSuccessChance + (selectedAdventurerStat * statWeight), minChance, maxChance)`

A wheel animation rolls a value from 1-100. If roll <= finalChance, success outcome is used; otherwise failure outcome is used.

## Tip
Use one node per decision moment. Keep each expedition to at least 5 decision events for full-length paths.
