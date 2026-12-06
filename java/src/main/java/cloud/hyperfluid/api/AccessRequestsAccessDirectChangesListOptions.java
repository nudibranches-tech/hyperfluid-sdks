// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class AccessRequestsAccessDirectChangesListOptions {
    private final Boolean acknowledged;
    private final String cursor;
    private final Integer limit;

    private AccessRequestsAccessDirectChangesListOptions(Builder builder) {
        this.acknowledged = builder.acknowledged;
        this.cursor = builder.cursor;
        this.limit = builder.limit;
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
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(acknowledged, cursor, limit);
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
                + "}";
    }

    /** Builds {@link AccessRequestsAccessDirectChangesListOptions}. */
    public static final class Builder {
        private Boolean acknowledged;
        private String cursor;
        private Integer limit;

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
         * The parameters.
         *
         * @return immutable parameters
         */
        public AccessRequestsAccessDirectChangesListOptions build() {
            return new AccessRequestsAccessDirectChangesListOptions(this);
        }
    }
}
