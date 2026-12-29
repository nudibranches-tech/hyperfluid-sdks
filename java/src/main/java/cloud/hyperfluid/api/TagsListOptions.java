// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.TaggedKind;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class TagsListOptions {
    private final String q;
    private final Long limit;
    private final List<TaggedKind> kind;

    private TagsListOptions(Builder builder) {
        this.q = builder.q;
        this.limit = builder.limit;
        this.kind = builder.kind;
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
    public static TagsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.q = q;
        builder.limit = limit;
        builder.kind = kind;
        return builder;
    }

    /**
     * Keep the tags containing this, case-insensitively.
     *
     * @return the value, empty when unset
     */
    public Optional<String> q() {
        return Optional.ofNullable(q);
    }

    /**
     * How many tags at most, clamped to <code>[1, 1000]</code>. Absent defaults to 200.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Keep only these kinds. Repeat the parameter for several (<code>?kind=a&amp;kind=b</code>).
     * Absent: every kind.
     *
     * @return the value, empty when unset
     */
    public Optional<List<TaggedKind>> kind() {
        return Optional.ofNullable(kind);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TagsListOptions that = (TagsListOptions) o;
        return Objects.equals(q, that.q)
                && Objects.equals(limit, that.limit)
                && Objects.equals(kind, that.kind);
    }

    @Override
    public int hashCode() {
        return Objects.hash(q, limit, kind);
    }

    @Override
    public String toString() {
        return "TagsListOptions{" + "q=" + q + ", limit=" + limit + ", kind=" + kind + "}";
    }

    /** Builds {@link TagsListOptions}. */
    public static final class Builder {
        private String q;
        private Long limit;
        private List<TaggedKind> kind;

        private Builder() {}

        /**
         * Keep the tags containing this, case-insensitively.
         *
         * @param q the value, null to leave it out
         * @return this builder
         */
        public Builder q(String q) {
            this.q = q;
            return this;
        }

        /**
         * How many tags at most, clamped to <code>[1, 1000]</code>. Absent defaults to 200.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Keep only these kinds. Repeat the parameter for several (<code>?kind=a&amp;kind=b</code>
         * ). Absent: every kind.
         *
         * @param kind the value, null to leave it out
         * @return this builder
         */
        public Builder kind(List<TaggedKind> kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public TagsListOptions build() {
            return new TagsListOptions(this);
        }
    }
}
