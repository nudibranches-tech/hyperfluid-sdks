// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.PlacementProduct;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class PlacementGroupsListOptions {
    private final UUID harbor;
    private final PlacementProduct product;

    private PlacementGroupsListOptions(Builder builder) {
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
    public static PlacementGroupsListOptions none() {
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
     * Harbor id: its harbor-level defaults apply. Absent: the organization's (a grant is never
     * narrowed per harbor).
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> harbor() {
        return Optional.ofNullable(harbor);
    }

    /**
     * Report this product's default and whether it takes a tenant choice.
     *
     * @return the value, empty when unset
     */
    public Optional<PlacementProduct> product() {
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
        PlacementGroupsListOptions that = (PlacementGroupsListOptions) o;
        return Objects.equals(harbor, that.harbor) && Objects.equals(product, that.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(harbor, product);
    }

    @Override
    public String toString() {
        return "PlacementGroupsListOptions{" + "harbor=" + harbor + ", product=" + product + "}";
    }

    /** Builds {@link PlacementGroupsListOptions}. */
    public static final class Builder {
        private UUID harbor;
        private PlacementProduct product;

        private Builder() {}

        /**
         * Harbor id: its harbor-level defaults apply. Absent: the organization's (a grant is never
         * narrowed per harbor).
         *
         * @param harbor the value, null to leave it out
         * @return this builder
         */
        public Builder harbor(UUID harbor) {
            this.harbor = harbor;
            return this;
        }

        /**
         * Report this product's default and whether it takes a tenant choice.
         *
         * @param product the value, null to leave it out
         * @return this builder
         */
        public Builder product(PlacementProduct product) {
            this.product = product;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PlacementGroupsListOptions build() {
            return new PlacementGroupsListOptions(this);
        }
    }
}
