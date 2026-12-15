// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieveFile}, immutable: build them with {@link #builder()}. */
public final class YggdrasilProductsCodeRetrieveFileOptions {
    private final String ref;

    private YggdrasilProductsCodeRetrieveFileOptions(Builder builder) {
        this.ref = builder.ref;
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
    public static YggdrasilProductsCodeRetrieveFileOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.ref = ref;
        return builder;
    }

    /**
     * A branch or a commit; the product's <code>main</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<String> ref() {
        return Optional.ofNullable(ref);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggdrasilProductsCodeRetrieveFileOptions that =
                (YggdrasilProductsCodeRetrieveFileOptions) o;
        return Objects.equals(ref, that.ref);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ref);
    }

    @Override
    public String toString() {
        return "YggdrasilProductsCodeRetrieveFileOptions{" + "ref=" + ref + "}";
    }

    /** Builds {@link YggdrasilProductsCodeRetrieveFileOptions}. */
    public static final class Builder {
        private String ref;

        private Builder() {}

        /**
         * A branch or a commit; the product's <code>main</code> by default.
         *
         * @param ref the value, null to leave it out
         * @return this builder
         */
        public Builder ref(String ref) {
            this.ref = ref;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public YggdrasilProductsCodeRetrieveFileOptions build() {
            return new YggdrasilProductsCodeRetrieveFileOptions(this);
        }
    }
}
