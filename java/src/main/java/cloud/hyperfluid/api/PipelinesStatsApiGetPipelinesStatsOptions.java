// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code getPipelinesStats}, immutable: build them with {@link #builder()}.
 */
public final class PipelinesStatsApiGetPipelinesStatsOptions {
    private final UUID harborId;

    private PipelinesStatsApiGetPipelinesStatsOptions(Builder builder) {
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
    public static PipelinesStatsApiGetPipelinesStatsOptions none() {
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
     * match). Absent covers the whole org. Authorized as the list route is: against this harbor
     * when given, against the whole organization when not.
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
        PipelinesStatsApiGetPipelinesStatsOptions that =
                (PipelinesStatsApiGetPipelinesStatsOptions) o;
        return Objects.equals(harborId, that.harborId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(harborId);
    }

    @Override
    public String toString() {
        return "PipelinesStatsApiGetPipelinesStatsOptions{" + "harborId=" + harborId + "}";
    }

    /** Builds {@link PipelinesStatsApiGetPipelinesStatsOptions}. */
    public static final class Builder {
        private UUID harborId;

        private Builder() {}

        /**
         * Restrict the counts and <code>recent</code> rows to one harbor of this organization
         * (exact match). Absent covers the whole org. Authorized as the list route is: against this
         * harbor when given, against the whole organization when not.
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
        public PipelinesStatsApiGetPipelinesStatsOptions build() {
            return new PipelinesStatsApiGetPipelinesStatsOptions(this);
        }
    }
}
