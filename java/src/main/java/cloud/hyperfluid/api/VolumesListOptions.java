// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.SortDir;
import cloud.hyperfluid.models.VolumeSort;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class VolumesListOptions {
    private final Long page;
    private final Long limit;
    private final String search;
    private final VolumeSort sort;
    private final SortDir dir;

    private VolumesListOptions(Builder builder) {
        this.page = builder.page;
        this.limit = builder.limit;
        this.search = builder.search;
        this.sort = builder.sort;
        this.dir = builder.dir;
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
    public static VolumesListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.page = page;
        builder.limit = limit;
        builder.search = search;
        builder.sort = sort;
        builder.dir = dir;
        return builder;
    }

    /**
     * Zero-based page index. Absent defaults to the first page.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> page() {
        return Optional.ofNullable(page);
    }

    /**
     * Page size, clamped to <code>[1, 200]</code>. Absent defaults to 50.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Case-insensitive substring match on the volume name. Absent matches every name.
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * Column to order by. Absent keeps the default, newest volume first (<code>created_at</code>
     * descending).
     *
     * @return the value, empty when unset
     */
    public Optional<VolumeSort> sort() {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        VolumesListOptions that = (VolumesListOptions) o;
        return Objects.equals(page, that.page)
                && Objects.equals(limit, that.limit)
                && Objects.equals(search, that.search)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit, search, sort, dir);
    }

    @Override
    public String toString() {
        return "VolumesListOptions{"
                + "page="
                + page
                + ", limit="
                + limit
                + ", search="
                + search
                + ", sort="
                + sort
                + ", dir="
                + dir
                + "}";
    }

    /** Builds {@link VolumesListOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;
        private String search;
        private VolumeSort sort;
        private SortDir dir;

        private Builder() {}

        /**
         * Zero-based page index. Absent defaults to the first page.
         *
         * @param page the value, null to leave it out
         * @return this builder
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * Page size, clamped to <code>[1, 200]</code>. Absent defaults to 50.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Case-insensitive substring match on the volume name. Absent matches every name.
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * Column to order by. Absent keeps the default, newest volume first (<code>created_at
         * </code> descending).
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(VolumeSort sort) {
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
         * The parameters.
         *
         * @return immutable parameters
         */
        public VolumesListOptions build() {
            return new VolumesListOptions(this);
        }
    }
}
