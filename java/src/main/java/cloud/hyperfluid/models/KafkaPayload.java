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
 * A key, a value or a header value, decoded.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaPayload {
    @JsonProperty("encoding")
    private KafkaPayloadEncoding encoding;

    @JsonProperty("json")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> json = JsonField.missing();

    @JsonProperty("schema_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> schemaId = JsonField.missing();

    @JsonProperty("size_bytes")
    private Integer sizeBytes;

    @JsonProperty("text")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> text = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaPayload() {}

    private KafkaPayload(Builder builder) {
        this.encoding = builder.encoding;
        this.json = builder.json.map(Utils::copyMap);
        this.schemaId = builder.schemaId;
        this.sizeBytes = builder.sizeBytes;
        this.text = builder.text;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaPayload}.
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
        builder.encoding = encoding;
        builder.json = json.map(Utils::mutableMap);
        builder.schemaId = schemaId;
        builder.sizeBytes = sizeBytes;
        builder.text = text;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code encoding} property.
     *
     * @return the value, never null
     */
    public KafkaPayloadEncoding encoding() {
        return Utils.required(encoding, "encoding");
    }

    /**
     * For <code>json</code>, <code>avro</code>, <code>protobuf</code> and <code>json_schema</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> json() {
        return json.asOptional();
    }

    /**
     * The registry schema id of a registry-framed payload.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> schemaId() {
        return schemaId.asOptional();
    }

    /**
     * The size of the raw payload.
     *
     * @return the value, never null
     */
    public Integer sizeBytes() {
        return Utils.required(sizeBytes, "size_bytes");
    }

    /**
     * For <code>utf8</code>, and the base64 text for <code>base64</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> text() {
        return text.asOptional();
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
        KafkaPayload that = (KafkaPayload) o;
        return Objects.equals(encoding, that.encoding)
                && Objects.equals(json, that.json)
                && Objects.equals(schemaId, that.schemaId)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(text, that.text)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(encoding, json, schemaId, sizeBytes, text, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaPayload{"
                + "encoding="
                + encoding
                + ", json="
                + json
                + ", schemaId="
                + schemaId
                + ", sizeBytes="
                + sizeBytes
                + ", text="
                + text
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaPayload}. */
    public static final class Builder {
        private KafkaPayloadEncoding encoding;
        private JsonField<Map<String, Object>> json = JsonField.missing();
        private JsonField<Integer> schemaId = JsonField.missing();
        private Integer sizeBytes;
        private JsonField<String> text = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code encoding} property.
         *
         * @param encoding the value
         * @return this builder
         */
        public Builder encoding(KafkaPayloadEncoding encoding) {
            this.encoding = encoding;
            return this;
        }

        /**
         * For <code>json</code>, <code>avro</code>, <code>protobuf</code> and <code>json_schema
         * </code>.
         *
         * @param json the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder json(Map<String, Object> json) {
            this.json = JsonField.ofNullable(Utils.mutableMap(json));
            return this;
        }

        /**
         * Puts an entry in {@code json}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putJsonItem(String key, Object item) {
            Map<String, Object> items = this.json.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.json = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The registry schema id of a registry-framed payload.
         *
         * @param schemaId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schemaId(Integer schemaId) {
            this.schemaId = JsonField.ofNullable(schemaId);
            return this;
        }

        /**
         * The size of the raw payload.
         *
         * @param sizeBytes the value
         * @return this builder
         */
        public Builder sizeBytes(Integer sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }

        /**
         * For <code>utf8</code>, and the base64 text for <code>base64</code>.
         *
         * @param text the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder text(String text) {
            this.text = JsonField.ofNullable(text);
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
         * The {@code KafkaPayload}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaPayload build() {
            Utils.checkRequired(encoding, "encoding");
            Utils.checkRequired(sizeBytes, "size_bytes");
            return new KafkaPayload(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaPayload}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaPayload fromJson(String json) {
        return Utils.parse(json, KafkaPayload.class);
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
