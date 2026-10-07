// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class OrganizationsListOptions {
    private final String name;
    private final String slug;
    private final Long limit;
    private final Long offset;

    private OrganizationsListOptions(Builder builder) {
        this.name = builder.name;
        this.slug = builder.slug;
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
    public static OrganizationsListOptions none() {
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
        builder.slug = slug;
        builder.limit = limit;
        builder.offset = offset;
        return builder;
    }

    /**
     * The {@code name} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    /**
     * The {@code slug} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> slug() {
        return Optional.ofNullable(slug);
    }

    /**
     * The {@code limit} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * The {@code offset} parameter.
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
        OrganizationsListOptions that = (OrganizationsListOptions) o;
        return Objects.equals(name, that.name)
                && Objects.equals(slug, that.slug)
                && Objects.equals(limit, that.limit)
                && Objects.equals(offset, that.offset);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, slug, limit, offset);
    }

    @Override
    public String toString() {
        return "OrganizationsListOptions{"
                + "name="
                + name
                + ", slug="
                + slug
                + ", limit="
                + limit
                + ", offset="
                + offset
                + "}";
    }

    /** Builds {@link OrganizationsListOptions}. */
    public static final class Builder {
        private String name;
        private String slug;
        private Long limit;
        private Long offset;

        private Builder() {}

        /**
         * The {@code name} parameter.
         *
         * @param name the value, null to leave it out
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code slug} parameter.
         *
         * @param slug the value, null to leave it out
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The {@code limit} parameter.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The {@code offset} parameter.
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
        public OrganizationsListOptions build() {
            return new OrganizationsListOptions(this);
        }
    }
}
