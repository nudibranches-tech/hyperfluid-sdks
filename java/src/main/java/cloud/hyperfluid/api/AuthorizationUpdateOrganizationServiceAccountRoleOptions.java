// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code updateOrganizationServiceAccountRole}, immutable: build them with
 * {@link #builder()}.
 */
public final class AuthorizationUpdateOrganizationServiceAccountRoleOptions {
    private final String scopePath;
    private final UUID resourceUuid;
    private final String resourceType;

    private AuthorizationUpdateOrganizationServiceAccountRoleOptions(Builder builder) {
        this.scopePath = builder.scopePath;
        this.resourceUuid = builder.resourceUuid;
        this.resourceType = builder.resourceType;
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
    public static AuthorizationUpdateOrganizationServiceAccountRoleOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.scopePath = scopePath;
        builder.resourceUuid = resourceUuid;
        builder.resourceType = resourceType;
        return builder;
    }

    /**
     * The {@code scope_path} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> scopePath() {
        return Optional.ofNullable(scopePath);
    }

    /**
     * The {@code resource_uuid} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> resourceUuid() {
        return Optional.ofNullable(resourceUuid);
    }

    /**
     * Resource family of the bound resource (e.g. <code>secret</code>). Filters the role bundle to
     * that family so a scoped role grant applies only its same-family permissions. Only valid with
     * an exact <code>scope_path</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> resourceType() {
        return Optional.ofNullable(resourceType);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AuthorizationUpdateOrganizationServiceAccountRoleOptions that =
                (AuthorizationUpdateOrganizationServiceAccountRoleOptions) o;
        return Objects.equals(scopePath, that.scopePath)
                && Objects.equals(resourceUuid, that.resourceUuid)
                && Objects.equals(resourceType, that.resourceType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scopePath, resourceUuid, resourceType);
    }

    @Override
    public String toString() {
        return "AuthorizationUpdateOrganizationServiceAccountRoleOptions{"
                + "scopePath="
                + scopePath
                + ", resourceUuid="
                + resourceUuid
                + ", resourceType="
                + resourceType
                + "}";
    }

    /** Builds {@link AuthorizationUpdateOrganizationServiceAccountRoleOptions}. */
    public static final class Builder {
        private String scopePath;
        private UUID resourceUuid;
        private String resourceType;

        private Builder() {}

        /**
         * The {@code scope_path} parameter.
         *
         * @param scopePath the value, null to leave it out
         * @return this builder
         */
        public Builder scopePath(String scopePath) {
            this.scopePath = scopePath;
            return this;
        }

        /**
         * The {@code resource_uuid} parameter.
         *
         * @param resourceUuid the value, null to leave it out
         * @return this builder
         */
        public Builder resourceUuid(UUID resourceUuid) {
            this.resourceUuid = resourceUuid;
            return this;
        }

        /**
         * Resource family of the bound resource (e.g. <code>secret</code>). Filters the role bundle
         * to that family so a scoped role grant applies only its same-family permissions. Only
         * valid with an exact <code>scope_path</code>.
         *
         * @param resourceType the value, null to leave it out
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AuthorizationUpdateOrganizationServiceAccountRoleOptions build() {
            return new AuthorizationUpdateOrganizationServiceAccountRoleOptions(this);
        }
    }
}
