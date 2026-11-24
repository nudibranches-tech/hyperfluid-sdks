// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code download}, immutable: build them with {@link #builder()}. */
public final class BucketsObjectsDownloadOptions {
    private final String versionId;

    private BucketsObjectsDownloadOptions(Builder builder) {
        this.versionId = builder.versionId;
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
    public static BucketsObjectsDownloadOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.versionId = versionId;
        return builder;
    }

    /**
     * One version of the object rather than the current one.
     *
     * @return the value, empty when unset
     */
    public Optional<String> versionId() {
        return Optional.ofNullable(versionId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BucketsObjectsDownloadOptions that = (BucketsObjectsDownloadOptions) o;
        return Objects.equals(versionId, that.versionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(versionId);
    }

    @Override
    public String toString() {
        return "BucketsObjectsDownloadOptions{" + "versionId=" + versionId + "}";
    }

    /** Builds {@link BucketsObjectsDownloadOptions}. */
    public static final class Builder {
        private String versionId;

        private Builder() {}

        /**
         * One version of the object rather than the current one.
         *
         * @param versionId the value, null to leave it out
         * @return this builder
         */
        public Builder versionId(String versionId) {
            this.versionId = versionId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public BucketsObjectsDownloadOptions build() {
            return new BucketsObjectsDownloadOptions(this);
        }
    }
}
