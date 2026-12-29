// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.PipelineSort;
import cloud.hyperfluid.models.PipelineStatusFilter;
import cloud.hyperfluid.models.SortDir;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class PipelinesListOptions {
    private final Long page;
    private final Long limit;
    private final String search;
    private final String name;
    private final PipelineStatusFilter status;
    private final UUID harborId;
    private final PipelineSort sort;
    private final SortDir dir;

    private PipelinesListOptions(Builder builder) {
        this.page = builder.page;
        this.limit = builder.limit;
        this.search = builder.search;
        this.name = builder.name;
        this.status = builder.status;
        this.harborId = builder.harborId;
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
    public static PipelinesListOptions none() {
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
        builder.name = name;
        builder.status = status;
        builder.harborId = harborId;
        builder.sort = sort;
        builder.dir = dir;
        return builder;
    }

    /**
     * Zero-based page index. Absent or omitted defaults to the first page.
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
     * Case-insensitive substring match on the pipeline name. Absent matches every name.
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * Exact, case-sensitive match on the pipeline name. Pipelines of two harbors may share a name:
     * add <code>harbor_id</code> to name one of them. Absent matches every name.
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    /**
     * Filter by suspend state. Absent behaves like <code>all</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<PipelineStatusFilter> status() {
        return Optional.ofNullable(status);
    }

    /**
     * Restrict to one harbor of this organization (exact match). Absent matches every pipeline in
     * the org. The request is authorized against this harbor when it is given and against the whole
     * organization when it is not, so a grant scoped to one harbor admits only a request that names
     * that harbor.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> harborId() {
        return Optional.ofNullable(harborId);
    }

    /**
     * Column to order by. Absent keeps the default, newest pipeline first (<code>created_at</code>
     * descending).
     *
     * @return the value, empty when unset
     */
    public Optional<PipelineSort> sort() {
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
        PipelinesListOptions that = (PipelinesListOptions) o;
        return Objects.equals(page, that.page)
                && Objects.equals(limit, that.limit)
                && Objects.equals(search, that.search)
                && Objects.equals(name, that.name)
                && Objects.equals(status, that.status)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit, search, name, status, harborId, sort, dir);
    }

    @Override
    public String toString() {
        return "PipelinesListOptions{"
                + "page="
                + page
                + ", limit="
                + limit
                + ", search="
                + search
                + ", name="
                + name
                + ", status="
                + status
                + ", harborId="
                + harborId
                + ", sort="
                + sort
                + ", dir="
                + dir
                + "}";
    }

    /** Builds {@link PipelinesListOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;
        private String search;
        private String name;
        private PipelineStatusFilter status;
        private UUID harborId;
        private PipelineSort sort;
        private SortDir dir;

        private Builder() {}

        /**
         * Zero-based page index. Absent or omitted defaults to the first page.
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
         * Case-insensitive substring match on the pipeline name. Absent matches every name.
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * Exact, case-sensitive match on the pipeline name. Pipelines of two harbors may share a
         * name: add <code>harbor_id</code> to name one of them. Absent matches every name.
         *
         * @param name the value, null to leave it out
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Filter by suspend state. Absent behaves like <code>all</code>.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(PipelineStatusFilter status) {
            this.status = status;
            return this;
        }

        /**
         * Restrict to one harbor of this organization (exact match). Absent matches every pipeline
         * in the org. The request is authorized against this harbor when it is given and against
         * the whole organization when it is not, so a grant scoped to one harbor admits only a
         * request that names that harbor.
         *
         * @param harborId the value, null to leave it out
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * Column to order by. Absent keeps the default, newest pipeline first (<code>created_at
         * </code> descending).
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(PipelineSort sort) {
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
        public PipelinesListOptions build() {
            return new PipelinesListOptions(this);
        }
    }
}
