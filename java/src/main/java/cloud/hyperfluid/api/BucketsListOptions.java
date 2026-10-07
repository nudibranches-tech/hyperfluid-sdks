// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class BucketsListOptions {
    private final String name;

    private BucketsListOptions(Builder builder) {
        this.name = builder.name;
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
    public static BucketsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.name = name;
        return builder;
    }

    /**
     * Filter by exact bucket name (unique within a harbor).
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BucketsListOptions that = (BucketsListOptions) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "BucketsListOptions{" + "name=" + name + "}";
    }

    /** Builds {@link BucketsListOptions}. */
    public static final class Builder {
        private String name;

        private Builder() {}

        /**
         * Filter by exact bucket name (unique within a harbor).
         *
         * @param name the value, null to leave it out
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public BucketsListOptions build() {
            return new BucketsListOptions(this);
        }
    }
}
