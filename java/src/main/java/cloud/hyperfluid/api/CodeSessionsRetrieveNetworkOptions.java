// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveNetwork}, immutable: build them with {@link #builder()}.
 */
public final class CodeSessionsRetrieveNetworkOptions {
    private final Long sinceSecs;

    private CodeSessionsRetrieveNetworkOptions(Builder builder) {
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
    public static CodeSessionsRetrieveNetworkOptions none() {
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
     * Lookback of <code>blocked</code>, in seconds. Default 900, at most 3600.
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
        CodeSessionsRetrieveNetworkOptions that = (CodeSessionsRetrieveNetworkOptions) o;
        return Objects.equals(sinceSecs, that.sinceSecs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sinceSecs);
    }

    @Override
    public String toString() {
        return "CodeSessionsRetrieveNetworkOptions{" + "sinceSecs=" + sinceSecs + "}";
    }

    /** Builds {@link CodeSessionsRetrieveNetworkOptions}. */
    public static final class Builder {
        private Long sinceSecs;

        private Builder() {}

        /**
         * Lookback of <code>blocked</code>, in seconds. Default 900, at most 3600.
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
        public CodeSessionsRetrieveNetworkOptions build() {
            return new CodeSessionsRetrieveNetworkOptions(this);
        }
    }
}
