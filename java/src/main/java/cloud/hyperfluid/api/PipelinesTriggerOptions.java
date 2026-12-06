// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.TriggerAt;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code trigger}, immutable: build them with {@link #builder()}. */
public final class PipelinesTriggerOptions {
    private final TriggerAt at;

    private PipelinesTriggerOptions(Builder builder) {
        this.at = builder.at;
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
    public static PipelinesTriggerOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.at = at;
        return builder;
    }

    /**
     * <code>now</code> (the default) starts the run at once; <code>offpeak</code> starts it at the
     * beginning of the next off-peak window, or at once when a window is open or the platform has
     * no off-peak calendar in force.
     *
     * @return the value, empty when unset
     */
    public Optional<TriggerAt> at() {
        return Optional.ofNullable(at);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PipelinesTriggerOptions that = (PipelinesTriggerOptions) o;
        return Objects.equals(at, that.at);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at);
    }

    @Override
    public String toString() {
        return "PipelinesTriggerOptions{" + "at=" + at + "}";
    }

    /** Builds {@link PipelinesTriggerOptions}. */
    public static final class Builder {
        private TriggerAt at;

        private Builder() {}

        /**
         * <code>now</code> (the default) starts the run at once; <code>offpeak</code> starts it at
         * the beginning of the next off-peak window, or at once when a window is open or the
         * platform has no off-peak calendar in force.
         *
         * @param at the value, null to leave it out
         * @return this builder
         */
        public Builder at(TriggerAt at) {
            this.at = at;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PipelinesTriggerOptions build() {
            return new PipelinesTriggerOptions(this);
        }
    }
}
