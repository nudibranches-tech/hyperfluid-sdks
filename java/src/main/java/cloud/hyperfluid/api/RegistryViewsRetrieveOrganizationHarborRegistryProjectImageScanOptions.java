// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveOrganizationHarborRegistryProjectImageScan}, immutable:
 * build them with {@link #builder()}.
 */
public final class RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions {
    private final String reference;

    private RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions(
            Builder builder) {
        this.reference = builder.reference;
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
    public static RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.reference = reference;
        return builder;
    }

    /**
     * Tag or digest to scan. A <code>sha256:…</code> value is used directly; anything else is
     * treated as a tag and resolved to its manifest digest. Defaults to <code>latest</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reference() {
        return Optional.ofNullable(reference);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions that =
                (RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions) o;
        return Objects.equals(reference, that.reference);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reference);
    }

    @Override
    public String toString() {
        return "RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions{"
                + "reference="
                + reference
                + "}";
    }

    /** Builds {@link RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions}. */
    public static final class Builder {
        private String reference;

        private Builder() {}

        /**
         * Tag or digest to scan. A <code>sha256:…</code> value is used directly; anything else is
         * treated as a tag and resolved to its manifest digest. Defaults to <code>latest</code>.
         *
         * @param reference the value, null to leave it out
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = reference;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions build() {
            return new RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions(this);
        }
    }
}
