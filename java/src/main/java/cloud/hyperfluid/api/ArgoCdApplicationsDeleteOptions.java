// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code delete}, immutable: build them with {@link #builder()}. */
public final class ArgoCdApplicationsDeleteOptions {
    private final Boolean cascade;

    private ArgoCdApplicationsDeleteOptions(Builder builder) {
        this.cascade = builder.cascade;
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
    public static ArgoCdApplicationsDeleteOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.cascade = cascade;
        return builder;
    }

    /**
     * Delete what the application deployed too. Without it, the resources stay and only the Argo CD
     * application goes.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> cascade() {
        return Optional.ofNullable(cascade);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ArgoCdApplicationsDeleteOptions that = (ArgoCdApplicationsDeleteOptions) o;
        return Objects.equals(cascade, that.cascade);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cascade);
    }

    @Override
    public String toString() {
        return "ArgoCdApplicationsDeleteOptions{" + "cascade=" + cascade + "}";
    }

    /** Builds {@link ArgoCdApplicationsDeleteOptions}. */
    public static final class Builder {
        private Boolean cascade;

        private Builder() {}

        /**
         * Delete what the application deployed too. Without it, the resources stay and only the
         * Argo CD application goes.
         *
         * @param cascade the value, null to leave it out
         * @return this builder
         */
        public Builder cascade(Boolean cascade) {
            this.cascade = cascade;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ArgoCdApplicationsDeleteOptions build() {
            return new ArgoCdApplicationsDeleteOptions(this);
        }
    }
}
