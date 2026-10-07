// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code create}, immutable: build them with {@link #builder()}. */
public final class S3SessionsCreateOptions {
    private final String zoneId;

    private S3SessionsCreateOptions(Builder builder) {
        this.zoneId = builder.zoneId;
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
    public static S3SessionsCreateOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.zoneId = zoneId;
        return builder;
    }

    /**
     * The {@code zone_id} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> zoneId() {
        return Optional.ofNullable(zoneId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        S3SessionsCreateOptions that = (S3SessionsCreateOptions) o;
        return Objects.equals(zoneId, that.zoneId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(zoneId);
    }

    @Override
    public String toString() {
        return "S3SessionsCreateOptions{" + "zoneId=" + zoneId + "}";
    }

    /** Builds {@link S3SessionsCreateOptions}. */
    public static final class Builder {
        private String zoneId;

        private Builder() {}

        /**
         * The {@code zone_id} parameter.
         *
         * @param zoneId the value, null to leave it out
         * @return this builder
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public S3SessionsCreateOptions build() {
            return new S3SessionsCreateOptions(this);
        }
    }
}
