// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveCompare}, immutable: build them with {@link #builder()}.
 */
public final class YggdrasilProductsCodeRetrieveCompareOptions {
    private final String base;

    private YggdrasilProductsCodeRetrieveCompareOptions(Builder builder) {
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
    public static YggdrasilProductsCodeRetrieveCompareOptions none() {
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
     * The commit to compare from; absent, the first parent of <code>head</code>: the commit <code>
     * head</code> alone.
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
        YggdrasilProductsCodeRetrieveCompareOptions that =
                (YggdrasilProductsCodeRetrieveCompareOptions) o;
        return Objects.equals(base, that.base);
    }

    @Override
    public int hashCode() {
        return Objects.hash(base);
    }

    @Override
    public String toString() {
        return "YggdrasilProductsCodeRetrieveCompareOptions{" + "base=" + base + "}";
    }

    /** Builds {@link YggdrasilProductsCodeRetrieveCompareOptions}. */
    public static final class Builder {
        private String base;

        private Builder() {}

        /**
         * The commit to compare from; absent, the first parent of <code>head</code>: the commit
         * <code>head</code> alone.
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
        public YggdrasilProductsCodeRetrieveCompareOptions build() {
            return new YggdrasilProductsCodeRetrieveCompareOptions(this);
        }
    }
}
