// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listRestarts}, immutable: build them with {@link #builder()}. */
public final class WorkloadSecurityListRestartsOptions {
    private final String window;

    private WorkloadSecurityListRestartsOptions(Builder builder) {
        this.window = builder.window;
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
    public static WorkloadSecurityListRestartsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.window = window;
        return builder;
    }

    /**
     * The {@code window} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> window() {
        return Optional.ofNullable(window);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WorkloadSecurityListRestartsOptions that = (WorkloadSecurityListRestartsOptions) o;
        return Objects.equals(window, that.window);
    }

    @Override
    public int hashCode() {
        return Objects.hash(window);
    }

    @Override
    public String toString() {
        return "WorkloadSecurityListRestartsOptions{" + "window=" + window + "}";
    }

    /** Builds {@link WorkloadSecurityListRestartsOptions}. */
    public static final class Builder {
        private String window;

        private Builder() {}

        /**
         * The {@code window} parameter.
         *
         * @param window the value, null to leave it out
         * @return this builder
         */
        public Builder window(String window) {
            this.window = window;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public WorkloadSecurityListRestartsOptions build() {
            return new WorkloadSecurityListRestartsOptions(this);
        }
    }
}
