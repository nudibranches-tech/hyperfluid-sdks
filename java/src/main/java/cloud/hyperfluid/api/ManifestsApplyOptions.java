// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code apply}, immutable: build them with {@link #builder()}. */
public final class ManifestsApplyOptions {
    private final Boolean dryRun;

    private ManifestsApplyOptions(Builder builder) {
        this.dryRun = builder.dryRun;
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
    public static ManifestsApplyOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.dryRun = dryRun;
        return builder;
    }

    /**
     * Plan and validate, create nothing.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> dryRun() {
        return Optional.ofNullable(dryRun);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ManifestsApplyOptions that = (ManifestsApplyOptions) o;
        return Objects.equals(dryRun, that.dryRun);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dryRun);
    }

    @Override
    public String toString() {
        return "ManifestsApplyOptions{" + "dryRun=" + dryRun + "}";
    }

    /** Builds {@link ManifestsApplyOptions}. */
    public static final class Builder {
        private Boolean dryRun;

        private Builder() {}

        /**
         * Plan and validate, create nothing.
         *
         * @param dryRun the value, null to leave it out
         * @return this builder
         */
        public Builder dryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ManifestsApplyOptions build() {
            return new ManifestsApplyOptions(this);
        }
    }
}
