// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code retrieveHarborTinyQueryAnalyticsSummary}, immutable: build them
 * with {@link #builder()}.
 */
public final class PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions {
    private final String timeRange;
    private final UUID dataDockId;

    private PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions(Builder builder) {
        this.timeRange = builder.timeRange;
        this.dataDockId = builder.dataDockId;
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
    public static PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.timeRange = timeRange;
        builder.dataDockId = dataDockId;
        return builder;
    }

    /**
     * Time range: 1h, 6h, 24h, 7d, 30d (default 24h)
     *
     * @return the value, empty when unset
     */
    public Optional<String> timeRange() {
        return Optional.ofNullable(timeRange);
    }

    /**
     * Filter by Data Dock
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> dataDockId() {
        return Optional.ofNullable(dataDockId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions that =
                (PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions) o;
        return Objects.equals(timeRange, that.timeRange)
                && Objects.equals(dataDockId, that.dataDockId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timeRange, dataDockId);
    }

    @Override
    public String toString() {
        return "PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions{"
                + "timeRange="
                + timeRange
                + ", dataDockId="
                + dataDockId
                + "}";
    }

    /** Builds {@link PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions}. */
    public static final class Builder {
        private String timeRange;
        private UUID dataDockId;

        private Builder() {}

        /**
         * Time range: 1h, 6h, 24h, 7d, 30d (default 24h)
         *
         * @param timeRange the value, null to leave it out
         * @return this builder
         */
        public Builder timeRange(String timeRange) {
            this.timeRange = timeRange;
            return this;
        }

        /**
         * Filter by Data Dock
         *
         * @param dataDockId the value, null to leave it out
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions build() {
            return new PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions(this);
        }
    }
}
