// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.RequestState;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listMine}, immutable: build them with {@link #builder()}. */
public final class AccessRequestsRequestsListMineOptions {
    private final RequestState state;

    private AccessRequestsRequestsListMineOptions(Builder builder) {
        this.state = builder.state;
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
    public static AccessRequestsRequestsListMineOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.state = state;
        return builder;
    }

    /**
     * Only the requests in this state.
     *
     * @return the value, empty when unset
     */
    public Optional<RequestState> state() {
        return Optional.ofNullable(state);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AccessRequestsRequestsListMineOptions that = (AccessRequestsRequestsListMineOptions) o;
        return Objects.equals(state, that.state);
    }

    @Override
    public int hashCode() {
        return Objects.hash(state);
    }

    @Override
    public String toString() {
        return "AccessRequestsRequestsListMineOptions{" + "state=" + state + "}";
    }

    /** Builds {@link AccessRequestsRequestsListMineOptions}. */
    public static final class Builder {
        private RequestState state;

        private Builder() {}

        /**
         * Only the requests in this state.
         *
         * @param state the value, null to leave it out
         * @return this builder
         */
        public Builder state(RequestState state) {
            this.state = state;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AccessRequestsRequestsListMineOptions build() {
            return new AccessRequestsRequestsListMineOptions(this);
        }
    }
}
