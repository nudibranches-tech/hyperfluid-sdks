// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listObjects}, immutable: build them with {@link #builder()}. */
public final class BucketsListObjectsOptions {
    private final String prefix;
    private final String delimiter;
    private final String continuationToken;

    private BucketsListObjectsOptions(Builder builder) {
        this.prefix = builder.prefix;
        this.delimiter = builder.delimiter;
        this.continuationToken = builder.continuationToken;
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
    public static BucketsListObjectsOptions none() {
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
        builder.continuationToken = continuationToken;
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
     * The {@code continuation_token} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> continuationToken() {
        return Optional.ofNullable(continuationToken);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BucketsListObjectsOptions that = (BucketsListObjectsOptions) o;
        return Objects.equals(prefix, that.prefix)
                && Objects.equals(delimiter, that.delimiter)
                && Objects.equals(continuationToken, that.continuationToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prefix, delimiter, continuationToken);
    }

    @Override
    public String toString() {
        return "BucketsListObjectsOptions{"
                + "prefix="
                + prefix
                + ", delimiter="
                + delimiter
                + ", continuationToken="
                + continuationToken
                + "}";
    }

    /** Builds {@link BucketsListObjectsOptions}. */
    public static final class Builder {
        private String prefix;
        private String delimiter;
        private String continuationToken;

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
         * The {@code continuation_token} parameter.
         *
         * @param continuationToken the value, null to leave it out
         * @return this builder
         */
        public Builder continuationToken(String continuationToken) {
            this.continuationToken = continuationToken;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public BucketsListObjectsOptions build() {
            return new BucketsListObjectsOptions(this);
        }
    }
}
