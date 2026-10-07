// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code downloadArchiveOperation}, immutable: build them with {@link
 * #builder()}.
 */
public final class BucketsDownloadArchiveOperationOptions {
    private final Long expiresIn;

    private BucketsDownloadArchiveOperationOptions(Builder builder) {
        this.expiresIn = builder.expiresIn;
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
    public static BucketsDownloadArchiveOperationOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.expiresIn = expiresIn;
        return builder;
    }

    /**
     * URL expiration in seconds (default 3600, max 86400).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> expiresIn() {
        return Optional.ofNullable(expiresIn);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BucketsDownloadArchiveOperationOptions that = (BucketsDownloadArchiveOperationOptions) o;
        return Objects.equals(expiresIn, that.expiresIn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(expiresIn);
    }

    @Override
    public String toString() {
        return "BucketsDownloadArchiveOperationOptions{" + "expiresIn=" + expiresIn + "}";
    }

    /** Builds {@link BucketsDownloadArchiveOperationOptions}. */
    public static final class Builder {
        private Long expiresIn;

        private Builder() {}

        /**
         * URL expiration in seconds (default 3600, max 86400).
         *
         * @param expiresIn the value, null to leave it out
         * @return this builder
         */
        public Builder expiresIn(Long expiresIn) {
            this.expiresIn = expiresIn;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public BucketsDownloadArchiveOperationOptions build() {
            return new BucketsDownloadArchiveOperationOptions(this);
        }
    }
}
