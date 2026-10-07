// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.MetricsRange;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listContainerAppMetrics}, immutable: build them with {@link
 * #builder()}.
 */
public final class MonitoringListContainerAppMetricsOptions {
    private final MetricsRange range;

    private MonitoringListContainerAppMetricsOptions(Builder builder) {
        this.range = builder.range;
    }

    /**
     * A builder of parameters.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * No parameters.
     *
     * @return empty parameters
     */
    public static MonitoringListContainerAppMetricsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.range = range;
        return builder;
    }

    /**
     * The {@code range} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<MetricsRange> range() {
        return Optional.ofNullable(range);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MonitoringListContainerAppMetricsOptions that =
                (MonitoringListContainerAppMetricsOptions) o;
        return Objects.equals(range, that.range);
    }

    @Override
    public int hashCode() {
        return Objects.hash(range);
    }

    @Override
    public String toString() {
        return "MonitoringListContainerAppMetricsOptions{" + "range=" + range + "}";
    }

    /** Builds {@link MonitoringListContainerAppMetricsOptions}. */
    public static final class Builder {
        private MetricsRange range;

        private Builder() {}

        /**
         * The {@code range} parameter.
         *
         * @param range the value, null to leave it out
         * @return this builder
         */
        public Builder range(MetricsRange range) {
            this.range = range;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public MonitoringListContainerAppMetricsOptions build() {
            return new MonitoringListContainerAppMetricsOptions(this);
        }
    }
}
