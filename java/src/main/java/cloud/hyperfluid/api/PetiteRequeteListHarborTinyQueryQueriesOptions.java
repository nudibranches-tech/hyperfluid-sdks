// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.SavedQuerySort;
import cloud.hyperfluid.models.SortDir;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code listHarborTinyQueryQueries}, immutable: build them with {@link
 * #builder()}.
 */
public final class PetiteRequeteListHarborTinyQueryQueriesOptions {
    private final UUID dataDockId;
    private final String visibility;
    private final String search;
    private final Boolean mine;
    private final Boolean scheduled;
    private final Boolean failing;
    private final Boolean suspended;
    private final Boolean neverRun;
    private final SavedQuerySort sort;
    private final SortDir dir;
    private final Long page;
    private final Long limit;
    private final List<String> tags;

    private PetiteRequeteListHarborTinyQueryQueriesOptions(Builder builder) {
        this.dataDockId = builder.dataDockId;
        this.visibility = builder.visibility;
        this.search = builder.search;
        this.mine = builder.mine;
        this.scheduled = builder.scheduled;
        this.failing = builder.failing;
        this.suspended = builder.suspended;
        this.neverRun = builder.neverRun;
        this.sort = builder.sort;
        this.dir = builder.dir;
        this.page = builder.page;
        this.limit = builder.limit;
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
    public static PetiteRequeteListHarborTinyQueryQueriesOptions none() {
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
        builder.visibility = visibility;
        builder.search = search;
        builder.mine = mine;
        builder.scheduled = scheduled;
        builder.failing = failing;
        builder.suspended = suspended;
        builder.neverRun = neverRun;
        builder.sort = sort;
        builder.dir = dir;
        builder.page = page;
        builder.limit = limit;
        builder.tags = tags;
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
     * Filter: private or team
     *
     * @return the value, empty when unset
     */
    public Optional<String> visibility() {
        return Optional.ofNullable(visibility);
    }

    /**
     * Search in title/description
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * Only my queries
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> mine() {
        return Optional.ofNullable(mine);
    }

    /**
     * true: only scheduled queries, false: only unscheduled ones
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> scheduled() {
        return Optional.ofNullable(scheduled);
    }

    /**
     * true: only queries failing 3+ runs in a row
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> failing() {
        return Optional.ofNullable(failing);
    }

    /**
     * true: only paused schedules, false: only live ones
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> suspended() {
        return Optional.ofNullable(suspended);
    }

    /**
     * true: only schedules that have never attempted a run
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> neverRun() {
        return Optional.ofNullable(neverRun);
    }

    /**
     * Column to order by. Absent defaults to updated_at descending.
     *
     * @return the value, empty when unset
     */
    public Optional<SavedQuerySort> sort() {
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
     * Zero-based page index. Absent defaults to the first page.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> page() {
        return Optional.ofNullable(page);
    }

    /**
     * Page size, clamped to [1, 200]. Absent defaults to 50.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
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
        PetiteRequeteListHarborTinyQueryQueriesOptions that =
                (PetiteRequeteListHarborTinyQueryQueriesOptions) o;
        return Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(visibility, that.visibility)
                && Objects.equals(search, that.search)
                && Objects.equals(mine, that.mine)
                && Objects.equals(scheduled, that.scheduled)
                && Objects.equals(failing, that.failing)
                && Objects.equals(suspended, that.suspended)
                && Objects.equals(neverRun, that.neverRun)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir)
                && Objects.equals(page, that.page)
                && Objects.equals(limit, that.limit)
                && Objects.equals(tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                dataDockId,
                visibility,
                search,
                mine,
                scheduled,
                failing,
                suspended,
                neverRun,
                sort,
                dir,
                page,
                limit,
                tags);
    }

    @Override
    public String toString() {
        return "PetiteRequeteListHarborTinyQueryQueriesOptions{"
                + "dataDockId="
                + dataDockId
                + ", visibility="
                + visibility
                + ", search="
                + search
                + ", mine="
                + mine
                + ", scheduled="
                + scheduled
                + ", failing="
                + failing
                + ", suspended="
                + suspended
                + ", neverRun="
                + neverRun
                + ", sort="
                + sort
                + ", dir="
                + dir
                + ", page="
                + page
                + ", limit="
                + limit
                + ", tags="
                + tags
                + "}";
    }

    /** Builds {@link PetiteRequeteListHarborTinyQueryQueriesOptions}. */
    public static final class Builder {
        private UUID dataDockId;
        private String visibility;
        private String search;
        private Boolean mine;
        private Boolean scheduled;
        private Boolean failing;
        private Boolean suspended;
        private Boolean neverRun;
        private SavedQuerySort sort;
        private SortDir dir;
        private Long page;
        private Long limit;
        private List<String> tags;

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
         * Filter: private or team
         *
         * @param visibility the value, null to leave it out
         * @return this builder
         */
        public Builder visibility(String visibility) {
            this.visibility = visibility;
            return this;
        }

        /**
         * Search in title/description
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * Only my queries
         *
         * @param mine the value, null to leave it out
         * @return this builder
         */
        public Builder mine(Boolean mine) {
            this.mine = mine;
            return this;
        }

        /**
         * true: only scheduled queries, false: only unscheduled ones
         *
         * @param scheduled the value, null to leave it out
         * @return this builder
         */
        public Builder scheduled(Boolean scheduled) {
            this.scheduled = scheduled;
            return this;
        }

        /**
         * true: only queries failing 3+ runs in a row
         *
         * @param failing the value, null to leave it out
         * @return this builder
         */
        public Builder failing(Boolean failing) {
            this.failing = failing;
            return this;
        }

        /**
         * true: only paused schedules, false: only live ones
         *
         * @param suspended the value, null to leave it out
         * @return this builder
         */
        public Builder suspended(Boolean suspended) {
            this.suspended = suspended;
            return this;
        }

        /**
         * true: only schedules that have never attempted a run
         *
         * @param neverRun the value, null to leave it out
         * @return this builder
         */
        public Builder neverRun(Boolean neverRun) {
            this.neverRun = neverRun;
            return this;
        }

        /**
         * Column to order by. Absent defaults to updated_at descending.
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(SavedQuerySort sort) {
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
         * Page size, clamped to [1, 200]. Absent defaults to 50.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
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
        public PetiteRequeteListHarborTinyQueryQueriesOptions build() {
            return new PetiteRequeteListHarborTinyQueryQueriesOptions(this);
        }
    }
}
