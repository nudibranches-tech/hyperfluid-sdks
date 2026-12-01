// this file is @generated
package cloud.hyperfluid.api;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code listHarborTinyQueryAnalyticsSlowQueries}, immutable: build them
 * with {@link #builder()}.
 */
public final class PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions {
    private final String timeRange;
    private final OffsetDateTime from;
    private final OffsetDateTime to;
    private final UUID dataDockId;
    private final Long limit;
    private final String sortBy;

    private PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions(Builder builder) {
        this.timeRange = builder.timeRange;
        this.from = builder.from;
        this.to = builder.to;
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
        builder.from = from;
        builder.to = to;
        builder.dataDockId = dataDockId;
        builder.limit = limit;
        builder.sortBy = sortBy;
        return builder;
    }

    /**
     * Trailing window: 1h, 6h, 24h, 7d, 30d (default 24h). Not combined with <code>from</code>/
     * <code>to</code>
     *
     * @return the value, empty when unset
     */
    public Optional<String> timeRange() {
        return Optional.ofNullable(timeRange);
    }

    /**
     * Start of an explicit window, RFC 3339. Given with <code>to</code>
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> from() {
        return Optional.ofNullable(from);
    }

    /**
     * End of an explicit window (exclusive), RFC 3339, after <code>from</code>, used as sent.
     * <code>from</code> is fitted to the newest 30 days before it and to at least one step
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> to() {
        return Optional.ofNullable(to);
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
                && Objects.equals(from, that.from)
                && Objects.equals(to, that.to)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(limit, that.limit)
                && Objects.equals(sortBy, that.sortBy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timeRange, from, to, dataDockId, limit, sortBy);
    }

    @Override
    public String toString() {
        return "PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions{"
                + "timeRange="
                + timeRange
                + ", from="
                + from
                + ", to="
                + to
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
        private OffsetDateTime from;
        private OffsetDateTime to;
        private UUID dataDockId;
        private Long limit;
        private String sortBy;

        private Builder() {}

        /**
         * Trailing window: 1h, 6h, 24h, 7d, 30d (default 24h). Not combined with <code>from</code>/
         * <code>to</code>
         *
         * @param timeRange the value, null to leave it out
         * @return this builder
         */
        public Builder timeRange(String timeRange) {
            this.timeRange = timeRange;
            return this;
        }

        /**
         * Start of an explicit window, RFC 3339. Given with <code>to</code>
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * End of an explicit window (exclusive), RFC 3339, after <code>from</code>, used as sent.
         * <code>from</code> is fitted to the newest 30 days before it and to at least one step
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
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
