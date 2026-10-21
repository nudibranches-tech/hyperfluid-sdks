// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class AuditLogsSecurityDecisionsListOptions {
    private final String userId;
    private final UUID dataDockId;
    private final String resourcePath;
    private final String decision;
    private final String from;
    private final String to;
    private final Long limit;
    private final Long offset;

    private AuditLogsSecurityDecisionsListOptions(Builder builder) {
        this.userId = builder.userId;
        this.dataDockId = builder.dataDockId;
        this.resourcePath = builder.resourcePath;
        this.decision = builder.decision;
        this.from = builder.from;
        this.to = builder.to;
        this.limit = builder.limit;
        this.offset = builder.offset;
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
    public static AuditLogsSecurityDecisionsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.userId = userId;
        builder.dataDockId = dataDockId;
        builder.resourcePath = resourcePath;
        builder.decision = decision;
        builder.from = from;
        builder.to = to;
        builder.limit = limit;
        builder.offset = offset;
        return builder;
    }

    /**
     * Filter by user ID
     *
     * @return the value, empty when unset
     */
    public Optional<String> userId() {
        return Optional.ofNullable(userId);
    }

    /**
     * Filter by data dock ID
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> dataDockId() {
        return Optional.ofNullable(dataDockId);
    }

    /**
     * Filter by resource path prefix
     *
     * @return the value, empty when unset
     */
    public Optional<String> resourcePath() {
        return Optional.ofNullable(resourcePath);
    }

    /**
     * Filter by decision (allow/deny)
     *
     * @return the value, empty when unset
     */
    public Optional<String> decision() {
        return Optional.ofNullable(decision);
    }

    /**
     * Start timestamp (ISO 8601). Defaults to 7 days before <code>to</code> (or now)
     *
     * @return the value, empty when unset
     */
    public Optional<String> from() {
        return Optional.ofNullable(from);
    }

    /**
     * End timestamp (ISO 8601)
     *
     * @return the value, empty when unset
     */
    public Optional<String> to() {
        return Optional.ofNullable(to);
    }

    /**
     * Maximum results (default 100)
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Pagination offset
     *
     * @return the value, empty when unset
     */
    public Optional<Long> offset() {
        return Optional.ofNullable(offset);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AuditLogsSecurityDecisionsListOptions that = (AuditLogsSecurityDecisionsListOptions) o;
        return Objects.equals(userId, that.userId)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(resourcePath, that.resourcePath)
                && Objects.equals(decision, that.decision)
                && Objects.equals(from, that.from)
                && Objects.equals(to, that.to)
                && Objects.equals(limit, that.limit)
                && Objects.equals(offset, that.offset);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, dataDockId, resourcePath, decision, from, to, limit, offset);
    }

    @Override
    public String toString() {
        return "AuditLogsSecurityDecisionsListOptions{"
                + "userId="
                + userId
                + ", dataDockId="
                + dataDockId
                + ", resourcePath="
                + resourcePath
                + ", decision="
                + decision
                + ", from="
                + from
                + ", to="
                + to
                + ", limit="
                + limit
                + ", offset="
                + offset
                + "}";
    }

    /** Builds {@link AuditLogsSecurityDecisionsListOptions}. */
    public static final class Builder {
        private String userId;
        private UUID dataDockId;
        private String resourcePath;
        private String decision;
        private String from;
        private String to;
        private Long limit;
        private Long offset;

        private Builder() {}

        /**
         * Filter by user ID
         *
         * @param userId the value, null to leave it out
         * @return this builder
         */
        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        /**
         * Filter by data dock ID
         *
         * @param dataDockId the value, null to leave it out
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * Filter by resource path prefix
         *
         * @param resourcePath the value, null to leave it out
         * @return this builder
         */
        public Builder resourcePath(String resourcePath) {
            this.resourcePath = resourcePath;
            return this;
        }

        /**
         * Filter by decision (allow/deny)
         *
         * @param decision the value, null to leave it out
         * @return this builder
         */
        public Builder decision(String decision) {
            this.decision = decision;
            return this;
        }

        /**
         * Start timestamp (ISO 8601). Defaults to 7 days before <code>to</code> (or now)
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * End timestamp (ISO 8601)
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(String to) {
            this.to = to;
            return this;
        }

        /**
         * Maximum results (default 100)
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Pagination offset
         *
         * @param offset the value, null to leave it out
         * @return this builder
         */
        public Builder offset(Long offset) {
            this.offset = offset;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AuditLogsSecurityDecisionsListOptions build() {
            return new AuditLogsSecurityDecisionsListOptions(this);
        }
    }
}
