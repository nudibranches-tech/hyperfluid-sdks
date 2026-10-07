// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.UsageSource;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listTimeseriesByPrincipal}, immutable: build them with {@link
 * #builder()}.
 */
public final class TokenUsageListTimeseriesByPrincipalOptions {
    private final MetricsRange range;
    private final UsageSource source;

    private TokenUsageListTimeseriesByPrincipalOptions(Builder builder) {
        this.range = builder.range;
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
    public static TokenUsageListTimeseriesByPrincipalOptions none() {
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
        builder.source = source;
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

    /**
     * The {@code source} parameter.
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
        TokenUsageListTimeseriesByPrincipalOptions that =
                (TokenUsageListTimeseriesByPrincipalOptions) o;
        return Objects.equals(range, that.range) && Objects.equals(source, that.source);
    }

    @Override
    public int hashCode() {
        return Objects.hash(range, source);
    }

    @Override
    public String toString() {
        return "TokenUsageListTimeseriesByPrincipalOptions{"
                + "range="
                + range
                + ", source="
                + source
                + "}";
    }

    /** Builds {@link TokenUsageListTimeseriesByPrincipalOptions}. */
    public static final class Builder {
        private MetricsRange range;
        private UsageSource source;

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
         * The {@code source} parameter.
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
        public TokenUsageListTimeseriesByPrincipalOptions build() {
            return new TokenUsageListTimeseriesByPrincipalOptions(this);
        }
    }
}
