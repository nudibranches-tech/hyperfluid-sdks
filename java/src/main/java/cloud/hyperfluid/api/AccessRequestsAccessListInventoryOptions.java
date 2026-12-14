// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.AccessInventorySort;
import cloud.hyperfluid.models.InventoryFilter;
import cloud.hyperfluid.models.SortDir;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code listInventory}, immutable: build them with {@link #builder()}. */
public final class AccessRequestsAccessListInventoryOptions {
    private final InventoryFilter filter;
    private final UUID harborId;
    private final String principalType;
    private final UUID principalId;
    private final String cursor;
    private final Integer limit;
    private final AccessInventorySort sort;
    private final SortDir dir;

    private AccessRequestsAccessListInventoryOptions(Builder builder) {
        this.filter = builder.filter;
        this.harborId = builder.harborId;
        this.principalType = builder.principalType;
        this.principalId = builder.principalId;
        this.cursor = builder.cursor;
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
    public static AccessRequestsAccessListInventoryOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.filter = filter;
        builder.harborId = harborId;
        builder.principalType = principalType;
        builder.principalId = principalId;
        builder.cursor = cursor;
        builder.limit = limit;
        builder.sort = sort;
        builder.dir = dir;
        return builder;
    }

    /**
     * Keep the lines that answer one question.
     *
     * @return the value, empty when unset
     */
    public Optional<InventoryFilter> filter() {
        return Optional.ofNullable(filter);
    }

    /**
     * Only the access that reaches this environment.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> harborId() {
        return Optional.ofNullable(harborId);
    }

    /**
     * <code>user</code> or <code>service_account</code>; with <code>principal_id</code>, only that
     * principal's access.
     *
     * @return the value, empty when unset
     */
    public Optional<String> principalType() {
        return Optional.ofNullable(principalType);
    }

    /**
     * The {@code principal_id} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> principalId() {
        return Optional.ofNullable(principalId);
    }

    /**
     * The <code>next_cursor</code> of the previous page.
     *
     * @return the value, empty when unset
     */
    public Optional<String> cursor() {
        return Optional.ofNullable(cursor);
    }

    /**
     * Lines per page: 50 by default, 200 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Column to order the lines by, over every page. Absent keeps the default, by principal.
     *
     * @return the value, empty when unset
     */
    public Optional<AccessInventorySort> sort() {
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
        AccessRequestsAccessListInventoryOptions that =
                (AccessRequestsAccessListInventoryOptions) o;
        return Objects.equals(filter, that.filter)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(cursor, that.cursor)
                && Objects.equals(limit, that.limit)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir);
    }

    @Override
    public int hashCode() {
        return Objects.hash(filter, harborId, principalType, principalId, cursor, limit, sort, dir);
    }

    @Override
    public String toString() {
        return "AccessRequestsAccessListInventoryOptions{"
                + "filter="
                + filter
                + ", harborId="
                + harborId
                + ", principalType="
                + principalType
                + ", principalId="
                + principalId
                + ", cursor="
                + cursor
                + ", limit="
                + limit
                + ", sort="
                + sort
                + ", dir="
                + dir
                + "}";
    }

    /** Builds {@link AccessRequestsAccessListInventoryOptions}. */
    public static final class Builder {
        private InventoryFilter filter;
        private UUID harborId;
        private String principalType;
        private UUID principalId;
        private String cursor;
        private Integer limit;
        private AccessInventorySort sort;
        private SortDir dir;

        private Builder() {}

        /**
         * Keep the lines that answer one question.
         *
         * @param filter the value, null to leave it out
         * @return this builder
         */
        public Builder filter(InventoryFilter filter) {
            this.filter = filter;
            return this;
        }

        /**
         * Only the access that reaches this environment.
         *
         * @param harborId the value, null to leave it out
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * <code>user</code> or <code>service_account</code>; with <code>principal_id</code>, only
         * that principal's access.
         *
         * @param principalType the value, null to leave it out
         * @return this builder
         */
        public Builder principalType(String principalType) {
            this.principalType = principalType;
            return this;
        }

        /**
         * The {@code principal_id} parameter.
         *
         * @param principalId the value, null to leave it out
         * @return this builder
         */
        public Builder principalId(UUID principalId) {
            this.principalId = principalId;
            return this;
        }

        /**
         * The <code>next_cursor</code> of the previous page.
         *
         * @param cursor the value, null to leave it out
         * @return this builder
         */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        /**
         * Lines per page: 50 by default, 200 at most.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Column to order the lines by, over every page. Absent keeps the default, by principal.
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(AccessInventorySort sort) {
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
        public AccessRequestsAccessListInventoryOptions build() {
            return new AccessRequestsAccessListInventoryOptions(this);
        }
    }
}
