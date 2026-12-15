// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.ModelCatalogSort;
import cloud.hyperfluid.models.SortDir;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieve}, immutable: build them with {@link #builder()}. */
public final class ModelCatalogRetrieveOptions {
    private final String search;
    private final String vendor;
    private final Long limit;
    private final Long offset;
    private final ModelCatalogSort sort;
    private final SortDir dir;

    private ModelCatalogRetrieveOptions(Builder builder) {
        this.search = builder.search;
        this.vendor = builder.vendor;
        this.limit = builder.limit;
        this.offset = builder.offset;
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
    public static ModelCatalogRetrieveOptions none() {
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
        builder.vendor = vendor;
        builder.limit = limit;
        builder.offset = offset;
        builder.sort = sort;
        builder.dir = dir;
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
     * The {@code vendor} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> vendor() {
        return Optional.ofNullable(vendor);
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
     * Column to order by. Absent keeps the default, cheapest prompt price first (<code>prompt_price
     * </code> ascending).
     *
     * @return the value, empty when unset
     */
    public Optional<ModelCatalogSort> sort() {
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
        ModelCatalogRetrieveOptions that = (ModelCatalogRetrieveOptions) o;
        return Objects.equals(search, that.search)
                && Objects.equals(vendor, that.vendor)
                && Objects.equals(limit, that.limit)
                && Objects.equals(offset, that.offset)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir);
    }

    @Override
    public int hashCode() {
        return Objects.hash(search, vendor, limit, offset, sort, dir);
    }

    @Override
    public String toString() {
        return "ModelCatalogRetrieveOptions{"
                + "search="
                + search
                + ", vendor="
                + vendor
                + ", limit="
                + limit
                + ", offset="
                + offset
                + ", sort="
                + sort
                + ", dir="
                + dir
                + "}";
    }

    /** Builds {@link ModelCatalogRetrieveOptions}. */
    public static final class Builder {
        private String search;
        private String vendor;
        private Long limit;
        private Long offset;
        private ModelCatalogSort sort;
        private SortDir dir;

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
         * The {@code vendor} parameter.
         *
         * @param vendor the value, null to leave it out
         * @return this builder
         */
        public Builder vendor(String vendor) {
            this.vendor = vendor;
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
         * Column to order by. Absent keeps the default, cheapest prompt price first (<code>
         * prompt_price</code> ascending).
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(ModelCatalogSort sort) {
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
        public ModelCatalogRetrieveOptions build() {
            return new ModelCatalogRetrieveOptions(this);
        }
    }
}
