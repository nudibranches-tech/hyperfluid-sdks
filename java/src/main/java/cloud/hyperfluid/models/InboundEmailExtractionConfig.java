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
 * Optional extraction step appended after landing attachments to S3 in an inbound email pipeline
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InboundEmailExtractionConfig {
    @JsonProperty("metadata_storage")
    private MetadataStorageConfig metadataStorage;

    @JsonProperty("ocr_api_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ocrApiKey = JsonField.missing();

    @JsonProperty("ocr_provider")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OcrProviderConfig> ocrProvider = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InboundEmailExtractionConfig() {}

    private InboundEmailExtractionConfig(Builder builder) {
        this.metadataStorage = builder.metadataStorage;
        this.ocrApiKey = builder.ocrApiKey;
        this.ocrProvider = builder.ocrProvider;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InboundEmailExtractionConfig}.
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
        builder.metadataStorage = metadataStorage;
        builder.ocrApiKey = ocrApiKey;
        builder.ocrProvider = ocrProvider;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code metadata_storage} property.
     *
     * @return the value, never null
     */
    public MetadataStorageConfig metadataStorage() {
        return Utils.required(metadataStorage, "metadata_storage");
    }

    /**
     * API key for Mistral OCR. Required when ocr_provider is Mistral (the default).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ocrApiKey() {
        return ocrApiKey.asOptional();
    }

    /**
     * The {@code ocr_provider} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OcrProviderConfig> ocrProvider() {
        return ocrProvider.asOptional();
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
        InboundEmailExtractionConfig that = (InboundEmailExtractionConfig) o;
        return Objects.equals(metadataStorage, that.metadataStorage)
                && Objects.equals(ocrApiKey, that.ocrApiKey)
                && Objects.equals(ocrProvider, that.ocrProvider)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(metadataStorage, ocrApiKey, ocrProvider, additionalProperties);
    }

    @Override
    public String toString() {
        return "InboundEmailExtractionConfig{"
                + "metadataStorage="
                + metadataStorage
                + ", ocrApiKey="
                + ocrApiKey
                + ", ocrProvider="
                + ocrProvider
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InboundEmailExtractionConfig}. */
    public static final class Builder {
        private MetadataStorageConfig metadataStorage;
        private JsonField<String> ocrApiKey = JsonField.missing();
        private JsonField<OcrProviderConfig> ocrProvider = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code metadata_storage} property.
         *
         * @param metadataStorage the value
         * @return this builder
         */
        public Builder metadataStorage(MetadataStorageConfig metadataStorage) {
            this.metadataStorage = metadataStorage;
            return this;
        }

        /**
         * API key for Mistral OCR. Required when ocr_provider is Mistral (the default).
         *
         * @param ocrApiKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ocrApiKey(String ocrApiKey) {
            this.ocrApiKey = JsonField.ofNullable(ocrApiKey);
            return this;
        }

        /**
         * The {@code ocr_provider} property.
         *
         * @param ocrProvider the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ocrProvider(OcrProviderConfig ocrProvider) {
            this.ocrProvider = JsonField.ofNullable(ocrProvider);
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
         * The {@code InboundEmailExtractionConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InboundEmailExtractionConfig build() {
            Utils.checkRequired(metadataStorage, "metadata_storage");
            return new InboundEmailExtractionConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code InboundEmailExtractionConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InboundEmailExtractionConfig fromJson(String json) {
        return Utils.parse(json, InboundEmailExtractionConfig.class);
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
