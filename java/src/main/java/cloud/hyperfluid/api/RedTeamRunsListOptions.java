// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.RedTeamRunState;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class RedTeamRunsListOptions {
    private final UUID repositoryId;
    private final RedTeamRunState status;
    private final Long limit;

    private RedTeamRunsListOptions(Builder builder) {
        this.repositoryId = builder.repositoryId;
        this.status = builder.status;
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
    public static RedTeamRunsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.repositoryId = repositoryId;
        builder.status = status;
        builder.limit = limit;
        return builder;
    }

    /**
     * The {@code repository_id} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> repositoryId() {
        return Optional.ofNullable(repositoryId);
    }

    /**
     * The {@code status} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<RedTeamRunState> status() {
        return Optional.ofNullable(status);
    }

    /**
     * At most 200; default 50.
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
        RedTeamRunsListOptions that = (RedTeamRunsListOptions) o;
        return Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(status, that.status)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(repositoryId, status, limit);
    }

    @Override
    public String toString() {
        return "RedTeamRunsListOptions{"
                + "repositoryId="
                + repositoryId
                + ", status="
                + status
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link RedTeamRunsListOptions}. */
    public static final class Builder {
        private UUID repositoryId;
        private RedTeamRunState status;
        private Long limit;

        private Builder() {}

        /**
         * The {@code repository_id} parameter.
         *
         * @param repositoryId the value, null to leave it out
         * @return this builder
         */
        public Builder repositoryId(UUID repositoryId) {
            this.repositoryId = repositoryId;
            return this;
        }

        /**
         * The {@code status} parameter.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(RedTeamRunState status) {
            this.status = status;
            return this;
        }

        /**
         * At most 200; default 50.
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
        public RedTeamRunsListOptions build() {
            return new RedTeamRunsListOptions(this);
        }
    }
}
