// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listDropped}, immutable: build them with {@link #builder()}. */
public final class EgressListDroppedOptions {
    private final Long sinceSecs;

    private EgressListDroppedOptions(Builder builder) {
        this.sinceSecs = builder.sinceSecs;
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
    public static EgressListDroppedOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.sinceSecs = sinceSecs;
        return builder;
    }

    /**
     * Default 86400 (one day), at most 30 days.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> sinceSecs() {
        return Optional.ofNullable(sinceSecs);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EgressListDroppedOptions that = (EgressListDroppedOptions) o;
        return Objects.equals(sinceSecs, that.sinceSecs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sinceSecs);
    }

    @Override
    public String toString() {
        return "EgressListDroppedOptions{" + "sinceSecs=" + sinceSecs + "}";
    }

    /** Builds {@link EgressListDroppedOptions}. */
    public static final class Builder {
        private Long sinceSecs;

        private Builder() {}

        /**
         * Default 86400 (one day), at most 30 days.
         *
         * @param sinceSecs the value, null to leave it out
         * @return this builder
         */
        public Builder sinceSecs(Long sinceSecs) {
            this.sinceSecs = sinceSecs;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public EgressListDroppedOptions build() {
            return new EgressListDroppedOptions(this);
        }
    }
}
