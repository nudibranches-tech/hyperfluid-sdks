// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.RefStatus;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code countPipelineRefs}, immutable: build them with {@link #builder()}.
 */
public final class PipelinesCountPipelineRefsOptions {
    private final RefStatus status;
    private final String key;
    private final Boolean locked;
    private final OffsetDateTime updatedAtBefore;
    private final OffsetDateTime updatedAtAfter;

    private PipelinesCountPipelineRefsOptions(Builder builder) {
        this.status = builder.status;
        this.key = builder.key;
        this.locked = builder.locked;
        this.updatedAtBefore = builder.updatedAtBefore;
        this.updatedAtAfter = builder.updatedAtAfter;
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
    public static PipelinesCountPipelineRefsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.status = status;
        builder.key = key;
        builder.locked = locked;
        builder.updatedAtBefore = updatedAtBefore;
        builder.updatedAtAfter = updatedAtAfter;
        return builder;
    }

    /**
     * The {@code status} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<RefStatus> status() {
        return Optional.ofNullable(status);
    }

    /**
     * The {@code key} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> key() {
        return Optional.ofNullable(key);
    }

    /**
     * The {@code locked} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> locked() {
        return Optional.ofNullable(locked);
    }

    /**
     * The {@code updated_at_before} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> updatedAtBefore() {
        return Optional.ofNullable(updatedAtBefore);
    }

    /**
     * The {@code updated_at_after} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> updatedAtAfter() {
        return Optional.ofNullable(updatedAtAfter);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PipelinesCountPipelineRefsOptions that = (PipelinesCountPipelineRefsOptions) o;
        return Objects.equals(status, that.status)
                && Objects.equals(key, that.key)
                && Objects.equals(locked, that.locked)
                && Objects.equals(updatedAtBefore, that.updatedAtBefore)
                && Objects.equals(updatedAtAfter, that.updatedAtAfter);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, key, locked, updatedAtBefore, updatedAtAfter);
    }

    @Override
    public String toString() {
        return "PipelinesCountPipelineRefsOptions{"
                + "status="
                + status
                + ", key="
                + key
                + ", locked="
                + locked
                + ", updatedAtBefore="
                + updatedAtBefore
                + ", updatedAtAfter="
                + updatedAtAfter
                + "}";
    }

    /** Builds {@link PipelinesCountPipelineRefsOptions}. */
    public static final class Builder {
        private RefStatus status;
        private String key;
        private Boolean locked;
        private OffsetDateTime updatedAtBefore;
        private OffsetDateTime updatedAtAfter;

        private Builder() {}

        /**
         * The {@code status} parameter.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(RefStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code key} parameter.
         *
         * @param key the value, null to leave it out
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code locked} parameter.
         *
         * @param locked the value, null to leave it out
         * @return this builder
         */
        public Builder locked(Boolean locked) {
            this.locked = locked;
            return this;
        }

        /**
         * The {@code updated_at_before} parameter.
         *
         * @param updatedAtBefore the value, null to leave it out
         * @return this builder
         */
        public Builder updatedAtBefore(OffsetDateTime updatedAtBefore) {
            this.updatedAtBefore = updatedAtBefore;
            return this;
        }

        /**
         * The {@code updated_at_after} parameter.
         *
         * @param updatedAtAfter the value, null to leave it out
         * @return this builder
         */
        public Builder updatedAtAfter(OffsetDateTime updatedAtAfter) {
            this.updatedAtAfter = updatedAtAfter;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PipelinesCountPipelineRefsOptions build() {
            return new PipelinesCountPipelineRefsOptions(this);
        }
    }
}
