package com.shortestclue;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.runelite.api.coords.WorldPoint;

/**
 * Standing tiles for the NPCs that master-clue cryptic fragments tell you to "speak to".
 *
 * <p>These particular cryptic clues carry a null location in the builtin clue data (RuneLite
 * guides them by highlighting the NPC when it is on screen, not by a fixed tile), so they
 * cannot be pathed to from the clue data alone. {@link ShortestCluePlugin} looks the NPC name
 * up here to turn a "speak to" fragment into a routeable destination.
 *
 * <p>Only talk-to NPCs belong here. Fragments that are solved by killing a roaming monster have
 * no single destination and are deliberately absent, so {@link #resolve} returns {@code null}
 * for them and the plugin simply skips that fragment.
 *
 * <p>Names are matched case-insensitively against whatever {@code getNpc}/{@code getNpcs}
 * returns for the fragment. When a name is missing a {@code log.debug} is emitted so unknown
 * talk-to NPCs can be discovered and added.
 */
final class MasterCrypticNpcLocations
{
	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(MasterCrypticNpcLocations.class);

	private static final Map<String, WorldPoint> LOCATIONS = build();

	private MasterCrypticNpcLocations()
	{
	}

	/**
	 * @param npcName the NPC name a cryptic fragment points at (any case)
	 * @return the NPC's standing tile, or {@code null} if it is not a known talk-to NPC
	 */
	static WorldPoint resolve(String npcName)
	{
		if (npcName == null)
		{
			return null;
		}
		WorldPoint wp = LOCATIONS.get(npcName.toLowerCase(Locale.ROOT).trim());
		if (wp == null)
		{
			log.debug("No master-cryptic location known for NPC '{}'", npcName);
		}
		return wp;
	}

	private static Map<String, WorldPoint> build()
	{
		Map<String, WorldPoint> m = new HashMap<>();
		// Coordinates are each NPC's standing tile (OSRS Wiki map pin), i.e. what
		// getNpc().getWorldLocation() returns. Plane matters: Biblia and Sir Vyvin are upstairs.
		put(m, "Wizard Cromperty", 2684, 3327, 0); // East Ardougne market, NE corner
		put(m, "Abbot Langley", 3052, 3490, 0);    // Edgeville Monastery, ground floor
		put(m, "Jorral", 2436, 3346, 0);           // The Outpost, north of West Ardougne
		put(m, "Biblia", 1616, 3831, 2);           // Arceuus Library, top floor
		put(m, "Ghommal", 2879, 3547, 0);          // Warriors' Guild entrance, Burthorpe
		put(m, "Juna", 3252, 9517, 0);             // Tears of Guthix cave, beneath Lumbridge Swamp
		put(m, "Sir Vyvin", 2984, 3339, 2);        // White Knights' Castle, Falador, upstairs
		put(m, "Key Master", 1310, 1251, 0);       // Cerberus' Lair (instanced template tile)
		put(m, "Piles", 3185, 3934, 0);            // Wilderness Resource Area
		put(m, "Robin", 3676, 3494, 0);            // Port Phasmatys
		put(m, "Lovada", 1487, 3833, 0);           // Lovakengj, SW of the Blast Mine
		put(m, "Logosia", 1633, 3808, 0);          // Arceuus Library, ground floor
		put(m, "Mage of Zamorak", 3259, 3386, 0);  // East Varrock, Zamorak chapel
		put(m, "Ewesey", 1646, 3629, 0);           // Hosidius mess hall kitchen

		// Not mapped on purpose:
		//  - Viggora: the valid instance is player-specific (Curse of the Empty Lord), so there
		//    is no single tile to path to.
		//  - Falo the Bard / Sherlock: separate clue types (FaloTheBardClue / SkillChallengeClue),
		//    handled directly in ShortestCluePlugin, never cryptic fragments.
		return m;
	}

	private static void put(Map<String, WorldPoint> m, String name, int x, int y, int plane)
	{
		m.put(name.toLowerCase(Locale.ROOT), new WorldPoint(x, y, plane));
	}
}
