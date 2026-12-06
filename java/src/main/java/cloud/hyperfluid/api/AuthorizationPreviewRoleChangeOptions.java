// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code previewRoleChange}, immutable: build them with {@link #builder()}.
 */
public final class AuthorizationPreviewRoleChangeOptions {
    private final String add;
    private final String remove;

    private AuthorizationPreviewRoleChangeOptions(Builder builder) {
        this.add = builder.add;
        this.remove = builder.remove;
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
    public static AuthorizationPreviewRoleChangeOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.add = add;
        builder.remove = remove;
        return builder;
    }

    /**
     * Permission ids the edit adds, separated by commas.
     *
     * @return the value, empty when unset
     */
    public Optional<String> add() {
        return Optional.ofNullable(add);
    }

    /**
     * Permission ids the edit removes, separated by commas.
     *
     * @return the value, empty when unset
     */
    public Optional<String> remove() {
        return Optional.ofNullable(remove);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AuthorizationPreviewRoleChangeOptions that = (AuthorizationPreviewRoleChangeOptions) o;
        return Objects.equals(add, that.add) && Objects.equals(remove, that.remove);
    }

    @Override
    public int hashCode() {
        return Objects.hash(add, remove);
    }

    @Override
    public String toString() {
        return "AuthorizationPreviewRoleChangeOptions{" + "add=" + add + ", remove=" + remove + "}";
    }

    /** Builds {@link AuthorizationPreviewRoleChangeOptions}. */
    public static final class Builder {
        private String add;
        private String remove;

        private Builder() {}

        /**
         * Permission ids the edit adds, separated by commas.
         *
         * @param add the value, null to leave it out
         * @return this builder
         */
        public Builder add(String add) {
            this.add = add;
            return this;
        }

        /**
         * Permission ids the edit removes, separated by commas.
         *
         * @param remove the value, null to leave it out
         * @return this builder
         */
        public Builder remove(String remove) {
            this.remove = remove;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AuthorizationPreviewRoleChangeOptions build() {
            return new AuthorizationPreviewRoleChangeOptions(this);
        }
    }
}
