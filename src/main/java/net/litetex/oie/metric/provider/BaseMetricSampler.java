package net.litetex.oie.metric.provider;

import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.metrics.ObservableDoubleMeasurement;
import io.opentelemetry.api.metrics.ObservableLongMeasurement;
import net.litetex.oie.OIE;


public abstract class BaseMetricSampler implements MetricSampler
{
	protected final boolean isDebug;
	protected final Logger logger;
	protected final String name;
	
	protected BaseMetricSampler(
		final String name)
	{
		this.logger = LoggerFactory.getLogger(this.getClass());
		this.isDebug = this.logger.isDebugEnabled();
		this.name = name;
	}
	
	protected static AutoCloseable doubleGauge(
		final Meter meter,
		final String name,
		final Consumer<ObservableDoubleMeasurement> c)
	{
		return meter.gaugeBuilder(buildMetricName(name)).buildWithCallback(c);
	}
	
	protected static AutoCloseable longGauge(
		final Meter meter,
		final String name,
		final Consumer<ObservableLongMeasurement> c)
	{
		return meter.gaugeBuilder(buildMetricName(name)).ofLongs().buildWithCallback(c);
	}
	
	protected static AutoCloseable longCounter(
		final Meter meter,
		final String name,
		final Consumer<ObservableLongMeasurement> c)
	{
		return meter.counterBuilder(buildMetricName(name)).buildWithCallback(c);
	}
	
	protected static String buildMetricName(final String name)
	{
		return OIE.instance().config().metrics().prefix() + name;
	}
	
	protected OIE oie()
	{
		return OIE.instance();
	}
	
	@Override
	public String name()
	{
		return this.name;
	}
}
