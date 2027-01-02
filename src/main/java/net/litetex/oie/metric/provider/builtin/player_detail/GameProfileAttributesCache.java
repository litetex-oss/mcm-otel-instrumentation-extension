package net.litetex.oie.metric.provider.builtin.player_detail;

import java.util.Map;

import com.mojang.authlib.GameProfile;

import io.opentelemetry.api.common.Attributes;
import net.litetex.oie.external.org.springframework.util.ConcurrentReferenceHashMap;
import net.litetex.oie.metric.CommonAttributeKeys;


public final class GameProfileAttributesCache
{
	private static final Map<GameProfile, Attributes> CACHE =
		new ConcurrentReferenceHashMap<>(16, ConcurrentReferenceHashMap.ReferenceType.WEAK);
	
	public static Attributes get(final GameProfile profile)
	{
		return CACHE.computeIfAbsent(
			profile, _ -> Attributes.builder()
				.put(CommonAttributeKeys.NAME, profile.name())
				.put(CommonAttributeKeys.UUID, profile.id().toString())
				.build());
	}
	
	private GameProfileAttributesCache()
	{
	}
}
