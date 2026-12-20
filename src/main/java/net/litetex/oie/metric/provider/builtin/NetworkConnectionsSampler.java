package net.litetex.oie.metric.provider.builtin;

import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.metrics.ObservableLongMeasurement;
import net.litetex.oie.metric.CommonAttributeKeys;
import net.litetex.oie.metric.provider.AbstractMetricSampler;
import net.litetex.oie.metric.provider.BaseMetricSampler;


public class NetworkConnectionsSampler extends AbstractMetricSampler<ObservableLongMeasurement>
{
	public NetworkConnectionsSampler()
	{
		super("network_connections", BaseMetricSampler::longGauge);
	}
	
	@Override
	protected void sample(final ObservableLongMeasurement measurement)
	{
		measurement.record(
			this.server.getConnection().getConnections().size(),
			Attributes.of(CommonAttributeKeys.VARIANT, "current"));
	}
}
