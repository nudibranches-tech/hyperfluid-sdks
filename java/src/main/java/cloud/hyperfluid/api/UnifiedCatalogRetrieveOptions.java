// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code retrieve}, immutable: build them with {@link #builder()}. */
public final class UnifiedCatalogRetrieveOptions {
    private final UUID harborId;

    private UnifiedCatalogRetrieveOptions(Builder builder) {
        this.harborId = builder.harborId;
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
    public static UnifiedCatalogRetrieveOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.harborId = harborId;
        return builder;
    }

    /**
     * Optional harbor ID to filter data docks by environment
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> harborId() {
        return Optional.ofNullable(harborId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UnifiedCatalogRetrieveOptions that = (UnifiedCatalogRetrieveOptions) o;
        return Objects.equals(harborId, that.harborId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(harborId);
    }

    @Override
    public String toString() {
        return "UnifiedCatalogRetrieveOptions{" + "harborId=" + harborId + "}";
    }

    /** Builds {@link UnifiedCatalogRetrieveOptions}. */
    public static final class Builder {
        private UUID harborId;

        private Builder() {}

        /**
         * Optional harbor ID to filter data docks by environment
         *
         * @param harborId the value, null to leave it out
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public UnifiedCatalogRetrieveOptions build() {
            return new UnifiedCatalogRetrieveOptions(this);
        }
    }
}
