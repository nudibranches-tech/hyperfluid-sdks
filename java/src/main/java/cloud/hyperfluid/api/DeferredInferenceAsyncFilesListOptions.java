// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.LlmAsyncFilePurpose;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class DeferredInferenceAsyncFilesListOptions {
    private final LlmAsyncFilePurpose purpose;
    private final UUID after;
    private final Integer limit;

    private DeferredInferenceAsyncFilesListOptions(Builder builder) {
        this.purpose = builder.purpose;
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
    public static DeferredInferenceAsyncFilesListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.purpose = purpose;
        builder.after = after;
        builder.limit = limit;
        return builder;
    }

    /**
     * The {@code purpose} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<LlmAsyncFilePurpose> purpose() {
        return Optional.ofNullable(purpose);
    }

    /**
     * <code>id</code> of the last file of the previous page.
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
        DeferredInferenceAsyncFilesListOptions that = (DeferredInferenceAsyncFilesListOptions) o;
        return Objects.equals(purpose, that.purpose)
                && Objects.equals(after, that.after)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(purpose, after, limit);
    }

    @Override
    public String toString() {
        return "DeferredInferenceAsyncFilesListOptions{"
                + "purpose="
                + purpose
                + ", after="
                + after
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link DeferredInferenceAsyncFilesListOptions}. */
    public static final class Builder {
        private LlmAsyncFilePurpose purpose;
        private UUID after;
        private Integer limit;

        private Builder() {}

        /**
         * The {@code purpose} parameter.
         *
         * @param purpose the value, null to leave it out
         * @return this builder
         */
        public Builder purpose(LlmAsyncFilePurpose purpose) {
            this.purpose = purpose;
            return this;
        }

        /**
         * <code>id</code> of the last file of the previous page.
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
        public DeferredInferenceAsyncFilesListOptions build() {
            return new DeferredInferenceAsyncFilesListOptions(this);
        }
    }
}
