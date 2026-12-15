// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.DirectAccessChangeSort;
import cloud.hyperfluid.models.SortDir;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class AccessRequestsAccessDirectChangesListOptions {
    private final Boolean acknowledged;
    private final String cursor;
    private final Integer limit;
    private final DirectAccessChangeSort sort;
    private final SortDir dir;

    private AccessRequestsAccessDirectChangesListOptions(Builder builder) {
        this.acknowledged = builder.acknowledged;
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
    public static AccessRequestsAccessDirectChangesListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.acknowledged = acknowledged;
        builder.cursor = cursor;
        builder.limit = limit;
        builder.sort = sort;
        builder.dir = dir;
        return builder;
    }

    /**
     * Only the acknowledged (<code>true</code>) or only the unacknowledged (<code>false</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> acknowledged() {
        return Optional.ofNullable(acknowledged);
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
     * Changes per page: 50 by default, 200 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Column to order the changes by. Absent keeps the default, newest first.
     *
     * @return the value, empty when unset
     */
    public Optional<DirectAccessChangeSort> sort() {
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
        AccessRequestsAccessDirectChangesListOptions that =
                (AccessRequestsAccessDirectChangesListOptions) o;
        return Objects.equals(acknowledged, that.acknowledged)
                && Objects.equals(cursor, that.cursor)
                && Objects.equals(limit, that.limit)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir);
    }

    @Override
    public int hashCode() {
        return Objects.hash(acknowledged, cursor, limit, sort, dir);
    }

    @Override
    public String toString() {
        return "AccessRequestsAccessDirectChangesListOptions{"
                + "acknowledged="
                + acknowledged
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

    /** Builds {@link AccessRequestsAccessDirectChangesListOptions}. */
    public static final class Builder {
        private Boolean acknowledged;
        private String cursor;
        private Integer limit;
        private DirectAccessChangeSort sort;
        private SortDir dir;

        private Builder() {}

        /**
         * Only the acknowledged (<code>true</code>) or only the unacknowledged (<code>false</code>
         * ).
         *
         * @param acknowledged the value, null to leave it out
         * @return this builder
         */
        public Builder acknowledged(Boolean acknowledged) {
            this.acknowledged = acknowledged;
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
         * Changes per page: 50 by default, 200 at most.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Column to order the changes by. Absent keeps the default, newest first.
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(DirectAccessChangeSort sort) {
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
        public AccessRequestsAccessDirectChangesListOptions build() {
            return new AccessRequestsAccessDirectChangesListOptions(this);
        }
    }
}
