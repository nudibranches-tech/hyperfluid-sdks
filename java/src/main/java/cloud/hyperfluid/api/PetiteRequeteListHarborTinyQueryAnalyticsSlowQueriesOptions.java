// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code listHarborTinyQueryAnalyticsSlowQueries}, immutable: build them
 * with {@link #builder()}.
 */
public final class PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions {
    private final String timeRange;
    private final UUID dataDockId;
    private final Long limit;
    private final String sortBy;

    private PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions(Builder builder) {
        this.timeRange = builder.timeRange;
        this.dataDockId = builder.dataDockId;
        this.limit = builder.limit;
        this.sortBy = builder.sortBy;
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
    public static PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions none() {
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
        builder.limit = limit;
        builder.sortBy = sortBy;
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

    /**
     * Max results (default 10, max 50)
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Sort by: execution_time, peak_memory, bytes_scanned
     *
     * @return the value, empty when unset
     */
    public Optional<String> sortBy() {
        return Optional.ofNullable(sortBy);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions that =
                (PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions) o;
        return Objects.equals(timeRange, that.timeRange)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(limit, that.limit)
                && Objects.equals(sortBy, that.sortBy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timeRange, dataDockId, limit, sortBy);
    }

    @Override
    public String toString() {
        return "PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions{"
                + "timeRange="
                + timeRange
                + ", dataDockId="
                + dataDockId
                + ", limit="
                + limit
                + ", sortBy="
                + sortBy
                + "}";
    }

    /** Builds {@link PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions}. */
    public static final class Builder {
        private String timeRange;
        private UUID dataDockId;
        private Long limit;
        private String sortBy;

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
         * Max results (default 10, max 50)
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Sort by: execution_time, peak_memory, bytes_scanned
         *
         * @param sortBy the value, null to leave it out
         * @return this builder
         */
        public Builder sortBy(String sortBy) {
            this.sortBy = sortBy;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions build() {
            return new PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions(this);
        }
    }
}
