// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieveRender}, immutable: build them with {@link #builder()}. */
public final class YggdrasilBuildsRetrieveRenderOptions {
    private final String v;

    private YggdrasilBuildsRetrieveRenderOptions(Builder builder) {
        this.v = builder.v;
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
    public static YggdrasilBuildsRetrieveRenderOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.v = v;
        return builder;
    }

    /**
     * The render's DOM hash: a new capture of the same Build is a new URL, so each is cached for
     * good. Not read.
     *
     * @return the value, empty when unset
     */
    public Optional<String> v() {
        return Optional.ofNullable(v);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggdrasilBuildsRetrieveRenderOptions that = (YggdrasilBuildsRetrieveRenderOptions) o;
        return Objects.equals(v, that.v);
    }

    @Override
    public int hashCode() {
        return Objects.hash(v);
    }

    @Override
    public String toString() {
        return "YggdrasilBuildsRetrieveRenderOptions{" + "v=" + v + "}";
    }

    /** Builds {@link YggdrasilBuildsRetrieveRenderOptions}. */
    public static final class Builder {
        private String v;

        private Builder() {}

        /**
         * The render's DOM hash: a new capture of the same Build is a new URL, so each is cached
         * for good. Not read.
         *
         * @param v the value, null to leave it out
         * @return this builder
         */
        public Builder v(String v) {
            this.v = v;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public YggdrasilBuildsRetrieveRenderOptions build() {
            return new YggdrasilBuildsRetrieveRenderOptions(this);
        }
    }
}
