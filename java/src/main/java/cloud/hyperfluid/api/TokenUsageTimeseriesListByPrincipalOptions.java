// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.UsageSource;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listByPrincipal}, immutable: build them with {@link #builder()}.
 */
public final class TokenUsageTimeseriesListByPrincipalOptions {
    private final MetricsRange range;
    private final OffsetDateTime from;
    private final OffsetDateTime to;
    private final UsageSource source;

    private TokenUsageTimeseriesListByPrincipalOptions(Builder builder) {
        this.range = builder.range;
        this.from = builder.from;
        this.to = builder.to;
        this.source = builder.source;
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
    public static TokenUsageTimeseriesListByPrincipalOptions none() {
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
        builder.source = source;
        return builder;
    }

    /**
     * Trailing window ending now. Not combined with <code>from</code>/<code>to</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<MetricsRange> range() {
        return Optional.ofNullable(range);
    }

    /**
     * Start of the window, RFC 3339. Given with <code>to</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> from() {
        return Optional.ofNullable(from);
    }

    /**
     * End of the window (exclusive), RFC 3339, after <code>from</code>. The window is fitted (read
     * up to now, its newest 400 days) and echoed by the answer.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> to() {
        return Optional.ofNullable(to);
    }

    /**
     * Force a store. Without it, the live one answers when it still holds the whole window, the
     * hourly rollup otherwise.
     *
     * @return the value, empty when unset
     */
    public Optional<UsageSource> source() {
        return Optional.ofNullable(source);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TokenUsageTimeseriesListByPrincipalOptions that =
                (TokenUsageTimeseriesListByPrincipalOptions) o;
        return Objects.equals(range, that.range)
                && Objects.equals(from, that.from)
                && Objects.equals(to, that.to)
                && Objects.equals(source, that.source);
    }

    @Override
    public int hashCode() {
        return Objects.hash(range, from, to, source);
    }

    @Override
    public String toString() {
        return "TokenUsageTimeseriesListByPrincipalOptions{"
                + "range="
                + range
                + ", from="
                + from
                + ", to="
                + to
                + ", source="
                + source
                + "}";
    }

    /** Builds {@link TokenUsageTimeseriesListByPrincipalOptions}. */
    public static final class Builder {
        private MetricsRange range;
        private OffsetDateTime from;
        private OffsetDateTime to;
        private UsageSource source;

        private Builder() {}

        /**
         * Trailing window ending now. Not combined with <code>from</code>/<code>to</code>.
         *
         * @param range the value, null to leave it out
         * @return this builder
         */
        public Builder range(MetricsRange range) {
            this.range = range;
            return this;
        }

        /**
         * Start of the window, RFC 3339. Given with <code>to</code>.
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * End of the window (exclusive), RFC 3339, after <code>from</code>. The window is fitted
         * (read up to now, its newest 400 days) and echoed by the answer.
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
            return this;
        }

        /**
         * Force a store. Without it, the live one answers when it still holds the whole window, the
         * hourly rollup otherwise.
         *
         * @param source the value, null to leave it out
         * @return this builder
         */
        public Builder source(UsageSource source) {
            this.source = source;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public TokenUsageTimeseriesListByPrincipalOptions build() {
            return new TokenUsageTimeseriesListByPrincipalOptions(this);
        }
    }
}
