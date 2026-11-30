package com.shortestclue;

import net.runelite.api.coords.WorldPoint;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class MasterCrypticNpcLocationsTest
{
	@Test
	public void resolvesKnownNpc()
	{
		assertEquals(new WorldPoint(2684, 3327, 0), MasterCrypticNpcLocations.resolve("Wizard Cromperty"));
	}

	@Test
	public void resolveIsCaseInsensitiveAndTrims()
	{
		WorldPoint expected = new WorldPoint(1646, 3629, 0);
		assertEquals(expected, MasterCrypticNpcLocations.resolve("ewesey"));
		assertEquals(expected, MasterCrypticNpcLocations.resolve("EWESEY"));
		assertEquals(expected, MasterCrypticNpcLocations.resolve("  Ewesey  "));
	}

	@Test
	public void keepsUpstairsPlane()
	{
		// Sir Vyvin is upstairs in the White Knights' Castle; a plane-0 answer would misroute.
		assertEquals(2, MasterCrypticNpcLocations.resolve("Sir Vyvin").getPlane());
		assertEquals(2, MasterCrypticNpcLocations.resolve("Biblia").getPlane());
	}

	@Test
	public void returnsNullForPlayerSpecificOrUnknownNpc()
	{
		// Viggora's valid instance is player-specific, so it is deliberately not mapped.
		assertNull(MasterCrypticNpcLocations.resolve("Viggora"));
		assertNull(MasterCrypticNpcLocations.resolve("Some Monster That Is Not A Talk-To NPC"));
		assertNull(MasterCrypticNpcLocations.resolve(null));
	}
}
