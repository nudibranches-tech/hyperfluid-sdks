// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.VolumeProduct;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class VolumeBackendsListOptions {
    private final UUID harbor;
    private final VolumeProduct product;

    private VolumeBackendsListOptions(Builder builder) {
        this.harbor = builder.harbor;
        this.product = builder.product;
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
    public static VolumeBackendsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.harbor = harbor;
        builder.product = product;
        return builder;
    }

    /**
     * Harbor id. Absent: every backend granted to the organization, each with the harbors its grant
     * restricts it to.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> harbor() {
        return Optional.ofNullable(harbor);
    }

    /**
     * Keep only the backends whose declared modes serve this product, and report its default.
     * Absent: no mode filter and no default.
     *
     * @return the value, empty when unset
     */
    public Optional<VolumeProduct> product() {
        return Optional.ofNullable(product);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        VolumeBackendsListOptions that = (VolumeBackendsListOptions) o;
        return Objects.equals(harbor, that.harbor) && Objects.equals(product, that.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(harbor, product);
    }

    @Override
    public String toString() {
        return "VolumeBackendsListOptions{" + "harbor=" + harbor + ", product=" + product + "}";
    }

    /** Builds {@link VolumeBackendsListOptions}. */
    public static final class Builder {
        private UUID harbor;
        private VolumeProduct product;

        private Builder() {}

        /**
         * Harbor id. Absent: every backend granted to the organization, each with the harbors its
         * grant restricts it to.
         *
         * @param harbor the value, null to leave it out
         * @return this builder
         */
        public Builder harbor(UUID harbor) {
            this.harbor = harbor;
            return this;
        }

        /**
         * Keep only the backends whose declared modes serve this product, and report its default.
         * Absent: no mode filter and no default.
         *
         * @param product the value, null to leave it out
         * @return this builder
         */
        public Builder product(VolumeProduct product) {
            this.product = product;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public VolumeBackendsListOptions build() {
            return new VolumeBackendsListOptions(this);
        }
    }
}
