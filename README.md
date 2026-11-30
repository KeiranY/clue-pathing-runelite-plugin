# Shortest Clue RuneLite Plugin

![image](https://img.shields.io/endpoint?url=https://api.runelite.net/pluginhub/shields/installs/plugin/shortest-clue)
![image](https://img.shields.io/endpoint?url=https://api.runelite.net/pluginhub/shields/rank/plugin/shortest-clue)

A RuneLite plugin that integrates with the Shortest Path plugin to find and display the shortest path to your current clue scroll location.

- Automatically detects your current clue scroll step.
- Calculates and sends the shortest path to the clue location using the Shortest Path plugin.
- Handles master-clue three-fragment steps: all three cryptic fragments are sent as targets,
  so Shortest Path routes to the nearest one. As each fragment is collected the remaining
  fragments are re-routed. "Speak to NPC" fragments (which carry no fixed tile in the clue
  data) are resolved by NPC name; "kill a monster" fragments have no single destination and
  are skipped.
