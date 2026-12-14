// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code exportOpenspec}, immutable: build them with {@link #builder()}. */
public final class YggdrasilProductsExportOpenspecOptions {
    private final Integer version;

    private YggdrasilProductsExportOpenspecOptions(Builder builder) {
        this.version = builder.version;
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
    public static YggdrasilProductsExportOpenspecOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.version = version;
        return builder;
    }

    /**
     * A recorded version of <code>main</code>; the head by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> version() {
        return Optional.ofNullable(version);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggdrasilProductsExportOpenspecOptions that = (YggdrasilProductsExportOpenspecOptions) o;
        return Objects.equals(version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version);
    }

    @Override
    public String toString() {
        return "YggdrasilProductsExportOpenspecOptions{" + "version=" + version + "}";
    }

    /** Builds {@link YggdrasilProductsExportOpenspecOptions}. */
    public static final class Builder {
        private Integer version;

        private Builder() {}

        /**
         * A recorded version of <code>main</code>; the head by default.
         *
         * @param version the value, null to leave it out
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = version;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public YggdrasilProductsExportOpenspecOptions build() {
            return new YggdrasilProductsExportOpenspecOptions(this);
        }
    }
}
