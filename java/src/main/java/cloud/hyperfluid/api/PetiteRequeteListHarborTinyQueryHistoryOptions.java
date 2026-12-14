// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.QueryHistorySort;
import cloud.hyperfluid.models.SortDir;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code listHarborTinyQueryHistory}, immutable: build them with {@link
 * #builder()}.
 */
public final class PetiteRequeteListHarborTinyQueryHistoryOptions {
    private final UUID dataDockId;
    private final String status;
    private final String statementType;
    private final String search;
    private final UUID scheduledQueryId;
    private final QueryHistorySort sort;
    private final SortDir dir;
    private final Long page;
    private final Long perPage;

    private PetiteRequeteListHarborTinyQueryHistoryOptions(Builder builder) {
        this.dataDockId = builder.dataDockId;
        this.status = builder.status;
        this.statementType = builder.statementType;
        this.search = builder.search;
        this.scheduledQueryId = builder.scheduledQueryId;
        this.sort = builder.sort;
        this.dir = builder.dir;
        this.page = builder.page;
        this.perPage = builder.perPage;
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
    public static PetiteRequeteListHarborTinyQueryHistoryOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.dataDockId = dataDockId;
        builder.status = status;
        builder.statementType = statementType;
        builder.search = search;
        builder.scheduledQueryId = scheduledQueryId;
        builder.sort = sort;
        builder.dir = dir;
        builder.page = page;
        builder.perPage = perPage;
        return builder;
    }

    /**
     * Filter by Data Dock
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> dataDockId() {
        return Optional.ofNullable(dataDockId);
    }

    /**
     * Filter: running, completed, failed, cancelled
     *
     * @return the value, empty when unset
     */
    public Optional<String> status() {
        return Optional.ofNullable(status);
    }

    /**
     * Filter: SELECT, INSERT, CTAS, DDL
     *
     * @return the value, empty when unset
     */
    public Optional<String> statementType() {
        return Optional.ofNullable(statementType);
    }

    /**
     * Search in SQL text
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * Scope to one scheduled query's run history (org-wide, not limited to the caller's own runs)
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> scheduledQueryId() {
        return Optional.ofNullable(scheduledQueryId);
    }

    /**
     * Column to order by. Absent: newest run first (<code>created_at</code> descending).
     *
     * @return the value, empty when unset
     */
    public Optional<QueryHistorySort> sort() {
        return Optional.ofNullable(sort);
    }

    /**
     * Sort direction; ignored without <code>sort</code>. Defaults to asc.
     *
     * @return the value, empty when unset
     */
    public Optional<SortDir> dir() {
        return Optional.ofNullable(dir);
    }

    /**
     * Page number (default 0)
     *
     * @return the value, empty when unset
     */
    public Optional<Long> page() {
        return Optional.ofNullable(page);
    }

    /**
     * Items per page (default 50, max 200)
     *
     * @return the value, empty when unset
     */
    public Optional<Long> perPage() {
        return Optional.ofNullable(perPage);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PetiteRequeteListHarborTinyQueryHistoryOptions that =
                (PetiteRequeteListHarborTinyQueryHistoryOptions) o;
        return Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(status, that.status)
                && Objects.equals(statementType, that.statementType)
                && Objects.equals(search, that.search)
                && Objects.equals(scheduledQueryId, that.scheduledQueryId)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir)
                && Objects.equals(page, that.page)
                && Objects.equals(perPage, that.perPage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                dataDockId,
                status,
                statementType,
                search,
                scheduledQueryId,
                sort,
                dir,
                page,
                perPage);
    }

    @Override
    public String toString() {
        return "PetiteRequeteListHarborTinyQueryHistoryOptions{"
                + "dataDockId="
                + dataDockId
                + ", status="
                + status
                + ", statementType="
                + statementType
                + ", search="
                + search
                + ", scheduledQueryId="
                + scheduledQueryId
                + ", sort="
                + sort
                + ", dir="
                + dir
                + ", page="
                + page
                + ", perPage="
                + perPage
                + "}";
    }

    /** Builds {@link PetiteRequeteListHarborTinyQueryHistoryOptions}. */
    public static final class Builder {
        private UUID dataDockId;
        private String status;
        private String statementType;
        private String search;
        private UUID scheduledQueryId;
        private QueryHistorySort sort;
        private SortDir dir;
        private Long page;
        private Long perPage;

        private Builder() {}

        /**
         * Filter by Data Dock
         *
         * @param dataDockId the value, null to leave it out
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * Filter: running, completed, failed, cancelled
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Filter: SELECT, INSERT, CTAS, DDL
         *
         * @param statementType the value, null to leave it out
         * @return this builder
         */
        public Builder statementType(String statementType) {
            this.statementType = statementType;
            return this;
        }

        /**
         * Search in SQL text
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * Scope to one scheduled query's run history (org-wide, not limited to the caller's own
         * runs)
         *
         * @param scheduledQueryId the value, null to leave it out
         * @return this builder
         */
        public Builder scheduledQueryId(UUID scheduledQueryId) {
            this.scheduledQueryId = scheduledQueryId;
            return this;
        }

        /**
         * Column to order by. Absent: newest run first (<code>created_at</code> descending).
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(QueryHistorySort sort) {
            this.sort = sort;
            return this;
        }

        /**
         * Sort direction; ignored without <code>sort</code>. Defaults to asc.
         *
         * @param dir the value, null to leave it out
         * @return this builder
         */
        public Builder dir(SortDir dir) {
            this.dir = dir;
            return this;
        }

        /**
         * Page number (default 0)
         *
         * @param page the value, null to leave it out
         * @return this builder
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * Items per page (default 50, max 200)
         *
         * @param perPage the value, null to leave it out
         * @return this builder
         */
        public Builder perPage(Long perPage) {
            this.perPage = perPage;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PetiteRequeteListHarborTinyQueryHistoryOptions build() {
            return new PetiteRequeteListHarborTinyQueryHistoryOptions(this);
        }
    }
}
