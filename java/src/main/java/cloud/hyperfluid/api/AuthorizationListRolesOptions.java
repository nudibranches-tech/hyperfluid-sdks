// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listRoles}, immutable: build them with {@link #builder()}. */
public final class AuthorizationListRolesOptions {
    private final String name;

    private AuthorizationListRolesOptions(Builder builder) {
        this.name = builder.name;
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
    public static AuthorizationListRolesOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.name = name;
        return builder;
    }

    /**
     * Case-insensitive substring filter on the role name.
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AuthorizationListRolesOptions that = (AuthorizationListRolesOptions) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "AuthorizationListRolesOptions{" + "name=" + name + "}";
    }

    /** Builds {@link AuthorizationListRolesOptions}. */
    public static final class Builder {
        private String name;

        private Builder() {}

        /**
         * Case-insensitive substring filter on the role name.
         *
         * @param name the value, null to leave it out
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AuthorizationListRolesOptions build() {
            return new AuthorizationListRolesOptions(this);
        }
    }
}
