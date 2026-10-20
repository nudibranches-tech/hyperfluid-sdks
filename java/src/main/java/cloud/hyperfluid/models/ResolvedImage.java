// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Image a Git source resolved, after merging the file's <code>[defaults.image]</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResolvedImage {
    @JsonProperty("digest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> digest = JsonField.missing();

    @JsonProperty("pullSecret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pullSecret = JsonField.missing();

    @JsonProperty("repository")
    private String repository;

    @JsonProperty("tag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tag = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResolvedImage() {}

    private ResolvedImage(Builder builder) {
        this.digest = builder.digest;
        this.pullSecret = builder.pullSecret;
        this.repository = builder.repository;
        this.tag = builder.tag;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResolvedImage}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.digest = digest;
        builder.pullSecret = pullSecret;
        builder.repository = repository;
        builder.tag = tag;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code digest} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> digest() {
        return digest.asOptional();
    }

    /**
     * Secret Manager name of the <code>oci_registry_config</code> secret to pull with.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pullSecret() {
        return pullSecret.asOptional();
    }

    /**
     * The {@code repository} property.
     *
     * @return the value, never null
     */
    public String repository() {
        return Utils.required(repository, "repository");
    }

    /**
     * The {@code tag} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tag() {
        return tag.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ResolvedImage that = (ResolvedImage) o;
        return Objects.equals(digest, that.digest)
                && Objects.equals(pullSecret, that.pullSecret)
                && Objects.equals(repository, that.repository)
                && Objects.equals(tag, that.tag)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(digest, pullSecret, repository, tag, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResolvedImage{"
                + "digest="
                + digest
                + ", pullSecret="
                + pullSecret
                + ", repository="
                + repository
                + ", tag="
                + tag
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResolvedImage}. */
    public static final class Builder {
        private JsonField<String> digest = JsonField.missing();
        private JsonField<String> pullSecret = JsonField.missing();
        private String repository;
        private JsonField<String> tag = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code digest} property.
         *
         * @param digest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder digest(String digest) {
            this.digest = JsonField.ofNullable(digest);
            return this;
        }

        /**
         * Secret Manager name of the <code>oci_registry_config</code> secret to pull with.
         *
         * @param pullSecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pullSecret(String pullSecret) {
            this.pullSecret = JsonField.ofNullable(pullSecret);
            return this;
        }

        /**
         * The {@code repository} property.
         *
         * @param repository the value
         * @return this builder
         */
        public Builder repository(String repository) {
            this.repository = repository;
            return this;
        }

        /**
         * The {@code tag} property.
         *
         * @param tag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = JsonField.ofNullable(tag);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code ResolvedImage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResolvedImage build() {
            Utils.checkRequired(repository, "repository");
            return new ResolvedImage(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResolvedImage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResolvedImage fromJson(String json) {
        return Utils.parse(json, ResolvedImage.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
