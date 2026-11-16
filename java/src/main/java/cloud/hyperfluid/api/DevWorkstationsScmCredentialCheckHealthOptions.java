// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code checkHealth}, immutable: build them with {@link #builder()}. */
public final class DevWorkstationsScmCredentialCheckHealthOptions {
    private final Boolean refresh;

    private DevWorkstationsScmCredentialCheckHealthOptions(Builder builder) {
        this.refresh = builder.refresh;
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
    public static DevWorkstationsScmCredentialCheckHealthOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.refresh = refresh;
        return builder;
    }

    /**
     * Bypass the 60 s cache and ask the forge and the pod again. At most once per 10 s per
     * workstation; inside that window the cached answer is returned.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> refresh() {
        return Optional.ofNullable(refresh);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DevWorkstationsScmCredentialCheckHealthOptions that =
                (DevWorkstationsScmCredentialCheckHealthOptions) o;
        return Objects.equals(refresh, that.refresh);
    }

    @Override
    public int hashCode() {
        return Objects.hash(refresh);
    }

    @Override
    public String toString() {
        return "DevWorkstationsScmCredentialCheckHealthOptions{" + "refresh=" + refresh + "}";
    }

    /** Builds {@link DevWorkstationsScmCredentialCheckHealthOptions}. */
    public static final class Builder {
        private Boolean refresh;

        private Builder() {}

        /**
         * Bypass the 60 s cache and ask the forge and the pod again. At most once per 10 s per
         * workstation; inside that window the cached answer is returned.
         *
         * @param refresh the value, null to leave it out
         * @return this builder
         */
        public Builder refresh(Boolean refresh) {
            this.refresh = refresh;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public DevWorkstationsScmCredentialCheckHealthOptions build() {
            return new DevWorkstationsScmCredentialCheckHealthOptions(this);
        }
    }
}
