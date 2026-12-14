// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.ManagedPostgresqlImportSort;
import cloud.hyperfluid.models.SortDir;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listOrganizationManagedPostgresqlImports}, immutable: build them
 * with {@link #builder()}.
 */
public final class ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions {
    private final Long page;
    private final Long limit;
    private final ManagedPostgresqlImportSort sort;
    private final SortDir dir;

    private ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions(
            Builder builder) {
        this.page = builder.page;
        this.limit = builder.limit;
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
    public static ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions none() {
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
        builder.sort = sort;
        builder.dir = dir;
        return builder;
    }

    /**
     * Zero-based page index.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> page() {
        return Optional.ofNullable(page);
    }

    /**
     * Page size (max 50).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Column to order by. Absent keeps the default, newest import first (<code>created_at</code>
     * descending).
     *
     * @return the value, empty when unset
     */
    public Optional<ManagedPostgresqlImportSort> sort() {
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
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions that =
                (ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions) o;
        return Objects.equals(page, that.page)
                && Objects.equals(limit, that.limit)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit, sort, dir);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions{"
                + "page="
                + page
                + ", limit="
                + limit
                + ", sort="
                + sort
                + ", dir="
                + dir
                + "}";
    }

    /** Builds {@link ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;
        private ManagedPostgresqlImportSort sort;
        private SortDir dir;

        private Builder() {}

        /**
         * Zero-based page index.
         *
         * @param page the value, null to leave it out
         * @return this builder
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * Page size (max 50).
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Column to order by. Absent keeps the default, newest import first (<code>created_at
         * </code> descending).
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(ManagedPostgresqlImportSort sort) {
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
        public ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions build() {
            return new ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions(
                    this);
        }
    }
}
