// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.LlmAsyncJobKind;
import cloud.hyperfluid.models.LlmAsyncJobState;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class DeferredInferenceAsyncJobsListOptions {
    private final LlmAsyncJobState state;
    private final LlmAsyncJobKind kind;
    private final UUID after;
    private final Integer limit;

    private DeferredInferenceAsyncJobsListOptions(Builder builder) {
        this.state = builder.state;
        this.kind = builder.kind;
        this.after = builder.after;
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
    public static DeferredInferenceAsyncJobsListOptions none() {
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
        builder.kind = kind;
        builder.after = after;
        builder.limit = limit;
        return builder;
    }

    /**
     * Only jobs in this state.
     *
     * @return the value, empty when unset
     */
    public Optional<LlmAsyncJobState> state() {
        return Optional.ofNullable(state);
    }

    /**
     * Only batches, or only async requests.
     *
     * @return the value, empty when unset
     */
    public Optional<LlmAsyncJobKind> kind() {
        return Optional.ofNullable(kind);
    }

    /**
     * <code>id</code> of the last job of the previous page.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> after() {
        return Optional.ofNullable(after);
    }

    /**
     * Page size, 1 to 100, default 20.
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
        DeferredInferenceAsyncJobsListOptions that = (DeferredInferenceAsyncJobsListOptions) o;
        return Objects.equals(state, that.state)
                && Objects.equals(kind, that.kind)
                && Objects.equals(after, that.after)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(state, kind, after, limit);
    }

    @Override
    public String toString() {
        return "DeferredInferenceAsyncJobsListOptions{"
                + "state="
                + state
                + ", kind="
                + kind
                + ", after="
                + after
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link DeferredInferenceAsyncJobsListOptions}. */
    public static final class Builder {
        private LlmAsyncJobState state;
        private LlmAsyncJobKind kind;
        private UUID after;
        private Integer limit;

        private Builder() {}

        /**
         * Only jobs in this state.
         *
         * @param state the value, null to leave it out
         * @return this builder
         */
        public Builder state(LlmAsyncJobState state) {
            this.state = state;
            return this;
        }

        /**
         * Only batches, or only async requests.
         *
         * @param kind the value, null to leave it out
         * @return this builder
         */
        public Builder kind(LlmAsyncJobKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * <code>id</code> of the last job of the previous page.
         *
         * @param after the value, null to leave it out
         * @return this builder
         */
        public Builder after(UUID after) {
            this.after = after;
            return this;
        }

        /**
         * Page size, 1 to 100, default 20.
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
        public DeferredInferenceAsyncJobsListOptions build() {
            return new DeferredInferenceAsyncJobsListOptions(this);
        }
    }
}
