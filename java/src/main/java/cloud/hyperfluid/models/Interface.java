// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * One versioned API a part provides: <code>&lt;name&gt;/v&lt;major&gt;</code>, described by its
 * whole OpenAPI document.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Interface {
    @JsonProperty("document")
    private Map<String, Object> document;

    @JsonProperty("key")
    private String key;

    @JsonProperty("version")
    private String version;

    @JsonProperty("visibility")
    private VisibilityModel visibility;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Interface() {}

    private Interface(Builder builder) {
        this.document = Utils.copyMap(builder.document);
        this.key = builder.key;
        this.version = builder.version;
        this.visibility = builder.visibility;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Interface}.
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
        builder.document = Utils.mutableMap(document);
        builder.key = key;
        builder.version = version;
        builder.visibility = visibility;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code document} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> document() {
        return Utils.required(document, "document");
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * <code>info.version</code> of the document, as written.
     *
     * @return the value, never null
     */
    public String version() {
        return Utils.required(version, "version");
    }

    /**
     * The {@code visibility} property.
     *
     * @return the value, never null
     */
    public VisibilityModel visibility() {
        return Utils.required(visibility, "visibility");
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
        Interface that = (Interface) o;
        return Objects.equals(document, that.document)
                && Objects.equals(key, that.key)
                && Objects.equals(version, that.version)
                && Objects.equals(visibility, that.visibility)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(document, key, version, visibility, additionalProperties);
    }

    @Override
    public String toString() {
        return "Interface{"
                + "document="
                + document
                + ", key="
                + key
                + ", version="
                + version
                + ", visibility="
                + visibility
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Interface}. */
    public static final class Builder {
        private Map<String, Object> document;
        private String key;
        private String version;
        private VisibilityModel visibility;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code document} property.
         *
         * @param document the value
         * @return this builder
         */
        public Builder document(Map<String, Object> document) {
            this.document = Utils.mutableMap(document);
            return this;
        }

        /**
         * Puts an entry in {@code document}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDocumentItem(String key, Object item) {
            if (this.document == null) {
                this.document = new LinkedHashMap<>();
            }
            this.document.put(key, item);
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * <code>info.version</code> of the document, as written.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        /**
         * The {@code visibility} property.
         *
         * @param visibility the value
         * @return this builder
         */
        public Builder visibility(VisibilityModel visibility) {
            this.visibility = visibility;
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
         * The {@code Interface}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Interface build() {
            Utils.checkRequired(document, "document");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(version, "version");
            Utils.checkRequired(visibility, "visibility");
            return new Interface(this);
        }
    }

    /**
     * Parse {@code json} as {@code Interface}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Interface fromJson(String json) {
        return Utils.parse(json, Interface.class);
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
