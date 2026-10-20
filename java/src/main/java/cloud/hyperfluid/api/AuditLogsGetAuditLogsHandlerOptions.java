// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.AuditLogEventType;
import cloud.hyperfluid.models.DataDockType;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code getAuditLogsHandler}, immutable: build them with {@link
 * #builder()}.
 */
public final class AuditLogsGetAuditLogsHandlerOptions {
    private final AuditLogEventType eventType;
    private final DataDockType dataDockType;
    private final UUID dataDockId;
    private final UUID userId;
    private final String startDate;
    private final String endDate;
    private final String resourceId;
    private final String queryId;
    private final String cursor;
    private final Long limit;

    private AuditLogsGetAuditLogsHandlerOptions(Builder builder) {
        this.eventType = builder.eventType;
        this.dataDockType = builder.dataDockType;
        this.dataDockId = builder.dataDockId;
        this.userId = builder.userId;
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.resourceId = builder.resourceId;
        this.queryId = builder.queryId;
        this.cursor = builder.cursor;
        this.limit = builder.limit;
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
    public static AuditLogsGetAuditLogsHandlerOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.eventType = eventType;
        builder.dataDockType = dataDockType;
        builder.dataDockId = dataDockId;
        builder.userId = userId;
        builder.startDate = startDate;
        builder.endDate = endDate;
        builder.resourceId = resourceId;
        builder.queryId = queryId;
        builder.cursor = cursor;
        builder.limit = limit;
        return builder;
    }

    /**
     * Filter by event type
     *
     * @return the value, empty when unset
     */
    public Optional<AuditLogEventType> eventType() {
        return Optional.ofNullable(eventType);
    }

    /**
     * Filter by data-dock type
     *
     * @return the value, empty when unset
     */
    public Optional<DataDockType> dataDockType() {
        return Optional.ofNullable(dataDockType);
    }

    /**
     * Filter by data-dock ID
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> dataDockId() {
        return Optional.ofNullable(dataDockId);
    }

    /**
     * Actor, as a console user id (not an OIDC subject)
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> userId() {
        return Optional.ofNullable(userId);
    }

    /**
     * Start of the time window (ISO 8601). Defaults to 7 days before <code>end_date</code> (or
     * now); the response's <code>window_start</code> says what was applied
     *
     * @return the value, empty when unset
     */
    public Optional<String> startDate() {
        return Optional.ofNullable(startDate);
    }

    /**
     * End of the time window (ISO 8601)
     *
     * @return the value, empty when unset
     */
    public Optional<String> endDate() {
        return Optional.ofNullable(endDate);
    }

    /**
     * Filter to one targeted resource id
     *
     * @return the value, empty when unset
     */
    public Optional<String> resourceId() {
        return Optional.ofNullable(resourceId);
    }

    /**
     * Drill through to one Trino query's raw decisions; reads bronze, so only within its retention
     * window
     *
     * @return the value, empty when unset
     */
    public Optional<String> queryId() {
        return Optional.ofNullable(queryId);
    }

    /**
     * The <code>next_cursor</code> of the previous page, unchanged; omit for the newest page
     *
     * @return the value, empty when unset
     */
    public Optional<String> cursor() {
        return Optional.ofNullable(cursor);
    }

    /**
     * Page size (default 50, clamped to 1..=200)
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AuditLogsGetAuditLogsHandlerOptions that = (AuditLogsGetAuditLogsHandlerOptions) o;
        return Objects.equals(eventType, that.eventType)
                && Objects.equals(dataDockType, that.dataDockType)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(userId, that.userId)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(queryId, that.queryId)
                && Objects.equals(cursor, that.cursor)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                eventType,
                dataDockType,
                dataDockId,
                userId,
                startDate,
                endDate,
                resourceId,
                queryId,
                cursor,
                limit);
    }

    @Override
    public String toString() {
        return "AuditLogsGetAuditLogsHandlerOptions{"
                + "eventType="
                + eventType
                + ", dataDockType="
                + dataDockType
                + ", dataDockId="
                + dataDockId
                + ", userId="
                + userId
                + ", startDate="
                + startDate
                + ", endDate="
                + endDate
                + ", resourceId="
                + resourceId
                + ", queryId="
                + queryId
                + ", cursor="
                + cursor
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link AuditLogsGetAuditLogsHandlerOptions}. */
    public static final class Builder {
        private AuditLogEventType eventType;
        private DataDockType dataDockType;
        private UUID dataDockId;
        private UUID userId;
        private String startDate;
        private String endDate;
        private String resourceId;
        private String queryId;
        private String cursor;
        private Long limit;

        private Builder() {}

        /**
         * Filter by event type
         *
         * @param eventType the value, null to leave it out
         * @return this builder
         */
        public Builder eventType(AuditLogEventType eventType) {
            this.eventType = eventType;
            return this;
        }

        /**
         * Filter by data-dock type
         *
         * @param dataDockType the value, null to leave it out
         * @return this builder
         */
        public Builder dataDockType(DataDockType dataDockType) {
            this.dataDockType = dataDockType;
            return this;
        }

        /**
         * Filter by data-dock ID
         *
         * @param dataDockId the value, null to leave it out
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * Actor, as a console user id (not an OIDC subject)
         *
         * @param userId the value, null to leave it out
         * @return this builder
         */
        public Builder userId(UUID userId) {
            this.userId = userId;
            return this;
        }

        /**
         * Start of the time window (ISO 8601). Defaults to 7 days before <code>end_date</code> (or
         * now); the response's <code>window_start</code> says what was applied
         *
         * @param startDate the value, null to leave it out
         * @return this builder
         */
        public Builder startDate(String startDate) {
            this.startDate = startDate;
            return this;
        }

        /**
         * End of the time window (ISO 8601)
         *
         * @param endDate the value, null to leave it out
         * @return this builder
         */
        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * Filter to one targeted resource id
         *
         * @param resourceId the value, null to leave it out
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * Drill through to one Trino query's raw decisions; reads bronze, so only within its
         * retention window
         *
         * @param queryId the value, null to leave it out
         * @return this builder
         */
        public Builder queryId(String queryId) {
            this.queryId = queryId;
            return this;
        }

        /**
         * The <code>next_cursor</code> of the previous page, unchanged; omit for the newest page
         *
         * @param cursor the value, null to leave it out
         * @return this builder
         */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        /**
         * Page size (default 50, clamped to 1..=200)
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AuditLogsGetAuditLogsHandlerOptions build() {
            return new AuditLogsGetAuditLogsHandlerOptions(this);
        }
    }
}
