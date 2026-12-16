// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.InventoryKind;
import cloud.hyperfluid.models.InventoryStatus;
import cloud.hyperfluid.models.ResourceSort;
import cloud.hyperfluid.models.SortDir;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code listOrganizationResources}, immutable: build them with {@link
 * #builder()}.
 */
public final class InventoryListOrganizationResourcesOptions {
    private final Boolean mine;
    private final String q;
    private final Long page;
    private final Long perPage;
    private final ResourceSort sort;
    private final SortDir dir;
    private final List<InventoryKind> kind;
    private final List<UUID> environmentId;
    private final List<InventoryStatus> status;

    private InventoryListOrganizationResourcesOptions(Builder builder) {
        this.mine = builder.mine;
        this.q = builder.q;
        this.page = builder.page;
        this.perPage = builder.perPage;
        this.sort = builder.sort;
        this.dir = builder.dir;
        this.kind = builder.kind;
        this.environmentId = builder.environmentId;
        this.status = builder.status;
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
    public static InventoryListOrganizationResourcesOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.mine = mine;
        builder.q = q;
        builder.page = page;
        builder.perPage = perPage;
        builder.sort = sort;
        builder.dir = dir;
        builder.kind = kind;
        builder.environmentId = environmentId;
        builder.status = status;
        return builder;
    }

    /**
     * Only resources the caller owns.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> mine() {
        return Optional.ofNullable(mine);
    }

    /**
     * Case-insensitive substring of the name.
     *
     * @return the value, empty when unset
     */
    public Optional<String> q() {
        return Optional.ofNullable(q);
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
     * Page size, clamped to <code>[1, 100]</code>. Absent defaults to 50.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> perPage() {
        return Optional.ofNullable(perPage);
    }

    /**
     * Column to order by. Absent keeps the default, name ascending.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceSort> sort() {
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
     * Keep only resources of any of these kinds. Repeat the parameter for several (<code>
     * ?kind=a&amp;kind=b</code>). Absent: every kind.
     *
     * @return the value, empty when unset
     */
    public Optional<List<InventoryKind>> kind() {
        return Optional.ofNullable(kind);
    }

    /**
     * Keep only resources of any of these environments. Repeat the parameter for several. Absent:
     * every environment.
     *
     * @return the value, empty when unset
     */
    public Optional<List<UUID>> environmentId() {
        return Optional.ofNullable(environmentId);
    }

    /**
     * Keep only resources in any of these statuses. Repeat the parameter for several. Absent: every
     * status.
     *
     * @return the value, empty when unset
     */
    public Optional<List<InventoryStatus>> status() {
        return Optional.ofNullable(status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        InventoryListOrganizationResourcesOptions that =
                (InventoryListOrganizationResourcesOptions) o;
        return Objects.equals(mine, that.mine)
                && Objects.equals(q, that.q)
                && Objects.equals(page, that.page)
                && Objects.equals(perPage, that.perPage)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir)
                && Objects.equals(kind, that.kind)
                && Objects.equals(environmentId, that.environmentId)
                && Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mine, q, page, perPage, sort, dir, kind, environmentId, status);
    }

    @Override
    public String toString() {
        return "InventoryListOrganizationResourcesOptions{"
                + "mine="
                + mine
                + ", q="
                + q
                + ", page="
                + page
                + ", perPage="
                + perPage
                + ", sort="
                + sort
                + ", dir="
                + dir
                + ", kind="
                + kind
                + ", environmentId="
                + environmentId
                + ", status="
                + status
                + "}";
    }

    /** Builds {@link InventoryListOrganizationResourcesOptions}. */
    public static final class Builder {
        private Boolean mine;
        private String q;
        private Long page;
        private Long perPage;
        private ResourceSort sort;
        private SortDir dir;
        private List<InventoryKind> kind;
        private List<UUID> environmentId;
        private List<InventoryStatus> status;

        private Builder() {}

        /**
         * Only resources the caller owns.
         *
         * @param mine the value, null to leave it out
         * @return this builder
         */
        public Builder mine(Boolean mine) {
            this.mine = mine;
            return this;
        }

        /**
         * Case-insensitive substring of the name.
         *
         * @param q the value, null to leave it out
         * @return this builder
         */
        public Builder q(String q) {
            this.q = q;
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
         * Page size, clamped to <code>[1, 100]</code>. Absent defaults to 50.
         *
         * @param perPage the value, null to leave it out
         * @return this builder
         */
        public Builder perPage(Long perPage) {
            this.perPage = perPage;
            return this;
        }

        /**
         * Column to order by. Absent keeps the default, name ascending.
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(ResourceSort sort) {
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
         * Keep only resources of any of these kinds. Repeat the parameter for several (<code>
         * ?kind=a&amp;kind=b</code>). Absent: every kind.
         *
         * @param kind the value, null to leave it out
         * @return this builder
         */
        public Builder kind(List<InventoryKind> kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Keep only resources of any of these environments. Repeat the parameter for several.
         * Absent: every environment.
         *
         * @param environmentId the value, null to leave it out
         * @return this builder
         */
        public Builder environmentId(List<UUID> environmentId) {
            this.environmentId = environmentId;
            return this;
        }

        /**
         * Keep only resources in any of these statuses. Repeat the parameter for several. Absent:
         * every status.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<InventoryStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public InventoryListOrganizationResourcesOptions build() {
            return new InventoryListOrganizationResourcesOptions(this);
        }
    }
}
