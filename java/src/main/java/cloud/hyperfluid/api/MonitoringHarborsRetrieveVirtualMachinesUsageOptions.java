// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.MetricsRange;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveVirtualMachinesUsage}, immutable: build them with {@link
 * #builder()}.
 */
public final class MonitoringHarborsRetrieveVirtualMachinesUsageOptions {
    private final MetricsRange range;
    private final OffsetDateTime from;
    private final OffsetDateTime to;

    private MonitoringHarborsRetrieveVirtualMachinesUsageOptions(Builder builder) {
        this.range = builder.range;
        this.from = builder.from;
        this.to = builder.to;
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
    public static MonitoringHarborsRetrieveVirtualMachinesUsageOptions none() {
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
        builder.from = from;
        builder.to = to;
        return builder;
    }

    /**
     * Trailing window ending now (default <code>1h</code>). Not combined with <code>from</code>/
     * <code>to</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<MetricsRange> range() {
        return Optional.ofNullable(range);
    }

    /**
     * Start of an explicit window, RFC 3339. Given with <code>to</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> from() {
        return Optional.ofNullable(from);
    }

    /**
     * End of an explicit window, RFC 3339, after <code>from</code>. The window is fitted (read up
     * to now, its newest 30 days, at least one step) and echoed.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> to() {
        return Optional.ofNullable(to);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MonitoringHarborsRetrieveVirtualMachinesUsageOptions that =
                (MonitoringHarborsRetrieveVirtualMachinesUsageOptions) o;
        return Objects.equals(range, that.range)
                && Objects.equals(from, that.from)
                && Objects.equals(to, that.to);
    }

    @Override
    public int hashCode() {
        return Objects.hash(range, from, to);
    }

    @Override
    public String toString() {
        return "MonitoringHarborsRetrieveVirtualMachinesUsageOptions{"
                + "range="
                + range
                + ", from="
                + from
                + ", to="
                + to
                + "}";
    }

    /** Builds {@link MonitoringHarborsRetrieveVirtualMachinesUsageOptions}. */
    public static final class Builder {
        private MetricsRange range;
        private OffsetDateTime from;
        private OffsetDateTime to;

        private Builder() {}

        /**
         * Trailing window ending now (default <code>1h</code>). Not combined with <code>from</code>
         * /<code>to</code>.
         *
         * @param range the value, null to leave it out
         * @return this builder
         */
        public Builder range(MetricsRange range) {
            this.range = range;
            return this;
        }

        /**
         * Start of an explicit window, RFC 3339. Given with <code>to</code>.
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * End of an explicit window, RFC 3339, after <code>from</code>. The window is fitted (read
         * up to now, its newest 30 days, at least one step) and echoed.
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public MonitoringHarborsRetrieveVirtualMachinesUsageOptions build() {
            return new MonitoringHarborsRetrieveVirtualMachinesUsageOptions(this);
        }
    }
}
