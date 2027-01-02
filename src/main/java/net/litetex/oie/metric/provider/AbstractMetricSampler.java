package net.litetex.oie.metric.provider;

import java.util.function.Consumer;

import org.apache.commons.lang3.function.TriFunction;

import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.metrics.ObservableMeasurement;
import net.minecraft.server.MinecraftServer;


public abstract class AbstractMetricSampler<M extends ObservableMeasurement> extends BaseMetricSampler
{
	protected final TriFunction<Meter, String, Consumer<M>, AutoCloseable> buildWithCallback;
	
	protected AutoCloseable observable;
	protected MinecraftServer server;
	
	protected AbstractMetricSampler(
		final String name,
		final TriFunction<Meter, String, Consumer<M>, AutoCloseable> buildWithCallback)
	{
		super(name);
		this.buildWithCallback = buildWithCallback;
	}
	
	@Override
	public void register(final Meter meter, final MinecraftServer server)
	{
		if(this.observable != null)
		{
			this.logger.warn("Already registered {}, skipping", this.getClass().getSimpleName());
			return;
		}
		
		this.observable = this.buildWithCallback.apply(meter, this.name, this::doSample);
		this.server = server;
	}
	
	protected void doSample(final M measurement)
	{
		final long startNanos = this.isDebug ? System.nanoTime() : 0;
		try
		{
			this.sample(measurement);
		}
		catch(final Exception ex)
		{
			this.logger.warn("Failed to sample {}", this.name, ex);
		}
		finally
		{
			if(this.isDebug)
			{
				this.logger.debug(
					"Finished sampling {}, took {}ns",
					this.name,
					System.nanoTime() - startNanos);
			}
		}
	}
	
	protected abstract void sample(M measurement);
	
	@Override
	public void close()
	{
		if(this.observable != null)
		{
			try
			{
				this.observable.close();
			}
			catch(final Exception ex)
			{
				this.logger.warn("Failed to close observable", ex);
			}
			this.observable = null;
		}
	}
}
