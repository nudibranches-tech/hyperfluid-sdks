// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.SecretOrigin;
import cloud.hyperfluid.models.SecretSort;
import cloud.hyperfluid.models.SecretType;
import cloud.hyperfluid.models.SortDir;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class SecretsListOptions {
    private final String name;
    private final String tag;
    private final String prefix;
    private final SecretType secretType;
    private final SecretOrigin origin;
    private final Long limit;
    private final Long offset;
    private final SecretSort sort;
    private final SortDir dir;
    private final List<String> tags;

    private SecretsListOptions(Builder builder) {
        this.name = builder.name;
        this.tag = builder.tag;
        this.prefix = builder.prefix;
        this.secretType = builder.secretType;
        this.origin = builder.origin;
        this.limit = builder.limit;
        this.offset = builder.offset;
        this.sort = builder.sort;
        this.dir = builder.dir;
        this.tags = builder.tags;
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
    public static SecretsListOptions none() {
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
        builder.tag = tag;
        builder.prefix = prefix;
        builder.secretType = secretType;
        builder.origin = origin;
        builder.limit = limit;
        builder.offset = offset;
        builder.sort = sort;
        builder.dir = dir;
        builder.tags = tags;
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
     * One tag to keep, the single-valued form of <code>tags</code>: a secret matches when it
     * carries this tag or any of <code>tags</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> tag() {
        return Optional.ofNullable(tag);
    }

    /**
     * Folder to list (e.g. <code>my-app/staging</code>, trailing <code>/</code> optional): only the
     * secrets directly in it; its sub-folders come back as <code>common_prefixes</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> prefix() {
        return Optional.ofNullable(prefix);
    }

    /**
     * The {@code secret_type} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<SecretType> secretType() {
        return Optional.ofNullable(secretType);
    }

    /**
     * <code>user</code> keeps the secrets people created; <code>platform</code> keeps the
     * credentials provisioned for platform services (databases, object storage, KV cache, mail).
     * Omitted = both.
     *
     * @return the value, empty when unset
     */
    public Optional<SecretOrigin> origin() {
        return Optional.ofNullable(origin);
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

    /**
     * Column to order the secrets by. Absent keeps the default, by name. Folders (<code>
     * common_prefixes</code>) are not sorted by it.
     *
     * @return the value, empty when unset
     */
    public Optional<SecretSort> sort() {
        return Optional.ofNullable(sort);
    }

    /**
     * Sort direction; ignored when <code>sort</code> is absent. Defaults to <code>asc</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<SortDir> dir() {
        return Optional.ofNullable(dir);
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SecretsListOptions that = (SecretsListOptions) o;
        return Objects.equals(name, that.name)
                && Objects.equals(tag, that.tag)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(secretType, that.secretType)
                && Objects.equals(origin, that.origin)
                && Objects.equals(limit, that.limit)
                && Objects.equals(offset, that.offset)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir)
                && Objects.equals(tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, tag, prefix, secretType, origin, limit, offset, sort, dir, tags);
    }

    @Override
    public String toString() {
        return "SecretsListOptions{"
                + "name="
                + name
                + ", tag="
                + tag
                + ", prefix="
                + prefix
                + ", secretType="
                + secretType
                + ", origin="
                + origin
                + ", limit="
                + limit
                + ", offset="
                + offset
                + ", sort="
                + sort
                + ", dir="
                + dir
                + ", tags="
                + tags
                + "}";
    }

    /** Builds {@link SecretsListOptions}. */
    public static final class Builder {
        private String name;
        private String tag;
        private String prefix;
        private SecretType secretType;
        private SecretOrigin origin;
        private Long limit;
        private Long offset;
        private SecretSort sort;
        private SortDir dir;
        private List<String> tags;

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
         * One tag to keep, the single-valued form of <code>tags</code>: a secret matches when it
         * carries this tag or any of <code>tags</code>.
         *
         * @param tag the value, null to leave it out
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        /**
         * Folder to list (e.g. <code>my-app/staging</code>, trailing <code>/</code> optional): only
         * the secrets directly in it; its sub-folders come back as <code>common_prefixes</code>.
         *
         * @param prefix the value, null to leave it out
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = prefix;
            return this;
        }

        /**
         * The {@code secret_type} parameter.
         *
         * @param secretType the value, null to leave it out
         * @return this builder
         */
        public Builder secretType(SecretType secretType) {
            this.secretType = secretType;
            return this;
        }

        /**
         * <code>user</code> keeps the secrets people created; <code>platform</code> keeps the
         * credentials provisioned for platform services (databases, object storage, KV cache,
         * mail). Omitted = both.
         *
         * @param origin the value, null to leave it out
         * @return this builder
         */
        public Builder origin(SecretOrigin origin) {
            this.origin = origin;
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
         * Column to order the secrets by. Absent keeps the default, by name. Folders (<code>
         * common_prefixes</code>) are not sorted by it.
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(SecretSort sort) {
            this.sort = sort;
            return this;
        }

        /**
         * Sort direction; ignored when <code>sort</code> is absent. Defaults to <code>asc</code>.
         *
         * @param dir the value, null to leave it out
         * @return this builder
         */
        public Builder dir(SortDir dir) {
            this.dir = dir;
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
         * The parameters.
         *
         * @return immutable parameters
         */
        public SecretsListOptions build() {
            return new SecretsListOptions(this);
        }
    }
}
