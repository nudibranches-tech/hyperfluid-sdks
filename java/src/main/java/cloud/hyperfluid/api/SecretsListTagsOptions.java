// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.SecretOrigin;
import cloud.hyperfluid.models.SecretType;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listTags}, immutable: build them with {@link #builder()}. */
public final class SecretsListTagsOptions {
    private final String prefix;
    private final SecretType secretType;
    private final SecretOrigin origin;

    private SecretsListTagsOptions(Builder builder) {
        this.prefix = builder.prefix;
        this.secretType = builder.secretType;
        this.origin = builder.origin;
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
    public static SecretsListTagsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.prefix = prefix;
        builder.secretType = secretType;
        builder.origin = origin;
        return builder;
    }

    /**
     * Folder whose secrets' tags to read (e.g. <code>my-app/staging</code>, trailing <code>/</code>
     * optional): only the secrets directly in it, as <code>list_secrets</code> lists them. Ignored
     * for a caller without org-wide <code>secret:read</code>, whose listing is flat.
     *
     * @return the value, empty when unset
     */
    public Optional<String> prefix() {
        return Optional.ofNullable(prefix);
    }

    /**
     * The {@code secret_type} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<SecretType> secretType() {
        return Optional.ofNullable(secretType);
    }

    /**
     * <code>user</code>: the tags of the secrets people created; <code>platform</code>: of the
     * credentials provisioned for platform services. Omitted = both.
     *
     * @return the value, empty when unset
     */
    public Optional<SecretOrigin> origin() {
        return Optional.ofNullable(origin);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SecretsListTagsOptions that = (SecretsListTagsOptions) o;
        return Objects.equals(prefix, that.prefix)
                && Objects.equals(secretType, that.secretType)
                && Objects.equals(origin, that.origin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prefix, secretType, origin);
    }

    @Override
    public String toString() {
        return "SecretsListTagsOptions{"
                + "prefix="
                + prefix
                + ", secretType="
                + secretType
                + ", origin="
                + origin
                + "}";
    }

    /** Builds {@link SecretsListTagsOptions}. */
    public static final class Builder {
        private String prefix;
        private SecretType secretType;
        private SecretOrigin origin;

        private Builder() {}

        /**
         * Folder whose secrets' tags to read (e.g. <code>my-app/staging</code>, trailing <code>/
         * </code> optional): only the secrets directly in it, as <code>list_secrets</code> lists
         * them. Ignored for a caller without org-wide <code>secret:read</code>, whose listing is
         * flat.
         *
         * @param prefix the value, null to leave it out
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = prefix;
            return this;
        }

        /**
         * The {@code secret_type} parameter.
         *
         * @param secretType the value, null to leave it out
         * @return this builder
         */
        public Builder secretType(SecretType secretType) {
            this.secretType = secretType;
            return this;
        }

        /**
         * <code>user</code>: the tags of the secrets people created; <code>platform</code>: of the
         * credentials provisioned for platform services. Omitted = both.
         *
         * @param origin the value, null to leave it out
         * @return this builder
         */
        public Builder origin(SecretOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public SecretsListTagsOptions build() {
            return new SecretsListTagsOptions(this);
        }
    }
}
