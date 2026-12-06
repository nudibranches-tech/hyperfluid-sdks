// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.RegisterRoute;
import cloud.hyperfluid.models.RequestKind;
import cloud.hyperfluid.models.RequestState;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listRegister}, immutable: build them with {@link #builder()}. */
public final class AccessRequestsRequestsListRegisterOptions {
    private final String cursor;
    private final Integer limit;
    private final OffsetDateTime from;
    private final OffsetDateTime to;
    private final RequestKind kind;
    private final RequestState state;
    private final RegisterRoute route;

    private AccessRequestsRequestsListRegisterOptions(Builder builder) {
        this.cursor = builder.cursor;
        this.limit = builder.limit;
        this.from = builder.from;
        this.to = builder.to;
        this.kind = builder.kind;
        this.state = builder.state;
        this.route = builder.route;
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
    public static AccessRequestsRequestsListRegisterOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.cursor = cursor;
        builder.limit = limit;
        builder.from = from;
        builder.to = to;
        builder.kind = kind;
        builder.state = state;
        builder.route = route;
        return builder;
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
     * Entries per page: 50 by default, 100 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Entries created at or after this time.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> from() {
        return Optional.ofNullable(from);
    }

    /**
     * Entries created at or before this time.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> to() {
        return Optional.ofNullable(to);
    }

    /**
     * Only requests of this kind; leaves out the direct changes.
     *
     * @return the value, empty when unset
     */
    public Optional<RequestKind> kind() {
        return Optional.ofNullable(kind);
    }

    /**
     * Only requests in this state; leaves out the direct changes.
     *
     * @return the value, empty when unset
     */
    public Optional<RequestState> state() {
        return Optional.ofNullable(state);
    }

    /**
     * Only requests, or only the changes made outside a request.
     *
     * @return the value, empty when unset
     */
    public Optional<RegisterRoute> route() {
        return Optional.ofNullable(route);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AccessRequestsRequestsListRegisterOptions that =
                (AccessRequestsRequestsListRegisterOptions) o;
        return Objects.equals(cursor, that.cursor)
                && Objects.equals(limit, that.limit)
                && Objects.equals(from, that.from)
                && Objects.equals(to, that.to)
                && Objects.equals(kind, that.kind)
                && Objects.equals(state, that.state)
                && Objects.equals(route, that.route);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cursor, limit, from, to, kind, state, route);
    }

    @Override
    public String toString() {
        return "AccessRequestsRequestsListRegisterOptions{"
                + "cursor="
                + cursor
                + ", limit="
                + limit
                + ", from="
                + from
                + ", to="
                + to
                + ", kind="
                + kind
                + ", state="
                + state
                + ", route="
                + route
                + "}";
    }

    /** Builds {@link AccessRequestsRequestsListRegisterOptions}. */
    public static final class Builder {
        private String cursor;
        private Integer limit;
        private OffsetDateTime from;
        private OffsetDateTime to;
        private RequestKind kind;
        private RequestState state;
        private RegisterRoute route;

        private Builder() {}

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
         * Entries per page: 50 by default, 100 at most.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Entries created at or after this time.
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * Entries created at or before this time.
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
            return this;
        }

        /**
         * Only requests of this kind; leaves out the direct changes.
         *
         * @param kind the value, null to leave it out
         * @return this builder
         */
        public Builder kind(RequestKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Only requests in this state; leaves out the direct changes.
         *
         * @param state the value, null to leave it out
         * @return this builder
         */
        public Builder state(RequestState state) {
            this.state = state;
            return this;
        }

        /**
         * Only requests, or only the changes made outside a request.
         *
         * @param route the value, null to leave it out
         * @return this builder
         */
        public Builder route(RegisterRoute route) {
            this.route = route;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AccessRequestsRequestsListRegisterOptions build() {
            return new AccessRequestsRequestsListRegisterOptions(this);
        }
    }
}
