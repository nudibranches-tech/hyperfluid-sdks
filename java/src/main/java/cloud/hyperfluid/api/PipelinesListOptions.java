// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.PipelineStatusFilter;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class PipelinesListOptions {
    private final Long page;
    private final Long limit;
    private final String search;
    private final PipelineStatusFilter status;
    private final UUID harborId;

    private PipelinesListOptions(Builder builder) {
        this.page = builder.page;
        this.limit = builder.limit;
        this.search = builder.search;
        this.status = builder.status;
        this.harborId = builder.harborId;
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
        builder.status = status;
        builder.harborId = harborId;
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
                && Objects.equals(status, that.status)
                && Objects.equals(harborId, that.harborId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit, search, status, harborId);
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
                + ", status="
                + status
                + ", harborId="
                + harborId
                + "}";
    }

    /** Builds {@link PipelinesListOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;
        private String search;
        private PipelineStatusFilter status;
        private UUID harborId;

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
         * The parameters.
         *
         * @return immutable parameters
         */
        public PipelinesListOptions build() {
            return new PipelinesListOptions(this);
        }
    }
}
