package net.litetex.oie.metric.provider.builtin;

import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.metrics.ObservableLongMeasurement;
import net.litetex.oie.metric.CommonAttributeKeys;
import net.litetex.oie.metric.provider.AbstractMetricSampler;
import net.litetex.oie.metric.provider.BaseMetricSampler;
import net.minecraft.server.level.ServerLevel;


public class OnlinePlayersSampler extends AbstractMetricSampler<ObservableLongMeasurement>
{
	public OnlinePlayersSampler()
	{
		super("online_players", BaseMetricSampler::longGauge);
	}
	
	@Override
	protected void sample(final ObservableLongMeasurement measurement)
	{
		for(final ServerLevel world : this.server.getAllLevels())
		{
			measurement.record(
				world.players().size(),
				Attributes.of(
					CommonAttributeKeys.WORLD,
					this.oie().formatWorldName(world)));
		}
	}
}
