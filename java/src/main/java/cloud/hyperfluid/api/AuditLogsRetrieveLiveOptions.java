// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code retrieveLive}, immutable: build them with {@link #builder()}. */
public final class AuditLogsRetrieveLiveOptions {
    private final String source;
    private final UUID userId;
    private final UUID serviceAccountId;
    private final Boolean platform;
    private final Long limit;

    private AuditLogsRetrieveLiveOptions(Builder builder) {
        this.source = builder.source;
        this.userId = builder.userId;
        this.serviceAccountId = builder.serviceAccountId;
        this.platform = builder.platform;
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
    public static AuditLogsRetrieveLiveOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.source = source;
        builder.userId = userId;
        builder.serviceAccountId = serviceAccountId;
        builder.platform = platform;
        builder.limit = limit;
        return builder;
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
     * Newest rows to return (default 100, clamped to 1..=200)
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
        AuditLogsRetrieveLiveOptions that = (AuditLogsRetrieveLiveOptions) o;
        return Objects.equals(source, that.source)
                && Objects.equals(userId, that.userId)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(platform, that.platform)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(source, userId, serviceAccountId, platform, limit);
    }

    @Override
    public String toString() {
        return "AuditLogsRetrieveLiveOptions{"
                + "source="
                + source
                + ", userId="
                + userId
                + ", serviceAccountId="
                + serviceAccountId
                + ", platform="
                + platform
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link AuditLogsRetrieveLiveOptions}. */
    public static final class Builder {
        private String source;
        private UUID userId;
        private UUID serviceAccountId;
        private Boolean platform;
        private Long limit;

        private Builder() {}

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
         * Newest rows to return (default 100, clamped to 1..=200)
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
        public AuditLogsRetrieveLiveOptions build() {
            return new AuditLogsRetrieveLiveOptions(this);
        }
    }
}
