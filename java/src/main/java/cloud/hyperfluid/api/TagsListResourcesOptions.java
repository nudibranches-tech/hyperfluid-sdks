// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.TaggedKind;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listResources}, immutable: build them with {@link #builder()}. */
public final class TagsListResourcesOptions {
    private final String cursor;
    private final Long perPage;
    private final List<String> tags;
    private final List<TaggedKind> kind;

    private TagsListResourcesOptions(Builder builder) {
        this.cursor = builder.cursor;
        this.perPage = builder.perPage;
        this.tags = builder.tags;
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
    public static TagsListResourcesOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.cursor = cursor;
        builder.perPage = perPage;
        builder.tags = tags;
        builder.kind = kind;
        return builder;
    }

    /**
     * The <code>next_cursor</code> of the previous page, unchanged, with the same tags and kinds.
     * Absent: from the start.
     *
     * @return the value, empty when unset
     */
    public Optional<String> cursor() {
        return Optional.ofNullable(cursor);
    }

    /**
     * The most resources to return, clamped to <code>[1, 100]</code>. Absent defaults to 50.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> perPage() {
        return Optional.ofNullable(perPage);
    }

    /**
     * Keep only the rows carrying at least one of these tags. Repeat the parameter for several (
     * <code>?tags=a&amp;tags=b</code>). Absent, or only empty values: no tag filter.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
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
        TagsListResourcesOptions that = (TagsListResourcesOptions) o;
        return Objects.equals(cursor, that.cursor)
                && Objects.equals(perPage, that.perPage)
                && Objects.equals(tags, that.tags)
                && Objects.equals(kind, that.kind);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cursor, perPage, tags, kind);
    }

    @Override
    public String toString() {
        return "TagsListResourcesOptions{"
                + "cursor="
                + cursor
                + ", perPage="
                + perPage
                + ", tags="
                + tags
                + ", kind="
                + kind
                + "}";
    }

    /** Builds {@link TagsListResourcesOptions}. */
    public static final class Builder {
        private String cursor;
        private Long perPage;
        private List<String> tags;
        private List<TaggedKind> kind;

        private Builder() {}

        /**
         * The <code>next_cursor</code> of the previous page, unchanged, with the same tags and
         * kinds. Absent: from the start.
         *
         * @param cursor the value, null to leave it out
         * @return this builder
         */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        /**
         * The most resources to return, clamped to <code>[1, 100]</code>. Absent defaults to 50.
         *
         * @param perPage the value, null to leave it out
         * @return this builder
         */
        public Builder perPage(Long perPage) {
            this.perPage = perPage;
            return this;
        }

        /**
         * Keep only the rows carrying at least one of these tags. Repeat the parameter for several
         * (<code>?tags=a&amp;tags=b</code>). Absent, or only empty values: no tag filter.
         *
         * @param tags the value, null to leave it out
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = tags;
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
        public TagsListResourcesOptions build() {
            return new TagsListResourcesOptions(this);
        }
    }
}
