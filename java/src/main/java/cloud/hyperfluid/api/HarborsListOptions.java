// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class HarborsListOptions {
    private final String name;
    private final String slug;
    private final String q;
    private final Long limit;
    private final Long offset;

    private HarborsListOptions(Builder builder) {
        this.name = builder.name;
        this.slug = builder.slug;
        this.q = builder.q;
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
    public static HarborsListOptions none() {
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
        builder.q = q;
        builder.limit = limit;
        builder.offset = offset;
        return builder;
    }

    /**
     * Exact name.
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    /**
     * Exact slug.
     *
     * @return the value, empty when unset
     */
    public Optional<String> slug() {
        return Optional.ofNullable(slug);
    }

    /**
     * A substring of the name or the slug, case-insensitive. Combines with the exact filters.
     *
     * @return the value, empty when unset
     */
    public Optional<String> q() {
        return Optional.ofNullable(q);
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
        HarborsListOptions that = (HarborsListOptions) o;
        return Objects.equals(name, that.name)
                && Objects.equals(slug, that.slug)
                && Objects.equals(q, that.q)
                && Objects.equals(limit, that.limit)
                && Objects.equals(offset, that.offset);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, slug, q, limit, offset);
    }

    @Override
    public String toString() {
        return "HarborsListOptions{"
                + "name="
                + name
                + ", slug="
                + slug
                + ", q="
                + q
                + ", limit="
                + limit
                + ", offset="
                + offset
                + "}";
    }

    /** Builds {@link HarborsListOptions}. */
    public static final class Builder {
        private String name;
        private String slug;
        private String q;
        private Long limit;
        private Long offset;

        private Builder() {}

        /**
         * Exact name.
         *
         * @param name the value, null to leave it out
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Exact slug.
         *
         * @param slug the value, null to leave it out
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * A substring of the name or the slug, case-insensitive. Combines with the exact filters.
         *
         * @param q the value, null to leave it out
         * @return this builder
         */
        public Builder q(String q) {
            this.q = q;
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
        public HarborsListOptions build() {
            return new HarborsListOptions(this);
        }
    }
}
