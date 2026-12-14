// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code retrieveCompare}, immutable: build them with {@link #builder()}.
 */
public final class YggdrasilChangesRetrieveCompareOptions {
    private final UUID runId;

    private YggdrasilChangesRetrieveCompareOptions(Builder builder) {
        this.runId = builder.runId;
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
    public static YggdrasilChangesRetrieveCompareOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.runId = runId;
        return builder;
    }

    /**
     * One run of the Change: the commits it pushed, instead of the whole Change.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> runId() {
        return Optional.ofNullable(runId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggdrasilChangesRetrieveCompareOptions that = (YggdrasilChangesRetrieveCompareOptions) o;
        return Objects.equals(runId, that.runId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(runId);
    }

    @Override
    public String toString() {
        return "YggdrasilChangesRetrieveCompareOptions{" + "runId=" + runId + "}";
    }

    /** Builds {@link YggdrasilChangesRetrieveCompareOptions}. */
    public static final class Builder {
        private UUID runId;

        private Builder() {}

        /**
         * One run of the Change: the commits it pushed, instead of the whole Change.
         *
         * @param runId the value, null to leave it out
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = runId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public YggdrasilChangesRetrieveCompareOptions build() {
            return new YggdrasilChangesRetrieveCompareOptions(this);
        }
    }
}
