// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveOrganizationDocsManifest}, immutable: build them with
 * {@link #builder()}.
 */
public final class AtlasRetrieveOrganizationDocsManifestOptions {
    private final String locale;

    private AtlasRetrieveOrganizationDocsManifestOptions(Builder builder) {
        this.locale = builder.locale;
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
    public static AtlasRetrieveOrganizationDocsManifestOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.locale = locale;
        return builder;
    }

    /**
     * The {@code locale} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> locale() {
        return Optional.ofNullable(locale);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AtlasRetrieveOrganizationDocsManifestOptions that =
                (AtlasRetrieveOrganizationDocsManifestOptions) o;
        return Objects.equals(locale, that.locale);
    }

    @Override
    public int hashCode() {
        return Objects.hash(locale);
    }

    @Override
    public String toString() {
        return "AtlasRetrieveOrganizationDocsManifestOptions{" + "locale=" + locale + "}";
    }

    /** Builds {@link AtlasRetrieveOrganizationDocsManifestOptions}. */
    public static final class Builder {
        private String locale;

        private Builder() {}

        /**
         * The {@code locale} parameter.
         *
         * @param locale the value, null to leave it out
         * @return this builder
         */
        public Builder locale(String locale) {
            this.locale = locale;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AtlasRetrieveOrganizationDocsManifestOptions build() {
            return new AtlasRetrieveOrganizationDocsManifestOptions(this);
        }
    }
}
