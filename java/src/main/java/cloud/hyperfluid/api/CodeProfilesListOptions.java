// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class CodeProfilesListOptions {
    private final Boolean includeManaged;

    private CodeProfilesListOptions(Builder builder) {
        this.includeManaged = builder.includeManaged;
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
    public static CodeProfilesListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.includeManaged = includeManaged;
        return builder;
    }

    /**
     * Also list the profiles a platform feature keeps in sync itself (<code>managed_by</code>);
     * they stay out of the list, and so of the profile pickers, otherwise.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> includeManaged() {
        return Optional.ofNullable(includeManaged);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CodeProfilesListOptions that = (CodeProfilesListOptions) o;
        return Objects.equals(includeManaged, that.includeManaged);
    }

    @Override
    public int hashCode() {
        return Objects.hash(includeManaged);
    }

    @Override
    public String toString() {
        return "CodeProfilesListOptions{" + "includeManaged=" + includeManaged + "}";
    }

    /** Builds {@link CodeProfilesListOptions}. */
    public static final class Builder {
        private Boolean includeManaged;

        private Builder() {}

        /**
         * Also list the profiles a platform feature keeps in sync itself (<code>managed_by</code>);
         * they stay out of the list, and so of the profile pickers, otherwise.
         *
         * @param includeManaged the value, null to leave it out
         * @return this builder
         */
        public Builder includeManaged(Boolean includeManaged) {
            this.includeManaged = includeManaged;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public CodeProfilesListOptions build() {
            return new CodeProfilesListOptions(this);
        }
    }
}
