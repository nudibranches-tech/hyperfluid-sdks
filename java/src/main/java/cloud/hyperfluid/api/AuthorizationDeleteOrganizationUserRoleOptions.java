// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code deleteOrganizationUserRole}, immutable: build them with {@link
 * #builder()}.
 */
public final class AuthorizationDeleteOrganizationUserRoleOptions {
    private final String scopePath;

    private AuthorizationDeleteOrganizationUserRoleOptions(Builder builder) {
        this.scopePath = builder.scopePath;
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
    public static AuthorizationDeleteOrganizationUserRoleOptions none() {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AuthorizationDeleteOrganizationUserRoleOptions that =
                (AuthorizationDeleteOrganizationUserRoleOptions) o;
        return Objects.equals(scopePath, that.scopePath);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scopePath);
    }

    @Override
    public String toString() {
        return "AuthorizationDeleteOrganizationUserRoleOptions{" + "scopePath=" + scopePath + "}";
    }

    /** Builds {@link AuthorizationDeleteOrganizationUserRoleOptions}. */
    public static final class Builder {
        private String scopePath;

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
         * The parameters.
         *
         * @return immutable parameters
         */
        public AuthorizationDeleteOrganizationUserRoleOptions build() {
            return new AuthorizationDeleteOrganizationUserRoleOptions(this);
        }
    }
}
