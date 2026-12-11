package com.shortestclue;

import static org.junit.Assert.assertEquals;

import java.util.Set;
import net.runelite.api.coords.WorldPoint;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;
import net.runelite.client.plugins.cluescrolls.ClueScrollPlugin;
import net.runelite.client.plugins.cluescrolls.clues.CoordinateClue;
import net.runelite.client.plugins.cluescrolls.clues.CrypticClue;
import net.runelite.client.plugins.cluescrolls.clues.EmoteClue;
import org.junit.Test;

public class ShortestCluePluginTest
{
	@Test
	public void routesToCorrectedClueDestinations()
	{
		ShortestCluePlugin plugin = new ShortestCluePlugin()
		{
			@Override
			public ClueScrollPlugin getClueScrollPlugin()
			{
				return null;
			}
		};

		assertEquals(Set.of(new WorldPoint(3246, 6083, 0)), plugin.computeDestinations(
			CoordinateClue.forLocation(new WorldPoint(2222, 3331, 0))));
		assertEquals(Set.of(new WorldPoint(1934, 4427, 3)), plugin.computeDestinations(
			CrypticClue.forText("The King's magic shouldn't be wasted by me.")));
		assertEquals(Set.of(new WorldPoint(2011, 4712, 1)), plugin.computeDestinations(
			EmoteClue.forText("Dance in Iban's temple. Beware of double agents! Equip Iban's staff, a black mystic top and a black mystic bottom.")));
		assertEquals(Set.of(new WorldPoint(3289, 2787, 0)), plugin.computeDestinations(
			EmoteClue.forText("Yawn in the 7th room of Pyramid Plunder. Beware of double agents! Equip a pharaoh sceptre and a full set of menaphite robes.")));
		assertEquals(Set.of(new WorldPoint(3565, 3289, 0)), plugin.computeDestinations(
			EmoteClue.forText("Do a jig at the barrows chest. Beware of double agents! Equip any full barrows set.")));
	}

	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(ShortestCluePlugin.class);
		RuneLite.main(args);
	}
}