// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class UserPoolsOrganizationsMembersListOptions {
    private final String search;
    private final Integer first;
    private final Integer max;

    private UserPoolsOrganizationsMembersListOptions(Builder builder) {
        this.search = builder.search;
        this.first = builder.first;
        this.max = builder.max;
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
    public static UserPoolsOrganizationsMembersListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.search = search;
        builder.first = first;
        builder.max = max;
        return builder;
    }

    /**
     * The {@code search} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * The {@code first} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> first() {
        return Optional.ofNullable(first);
    }

    /**
     * The {@code max} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> max() {
        return Optional.ofNullable(max);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UserPoolsOrganizationsMembersListOptions that =
                (UserPoolsOrganizationsMembersListOptions) o;
        return Objects.equals(search, that.search)
                && Objects.equals(first, that.first)
                && Objects.equals(max, that.max);
    }

    @Override
    public int hashCode() {
        return Objects.hash(search, first, max);
    }

    @Override
    public String toString() {
        return "UserPoolsOrganizationsMembersListOptions{"
                + "search="
                + search
                + ", first="
                + first
                + ", max="
                + max
                + "}";
    }

    /** Builds {@link UserPoolsOrganizationsMembersListOptions}. */
    public static final class Builder {
        private String search;
        private Integer first;
        private Integer max;

        private Builder() {}

        /**
         * The {@code search} parameter.
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * The {@code first} parameter.
         *
         * @param first the value, null to leave it out
         * @return this builder
         */
        public Builder first(Integer first) {
            this.first = first;
            return this;
        }

        /**
         * The {@code max} parameter.
         *
         * @param max the value, null to leave it out
         * @return this builder
         */
        public Builder max(Integer max) {
            this.max = max;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public UserPoolsOrganizationsMembersListOptions build() {
            return new UserPoolsOrganizationsMembersListOptions(this);
        }
    }
}
