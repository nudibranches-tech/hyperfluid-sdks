// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listOrganizationAccess}, immutable: build them with {@link
 * #builder()}.
 */
public final class AuthorizationListOrganizationAccessOptions {
    private final Boolean includeInherited;
    private final Boolean includeDescendants;

    private AuthorizationListOrganizationAccessOptions(Builder builder) {
        this.includeInherited = builder.includeInherited;
        this.includeDescendants = builder.includeDescendants;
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
    public static AuthorizationListOrganizationAccessOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.includeInherited = includeInherited;
        builder.includeDescendants = includeDescendants;
        return builder;
    }

    /**
     * When <code>true</code>, also return the bindings that reach this resource through inheritance
     * (org-wide, ancestor folders, covering wildcards), each flagged <code>inherited</code> — the
     * GCP/Azure "inherited from a parent" rows. Defaults to <code>false</code>, returning only the
     * bindings attached to exactly this path.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> includeInherited() {
        return Optional.ofNullable(includeInherited);
    }

    /**
     * When <code>true</code>, also return the bindings attached beneath this path (<code>
     * scope_path/...</code>, wildcard patterns included). Defaults to <code>false</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> includeDescendants() {
        return Optional.ofNullable(includeDescendants);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AuthorizationListOrganizationAccessOptions that =
                (AuthorizationListOrganizationAccessOptions) o;
        return Objects.equals(includeInherited, that.includeInherited)
                && Objects.equals(includeDescendants, that.includeDescendants);
    }

    @Override
    public int hashCode() {
        return Objects.hash(includeInherited, includeDescendants);
    }

    @Override
    public String toString() {
        return "AuthorizationListOrganizationAccessOptions{"
                + "includeInherited="
                + includeInherited
                + ", includeDescendants="
                + includeDescendants
                + "}";
    }

    /** Builds {@link AuthorizationListOrganizationAccessOptions}. */
    public static final class Builder {
        private Boolean includeInherited;
        private Boolean includeDescendants;

        private Builder() {}

        /**
         * When <code>true</code>, also return the bindings that reach this resource through
         * inheritance (org-wide, ancestor folders, covering wildcards), each flagged <code>
         * inherited</code> — the GCP/Azure "inherited from a parent" rows. Defaults to <code>false
         * </code>, returning only the bindings attached to exactly this path.
         *
         * @param includeInherited the value, null to leave it out
         * @return this builder
         */
        public Builder includeInherited(Boolean includeInherited) {
            this.includeInherited = includeInherited;
            return this;
        }

        /**
         * When <code>true</code>, also return the bindings attached beneath this path (<code>
         * scope_path/...</code>, wildcard patterns included). Defaults to <code>false</code>.
         *
         * @param includeDescendants the value, null to leave it out
         * @return this builder
         */
        public Builder includeDescendants(Boolean includeDescendants) {
            this.includeDescendants = includeDescendants;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AuthorizationListOrganizationAccessOptions build() {
            return new AuthorizationListOrganizationAccessOptions(this);
        }
    }
}
