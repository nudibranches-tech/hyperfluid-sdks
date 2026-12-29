// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.SecretOrigin;
import cloud.hyperfluid.models.SecretType;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code count}, immutable: build them with {@link #builder()}. */
public final class SecretsCountOptions {
    private final String name;
    private final String tag;
    private final String prefix;
    private final SecretType secretType;
    private final SecretOrigin origin;
    private final List<String> tags;

    private SecretsCountOptions(Builder builder) {
        this.name = builder.name;
        this.tag = builder.tag;
        this.prefix = builder.prefix;
        this.secretType = builder.secretType;
        this.origin = builder.origin;
        this.tags = builder.tags;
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
    public static SecretsCountOptions none() {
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
        builder.tags = tags;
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
     * One tag to keep, the single-valued form of <code>tags</code>: a secret counts when it carries
     * this tag or any of <code>tags</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> tag() {
        return Optional.ofNullable(tag);
    }

    /**
     * Folder to count (e.g. <code>my-app/staging</code>, trailing <code>/</code> optional): only
     * the secrets directly in it, not those of its sub-folders.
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
     * <code>user</code> counts the secrets people created; <code>platform</code> the credentials
     * provisioned for platform services. Omitted = both. Same filters, same semantics as <code>
     * list_secrets</code>'s <code>total</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<SecretOrigin> origin() {
        return Optional.ofNullable(origin);
    }

    /**
     * Keep only the rows carrying at least one of these tags. Repeat the parameter for several (
     * <code>?tags=a&amp;tags=b</code>). Absent, or only empty values: no tag filter.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SecretsCountOptions that = (SecretsCountOptions) o;
        return Objects.equals(name, that.name)
                && Objects.equals(tag, that.tag)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(secretType, that.secretType)
                && Objects.equals(origin, that.origin)
                && Objects.equals(tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, tag, prefix, secretType, origin, tags);
    }

    @Override
    public String toString() {
        return "SecretsCountOptions{"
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
                + ", tags="
                + tags
                + "}";
    }

    /** Builds {@link SecretsCountOptions}. */
    public static final class Builder {
        private String name;
        private String tag;
        private String prefix;
        private SecretType secretType;
        private SecretOrigin origin;
        private List<String> tags;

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
         * One tag to keep, the single-valued form of <code>tags</code>: a secret counts when it
         * carries this tag or any of <code>tags</code>.
         *
         * @param tag the value, null to leave it out
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        /**
         * Folder to count (e.g. <code>my-app/staging</code>, trailing <code>/</code> optional):
         * only the secrets directly in it, not those of its sub-folders.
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
         * <code>user</code> counts the secrets people created; <code>platform</code> the
         * credentials provisioned for platform services. Omitted = both. Same filters, same
         * semantics as <code>list_secrets</code>'s <code>total</code>.
         *
         * @param origin the value, null to leave it out
         * @return this builder
         */
        public Builder origin(SecretOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * Keep only the rows carrying at least one of these tags. Repeat the parameter for several
         * (<code>?tags=a&amp;tags=b</code>). Absent, or only empty values: no tag filter.
         *
         * @param tags the value, null to leave it out
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public SecretsCountOptions build() {
            return new SecretsCountOptions(this);
        }
    }
}
