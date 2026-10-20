// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code count}, immutable: build them with {@link #builder()}. */
public final class SecretsCountOptions {
    private final String name;
    private final String tag;
    private final String prefix;

    private SecretsCountOptions(Builder builder) {
        this.name = builder.name;
        this.tag = builder.tag;
        this.prefix = builder.prefix;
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
     * Folder to count (e.g. <code>my-app/staging</code>, trailing <code>/</code> optional): only
     * the secrets directly in it, not those of its sub-folders.
     *
     * @return the value, empty when unset
     */
    public Optional<String> prefix() {
        return Optional.ofNullable(prefix);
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
                && Objects.equals(prefix, that.prefix);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, tag, prefix);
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
                + "}";
    }

    /** Builds {@link SecretsCountOptions}. */
    public static final class Builder {
        private String name;
        private String tag;
        private String prefix;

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
         * The parameters.
         *
         * @return immutable parameters
         */
        public SecretsCountOptions build() {
            return new SecretsCountOptions(this);
        }
    }
}
