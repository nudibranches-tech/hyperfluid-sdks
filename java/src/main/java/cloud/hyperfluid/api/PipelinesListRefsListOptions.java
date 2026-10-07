// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.RefStatus;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code listRefsList}, immutable: build them with {@link #builder()}. */
public final class PipelinesListRefsListOptions {
    private final UUID pipelineId;
    private final String pipelineChecksum;
    private final RefStatus status;
    private final String key;
    private final OffsetDateTime updatedAtBefore;
    private final OffsetDateTime updatedAtAfter;
    private final Boolean lock;
    private final UUID lockedBy;
    private final Long limit;
    private final Long offset;

    private PipelinesListRefsListOptions(Builder builder) {
        this.pipelineId = builder.pipelineId;
        this.pipelineChecksum = builder.pipelineChecksum;
        this.status = builder.status;
        this.key = builder.key;
        this.updatedAtBefore = builder.updatedAtBefore;
        this.updatedAtAfter = builder.updatedAtAfter;
        this.lock = builder.lock;
        this.lockedBy = builder.lockedBy;
        this.limit = builder.limit;
        this.offset = builder.offset;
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
    public static PipelinesListRefsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.pipelineId = pipelineId;
        builder.pipelineChecksum = pipelineChecksum;
        builder.status = status;
        builder.key = key;
        builder.updatedAtBefore = updatedAtBefore;
        builder.updatedAtAfter = updatedAtAfter;
        builder.lock = lock;
        builder.lockedBy = lockedBy;
        builder.limit = limit;
        builder.offset = offset;
        return builder;
    }

    /**
     * The {@code pipeline_id} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> pipelineId() {
        return Optional.ofNullable(pipelineId);
    }

    /**
     * The {@code pipeline_checksum} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> pipelineChecksum() {
        return Optional.ofNullable(pipelineChecksum);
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

    /**
     * Whether to lock the references listed
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> lock() {
        return Optional.ofNullable(lock);
    }

    /**
     * The {@code locked_by} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> lockedBy() {
        return Optional.ofNullable(lockedBy);
    }

    /**
     * The {@code limit} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * The {@code offset} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> offset() {
        return Optional.ofNullable(offset);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PipelinesListRefsListOptions that = (PipelinesListRefsListOptions) o;
        return Objects.equals(pipelineId, that.pipelineId)
                && Objects.equals(pipelineChecksum, that.pipelineChecksum)
                && Objects.equals(status, that.status)
                && Objects.equals(key, that.key)
                && Objects.equals(updatedAtBefore, that.updatedAtBefore)
                && Objects.equals(updatedAtAfter, that.updatedAtAfter)
                && Objects.equals(lock, that.lock)
                && Objects.equals(lockedBy, that.lockedBy)
                && Objects.equals(limit, that.limit)
                && Objects.equals(offset, that.offset);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                pipelineId,
                pipelineChecksum,
                status,
                key,
                updatedAtBefore,
                updatedAtAfter,
                lock,
                lockedBy,
                limit,
                offset);
    }

    @Override
    public String toString() {
        return "PipelinesListRefsListOptions{"
                + "pipelineId="
                + pipelineId
                + ", pipelineChecksum="
                + pipelineChecksum
                + ", status="
                + status
                + ", key="
                + key
                + ", updatedAtBefore="
                + updatedAtBefore
                + ", updatedAtAfter="
                + updatedAtAfter
                + ", lock="
                + lock
                + ", lockedBy="
                + lockedBy
                + ", limit="
                + limit
                + ", offset="
                + offset
                + "}";
    }

    /** Builds {@link PipelinesListRefsListOptions}. */
    public static final class Builder {
        private UUID pipelineId;
        private String pipelineChecksum;
        private RefStatus status;
        private String key;
        private OffsetDateTime updatedAtBefore;
        private OffsetDateTime updatedAtAfter;
        private Boolean lock;
        private UUID lockedBy;
        private Long limit;
        private Long offset;

        private Builder() {}

        /**
         * The {@code pipeline_id} parameter.
         *
         * @param pipelineId the value, null to leave it out
         * @return this builder
         */
        public Builder pipelineId(UUID pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }

        /**
         * The {@code pipeline_checksum} parameter.
         *
         * @param pipelineChecksum the value, null to leave it out
         * @return this builder
         */
        public Builder pipelineChecksum(String pipelineChecksum) {
            this.pipelineChecksum = pipelineChecksum;
            return this;
        }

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
         * Whether to lock the references listed
         *
         * @param lock the value, null to leave it out
         * @return this builder
         */
        public Builder lock(Boolean lock) {
            this.lock = lock;
            return this;
        }

        /**
         * The {@code locked_by} parameter.
         *
         * @param lockedBy the value, null to leave it out
         * @return this builder
         */
        public Builder lockedBy(UUID lockedBy) {
            this.lockedBy = lockedBy;
            return this;
        }

        /**
         * The {@code limit} parameter.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The {@code offset} parameter.
         *
         * @param offset the value, null to leave it out
         * @return this builder
         */
        public Builder offset(Long offset) {
            this.offset = offset;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PipelinesListRefsListOptions build() {
            return new PipelinesListRefsListOptions(this);
        }
    }
}
