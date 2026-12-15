// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieveDiff}, immutable: build them with {@link #builder()}. */
public final class YggdrasilProductsCodeRetrieveDiffOptions {
    private final String base;

    private YggdrasilProductsCodeRetrieveDiffOptions(Builder builder) {
        this.base = builder.base;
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
    public static YggdrasilProductsCodeRetrieveDiffOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.base = base;
        return builder;
    }

    /**
     * The commit the file is compared from; absent, the file is new at <code>head</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> base() {
        return Optional.ofNullable(base);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggdrasilProductsCodeRetrieveDiffOptions that =
                (YggdrasilProductsCodeRetrieveDiffOptions) o;
        return Objects.equals(base, that.base);
    }

    @Override
    public int hashCode() {
        return Objects.hash(base);
    }

    @Override
    public String toString() {
        return "YggdrasilProductsCodeRetrieveDiffOptions{" + "base=" + base + "}";
    }

    /** Builds {@link YggdrasilProductsCodeRetrieveDiffOptions}. */
    public static final class Builder {
        private String base;

        private Builder() {}

        /**
         * The commit the file is compared from; absent, the file is new at <code>head</code>.
         *
         * @param base the value, null to leave it out
         * @return this builder
         */
        public Builder base(String base) {
            this.base = base;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public YggdrasilProductsCodeRetrieveDiffOptions build() {
            return new YggdrasilProductsCodeRetrieveDiffOptions(this);
        }
    }
}
