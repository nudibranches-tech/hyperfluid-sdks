// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class BucketsObjectsVersionsListOptions {
    private final String prefix;
    private final String delimiter;
    private final String keyMarker;
    private final String versionIdMarker;

    private BucketsObjectsVersionsListOptions(Builder builder) {
        this.prefix = builder.prefix;
        this.delimiter = builder.delimiter;
        this.keyMarker = builder.keyMarker;
        this.versionIdMarker = builder.versionIdMarker;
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
    public static BucketsObjectsVersionsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.prefix = prefix;
        builder.delimiter = delimiter;
        builder.keyMarker = keyMarker;
        builder.versionIdMarker = versionIdMarker;
        return builder;
    }

    /**
     * The {@code prefix} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> prefix() {
        return Optional.ofNullable(prefix);
    }

    /**
     * The {@code delimiter} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> delimiter() {
        return Optional.ofNullable(delimiter);
    }

    /**
     * The {@code key_marker} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> keyMarker() {
        return Optional.ofNullable(keyMarker);
    }

    /**
     * The {@code version_id_marker} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> versionIdMarker() {
        return Optional.ofNullable(versionIdMarker);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BucketsObjectsVersionsListOptions that = (BucketsObjectsVersionsListOptions) o;
        return Objects.equals(prefix, that.prefix)
                && Objects.equals(delimiter, that.delimiter)
                && Objects.equals(keyMarker, that.keyMarker)
                && Objects.equals(versionIdMarker, that.versionIdMarker);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prefix, delimiter, keyMarker, versionIdMarker);
    }

    @Override
    public String toString() {
        return "BucketsObjectsVersionsListOptions{"
                + "prefix="
                + prefix
                + ", delimiter="
                + delimiter
                + ", keyMarker="
                + keyMarker
                + ", versionIdMarker="
                + versionIdMarker
                + "}";
    }

    /** Builds {@link BucketsObjectsVersionsListOptions}. */
    public static final class Builder {
        private String prefix;
        private String delimiter;
        private String keyMarker;
        private String versionIdMarker;

        private Builder() {}

        /**
         * The {@code prefix} parameter.
         *
         * @param prefix the value, null to leave it out
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = prefix;
            return this;
        }

        /**
         * The {@code delimiter} parameter.
         *
         * @param delimiter the value, null to leave it out
         * @return this builder
         */
        public Builder delimiter(String delimiter) {
            this.delimiter = delimiter;
            return this;
        }

        /**
         * The {@code key_marker} parameter.
         *
         * @param keyMarker the value, null to leave it out
         * @return this builder
         */
        public Builder keyMarker(String keyMarker) {
            this.keyMarker = keyMarker;
            return this;
        }

        /**
         * The {@code version_id_marker} parameter.
         *
         * @param versionIdMarker the value, null to leave it out
         * @return this builder
         */
        public Builder versionIdMarker(String versionIdMarker) {
            this.versionIdMarker = versionIdMarker;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public BucketsObjectsVersionsListOptions build() {
            return new BucketsObjectsVersionsListOptions(this);
        }
    }
}
