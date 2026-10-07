// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code getPipelinesStats}, immutable: build them with {@link #builder()}.
 */
public final class PipelinesGetPipelinesStatsOptions {
    private final UUID harborId;

    private PipelinesGetPipelinesStatsOptions(Builder builder) {
        this.harborId = builder.harborId;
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
    public static PipelinesGetPipelinesStatsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.harborId = harborId;
        return builder;
    }

    /**
     * Restrict the counts and <code>recent</code> rows to one harbor of this organization (exact
     * match). Absent covers the whole org.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> harborId() {
        return Optional.ofNullable(harborId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PipelinesGetPipelinesStatsOptions that = (PipelinesGetPipelinesStatsOptions) o;
        return Objects.equals(harborId, that.harborId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(harborId);
    }

    @Override
    public String toString() {
        return "PipelinesGetPipelinesStatsOptions{" + "harborId=" + harborId + "}";
    }

    /** Builds {@link PipelinesGetPipelinesStatsOptions}. */
    public static final class Builder {
        private UUID harborId;

        private Builder() {}

        /**
         * Restrict the counts and <code>recent</code> rows to one harbor of this organization
         * (exact match). Absent covers the whole org.
         *
         * @param harborId the value, null to leave it out
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PipelinesGetPipelinesStatsOptions build() {
            return new PipelinesGetPipelinesStatsOptions(this);
        }
    }
}
