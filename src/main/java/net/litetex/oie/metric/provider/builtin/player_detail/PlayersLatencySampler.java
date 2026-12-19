package net.litetex.oie.metric.provider.builtin.player_detail;

import java.util.Map;
import java.util.stream.Collectors;

import io.opentelemetry.api.common.Attributes;
import net.litetex.oie.metric.measurement.TypedObservableLongMeasurement;
import net.litetex.oie.metric.provider.CachedMetricSampler;
import net.litetex.oie.metric.provider.PausableNullSettingMetricSampler;


public class PlayersLatencySampler extends PausableNullSettingMetricSampler<Long, TypedObservableLongMeasurement>
{
	public PlayersLatencySampler()
	{
		super("players_latency", CachedMetricSampler::typedLongGauge, -1L);
	}
	
	@Override
	protected Map<Attributes, Long> getSamples()
	{
		return this.server.getPlayerList().getPlayers()
			.stream()
			.collect(Collectors.toMap(
				player -> GameProfileAttributesCache.get(player.getGameProfile()),
				player -> (long)player.connection.latency()));
	}
}
