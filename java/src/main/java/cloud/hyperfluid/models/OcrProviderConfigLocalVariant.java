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
 * Use a local vLLM OCR model (e.g. DeepSeek-OCR on GPU)
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OcrProviderConfigLocalVariant {
    @JsonProperty("api_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> apiKey = JsonField.missing();

    @JsonProperty("api_key_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SecretRef> apiKeySecret = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("text_layer_fastpath")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> textLayerFastpath = JsonField.missing();

    @JsonProperty("type")
    private String type = "local";

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OcrProviderConfigLocalVariant() {}

    private OcrProviderConfigLocalVariant(Builder builder) {
        this.apiKey = builder.apiKey;
        this.apiKeySecret = builder.apiKeySecret;
        this.model = builder.model;
        this.textLayerFastpath = builder.textLayerFastpath;
        this.type = builder.type;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OcrProviderConfigLocalVariant}.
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
        builder.apiKey = apiKey;
        builder.apiKeySecret = apiKeySecret;
        builder.model = model;
        builder.textLayerFastpath = textLayerFastpath;
        builder.type = type;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code api_key} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> apiKey() {
        return apiKey.asOptional();
    }

    /**
     * The {@code api_key_secret} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SecretRef> apiKeySecret() {
        return apiKeySecret.asOptional();
    }

    /**
     * The {@code model} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * When true, extract the embedded PDF text layer per page and skip OCR for pages that already
     * have enough text. Opt-in; defaults to false.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> textLayerFastpath() {
        return textLayerFastpath.asOptional();
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code url} property.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        OcrProviderConfigLocalVariant that = (OcrProviderConfigLocalVariant) o;
        return Objects.equals(apiKey, that.apiKey)
                && Objects.equals(apiKeySecret, that.apiKeySecret)
                && Objects.equals(model, that.model)
                && Objects.equals(textLayerFastpath, that.textLayerFastpath)
                && Objects.equals(type, that.type)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiKey, apiKeySecret, model, textLayerFastpath, type, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "OcrProviderConfigLocalVariant{"
                + "apiKey="
                + apiKey
                + ", apiKeySecret="
                + apiKeySecret
                + ", model="
                + model
                + ", textLayerFastpath="
                + textLayerFastpath
                + ", type="
                + type
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OcrProviderConfigLocalVariant}. */
    public static final class Builder {
        private JsonField<String> apiKey = JsonField.missing();
        private JsonField<SecretRef> apiKeySecret = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<Boolean> textLayerFastpath = JsonField.missing();
        private String type = "local";
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code api_key} property.
         *
         * @param apiKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder apiKey(String apiKey) {
            this.apiKey = JsonField.ofNullable(apiKey);
            return this;
        }

        /**
         * The {@code api_key_secret} property.
         *
         * @param apiKeySecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder apiKeySecret(SecretRef apiKeySecret) {
            this.apiKeySecret = JsonField.ofNullable(apiKeySecret);
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * When true, extract the embedded PDF text layer per page and skip OCR for pages that
         * already have enough text. Opt-in; defaults to false.
         *
         * @param textLayerFastpath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder textLayerFastpath(Boolean textLayerFastpath) {
            this.textLayerFastpath = JsonField.ofNullable(textLayerFastpath);
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code OcrProviderConfigLocalVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OcrProviderConfigLocalVariant build() {
            Utils.checkRequired(type, "type");
            Utils.checkRequired(url, "url");
            return new OcrProviderConfigLocalVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code OcrProviderConfigLocalVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OcrProviderConfigLocalVariant fromJson(String json) {
        return Utils.parse(json, OcrProviderConfigLocalVariant.class);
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
