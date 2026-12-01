// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveTraffic}, immutable: build them with {@link #builder()}.
 */
public final class NetworkMapEdgesRetrieveTrafficOptions {
    private final Long sinceSecs;

    private NetworkMapEdgesRetrieveTrafficOptions(Builder builder) {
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
    public static NetworkMapEdgesRetrieveTrafficOptions none() {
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
     * The window, in seconds: 3600, 86400 (the default), 604800 or 2592000 (30 days, the metrics
     * retention). Anything else is a 400.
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
        NetworkMapEdgesRetrieveTrafficOptions that = (NetworkMapEdgesRetrieveTrafficOptions) o;
        return Objects.equals(sinceSecs, that.sinceSecs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sinceSecs);
    }

    @Override
    public String toString() {
        return "NetworkMapEdgesRetrieveTrafficOptions{" + "sinceSecs=" + sinceSecs + "}";
    }

    /** Builds {@link NetworkMapEdgesRetrieveTrafficOptions}. */
    public static final class Builder {
        private Long sinceSecs;

        private Builder() {}

        /**
         * The window, in seconds: 3600, 86400 (the default), 604800 or 2592000 (30 days, the
         * metrics retention). Anything else is a 400.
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
        public NetworkMapEdgesRetrieveTrafficOptions build() {
            return new NetworkMapEdgesRetrieveTrafficOptions(this);
        }
    }
}
