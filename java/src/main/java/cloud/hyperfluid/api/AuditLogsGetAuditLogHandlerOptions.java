// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code getAuditLogHandler}, immutable: build them with {@link #builder()}.
 */
public final class AuditLogsGetAuditLogHandlerOptions {
    private final String kind;
    private final String source;
    private final UUID userId;
    private final UUID serviceAccountId;
    private final Boolean platform;
    private final String from;
    private final String to;
    private final String cursor;
    private final Long limit;

    private AuditLogsGetAuditLogHandlerOptions(Builder builder) {
        this.kind = builder.kind;
        this.source = builder.source;
        this.userId = builder.userId;
        this.serviceAccountId = builder.serviceAccountId;
        this.platform = builder.platform;
        this.from = builder.from;
        this.to = builder.to;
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
    public static AuditLogsGetAuditLogHandlerOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.kind = kind;
        builder.source = source;
        builder.userId = userId;
        builder.serviceAccountId = serviceAccountId;
        builder.platform = platform;
        builder.from = from;
        builder.to = to;
        builder.cursor = cursor;
        builder.limit = limit;
        return builder;
    }

    /**
     * <code>query</code> or <code>event</code>; anything else is a 400
     *
     * @return the value, empty when unset
     */
    public Optional<String> kind() {
        return Optional.ofNullable(kind);
    }

    /**
     * <code>trino</code> | <code>s3-gateway</code> | <code>console</code> | a data-dock type;
     * unknown matches nothing, empty is a 400
     *
     * @return the value, empty when unset
     */
    public Optional<String> source() {
        return Optional.ofNullable(source);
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
     * Actor, as a console service_accounts id; ignored if <code>user_id</code> is also set
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> serviceAccountId() {
        return Optional.ofNullable(serviceAccountId);
    }

    /**
     * Actor: all of the platform's own provisioned clients in this org; ignored if <code>user_id
     * </code> or <code>service_account_id</code> is set
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> platform() {
        return Optional.ofNullable(platform);
    }

    /**
     * Start of the time window (ISO 8601). Defaults to 7 days before <code>to</code> (or now); the
     * response's <code>window_start</code> says what was applied
     *
     * @return the value, empty when unset
     */
    public Optional<String> from() {
        return Optional.ofNullable(from);
    }

    /**
     * End of the time window (ISO 8601)
     *
     * @return the value, empty when unset
     */
    public Optional<String> to() {
        return Optional.ofNullable(to);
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
        AuditLogsGetAuditLogHandlerOptions that = (AuditLogsGetAuditLogHandlerOptions) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(source, that.source)
                && Objects.equals(userId, that.userId)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(platform, that.platform)
                && Objects.equals(from, that.from)
                && Objects.equals(to, that.to)
                && Objects.equals(cursor, that.cursor)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                kind, source, userId, serviceAccountId, platform, from, to, cursor, limit);
    }

    @Override
    public String toString() {
        return "AuditLogsGetAuditLogHandlerOptions{"
                + "kind="
                + kind
                + ", source="
                + source
                + ", userId="
                + userId
                + ", serviceAccountId="
                + serviceAccountId
                + ", platform="
                + platform
                + ", from="
                + from
                + ", to="
                + to
                + ", cursor="
                + cursor
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link AuditLogsGetAuditLogHandlerOptions}. */
    public static final class Builder {
        private String kind;
        private String source;
        private UUID userId;
        private UUID serviceAccountId;
        private Boolean platform;
        private String from;
        private String to;
        private String cursor;
        private Long limit;

        private Builder() {}

        /**
         * <code>query</code> or <code>event</code>; anything else is a 400
         *
         * @param kind the value, null to leave it out
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * <code>trino</code> | <code>s3-gateway</code> | <code>console</code> | a data-dock type;
         * unknown matches nothing, empty is a 400
         *
         * @param source the value, null to leave it out
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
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
         * Actor, as a console service_accounts id; ignored if <code>user_id</code> is also set
         *
         * @param serviceAccountId the value, null to leave it out
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = serviceAccountId;
            return this;
        }

        /**
         * Actor: all of the platform's own provisioned clients in this org; ignored if <code>
         * user_id</code> or <code>service_account_id</code> is set
         *
         * @param platform the value, null to leave it out
         * @return this builder
         */
        public Builder platform(Boolean platform) {
            this.platform = platform;
            return this;
        }

        /**
         * Start of the time window (ISO 8601). Defaults to 7 days before <code>to</code> (or now);
         * the response's <code>window_start</code> says what was applied
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * End of the time window (ISO 8601)
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(String to) {
            this.to = to;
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
        public AuditLogsGetAuditLogHandlerOptions build() {
            return new AuditLogsGetAuditLogHandlerOptions(this);
        }
    }
}
