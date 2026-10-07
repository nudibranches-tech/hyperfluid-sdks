// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listDevWorkstationEgressFlows}, immutable: build them with {@link
 * #builder()}.
 */
public final class DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions {
    private final Long sinceSecs;
    private final String verdict;

    private DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions(Builder builder) {
        this.sinceSecs = builder.sinceSecs;
        this.verdict = builder.verdict;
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
    public static DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.sinceSecs = sinceSecs;
        builder.verdict = verdict;
        return builder;
    }

    /**
     * Lookback window in seconds. Default 900 (15 min), clamped to [<code>MAX_SINCE_SECS</code>].
     *
     * @return the value, empty when unset
     */
    public Optional<Long> sinceSecs() {
        return Optional.ofNullable(sinceSecs);
    }

    /**
     * <code>all</code> (default) | <code>forwarded</code> | <code>dropped</code>. Any other value
     * is a 400.
     *
     * @return the value, empty when unset
     */
    public Optional<String> verdict() {
        return Optional.ofNullable(verdict);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions that =
                (DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions) o;
        return Objects.equals(sinceSecs, that.sinceSecs) && Objects.equals(verdict, that.verdict);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sinceSecs, verdict);
    }

    @Override
    public String toString() {
        return "DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions{"
                + "sinceSecs="
                + sinceSecs
                + ", verdict="
                + verdict
                + "}";
    }

    /** Builds {@link DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions}. */
    public static final class Builder {
        private Long sinceSecs;
        private String verdict;

        private Builder() {}

        /**
         * Lookback window in seconds. Default 900 (15 min), clamped to [<code>MAX_SINCE_SECS</code>
         * ].
         *
         * @param sinceSecs the value, null to leave it out
         * @return this builder
         */
        public Builder sinceSecs(Long sinceSecs) {
            this.sinceSecs = sinceSecs;
            return this;
        }

        /**
         * <code>all</code> (default) | <code>forwarded</code> | <code>dropped</code>. Any other
         * value is a 400.
         *
         * @param verdict the value, null to leave it out
         * @return this builder
         */
        public Builder verdict(String verdict) {
            this.verdict = verdict;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions build() {
            return new DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions(this);
        }
    }
}
