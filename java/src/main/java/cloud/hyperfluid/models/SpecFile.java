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
 * A file of the Spec as the repository holds it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SpecFile {
    @JsonProperty("content")
    private String content;

    @JsonProperty("layer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Layer> layer = JsonField.missing();

    @JsonProperty("path")
    private String path;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SpecFile() {}

    private SpecFile(Builder builder) {
        this.content = builder.content;
        this.layer = builder.layer;
        this.path = builder.path;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SpecFile}.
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
        builder.content = content;
        builder.layer = layer;
        builder.path = path;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code content} property.
     *
     * @return the value, never null
     */
    public String content() {
        return Utils.required(content, "content");
    }

    /**
     * The {@code layer} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Layer> layer() {
        return layer.asOptional();
    }

    /**
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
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
        SpecFile that = (SpecFile) o;
        return Objects.equals(content, that.content)
                && Objects.equals(layer, that.layer)
                && Objects.equals(path, that.path)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, layer, path, additionalProperties);
    }

    @Override
    public String toString() {
        return "SpecFile{"
                + "content="
                + content
                + ", layer="
                + layer
                + ", path="
                + path
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SpecFile}. */
    public static final class Builder {
        private String content;
        private JsonField<Layer> layer = JsonField.missing();
        private String path;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code content} property.
         *
         * @param content the value
         * @return this builder
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * The {@code layer} property.
         *
         * @param layer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder layer(Layer layer) {
            this.layer = JsonField.ofNullable(layer);
            return this;
        }

        /**
         * The {@code path} property.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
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
         * The {@code SpecFile}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SpecFile build() {
            Utils.checkRequired(content, "content");
            Utils.checkRequired(path, "path");
            return new SpecFile(this);
        }
    }

    /**
     * Parse {@code json} as {@code SpecFile}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SpecFile fromJson(String json) {
        return Utils.parse(json, SpecFile.class);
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
