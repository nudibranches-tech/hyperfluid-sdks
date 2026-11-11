// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.SecretOrigin;
import cloud.hyperfluid.models.SecretType;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class SecretsListOptions {
    private final String name;
    private final String tag;
    private final String prefix;
    private final SecretType secretType;
    private final SecretOrigin origin;
    private final Long limit;
    private final Long offset;

    private SecretsListOptions(Builder builder) {
        this.name = builder.name;
        this.tag = builder.tag;
        this.prefix = builder.prefix;
        this.secretType = builder.secretType;
        this.origin = builder.origin;
        this.limit = builder.limit;
        this.offset = builder.offset;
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
    public static SecretsListOptions none() {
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
        builder.tag = tag;
        builder.prefix = prefix;
        builder.secretType = secretType;
        builder.origin = origin;
        builder.limit = limit;
        builder.offset = offset;
        return builder;
    }

    /**
     * The {@code name} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    /**
     * The {@code tag} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> tag() {
        return Optional.ofNullable(tag);
    }

    /**
     * Folder to list (e.g. <code>my-app/staging</code>, trailing <code>/</code> optional): only the
     * secrets directly in it; its sub-folders come back as <code>common_prefixes</code>.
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
     * <code>user</code> keeps the secrets people created; <code>platform</code> keeps the
     * credentials the operator provisions for platform services (DBaaS, Ceph, KV cache, mail).
     * Omitted = both.
     *
     * @return the value, empty when unset
     */
    public Optional<SecretOrigin> origin() {
        return Optional.ofNullable(origin);
    }

    /**
     * The {@code limit} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * The {@code offset} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> offset() {
        return Optional.ofNullable(offset);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SecretsListOptions that = (SecretsListOptions) o;
        return Objects.equals(name, that.name)
                && Objects.equals(tag, that.tag)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(secretType, that.secretType)
                && Objects.equals(origin, that.origin)
                && Objects.equals(limit, that.limit)
                && Objects.equals(offset, that.offset);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, tag, prefix, secretType, origin, limit, offset);
    }

    @Override
    public String toString() {
        return "SecretsListOptions{"
                + "name="
                + name
                + ", tag="
                + tag
                + ", prefix="
                + prefix
                + ", secretType="
                + secretType
                + ", origin="
                + origin
                + ", limit="
                + limit
                + ", offset="
                + offset
                + "}";
    }

    /** Builds {@link SecretsListOptions}. */
    public static final class Builder {
        private String name;
        private String tag;
        private String prefix;
        private SecretType secretType;
        private SecretOrigin origin;
        private Long limit;
        private Long offset;

        private Builder() {}

        /**
         * The {@code name} parameter.
         *
         * @param name the value, null to leave it out
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code tag} parameter.
         *
         * @param tag the value, null to leave it out
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        /**
         * Folder to list (e.g. <code>my-app/staging</code>, trailing <code>/</code> optional): only
         * the secrets directly in it; its sub-folders come back as <code>common_prefixes</code>.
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
         * <code>user</code> keeps the secrets people created; <code>platform</code> keeps the
         * credentials the operator provisions for platform services (DBaaS, Ceph, KV cache, mail).
         * Omitted = both.
         *
         * @param origin the value, null to leave it out
         * @return this builder
         */
        public Builder origin(SecretOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The {@code limit} parameter.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The {@code offset} parameter.
         *
         * @param offset the value, null to leave it out
         * @return this builder
         */
        public Builder offset(Long offset) {
            this.offset = offset;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public SecretsListOptions build() {
            return new SecretsListOptions(this);
        }
    }
}
