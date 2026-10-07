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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Classification configuration for AI processing
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ClassificationConfig {
    @JsonProperty("api_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> apiKey = JsonField.missing();

    @JsonProperty("api_key_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SecretRef> apiKeySecret = JsonField.missing();

    @JsonProperty("labels")
    private List<Label> labels;

    @JsonProperty("max_content_chars")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxContentChars = JsonField.missing();

    @JsonProperty("model_base_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> modelBaseUrl = JsonField.missing();

    @JsonProperty("model_name")
    private String modelName;

    @JsonProperty("ocr_provider")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OcrProviderConfig> ocrProvider = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ClassificationConfig() {}

    private ClassificationConfig(Builder builder) {
        this.apiKey = builder.apiKey;
        this.apiKeySecret = builder.apiKeySecret;
        this.labels = Utils.copyList(builder.labels);
        this.maxContentChars = builder.maxContentChars;
        this.modelBaseUrl = builder.modelBaseUrl;
        this.modelName = builder.modelName;
        this.ocrProvider = builder.ocrProvider;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ClassificationConfig}.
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
        builder.labels = Utils.mutableList(labels);
        builder.maxContentChars = maxContentChars;
        builder.modelBaseUrl = modelBaseUrl;
        builder.modelName = modelName;
        builder.ocrProvider = ocrProvider;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * API key for the AI model (e.g., Mistral), as a literal.
     *
     * <p>Optional since #3691: a caller may send <code>api_key_secret</code> instead, and exactly
     * one of the two is required. It stays a plain string so every client written before the secret
     * form keeps working unchanged.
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
     * Document classification labels (supports both static and dynamic labels)
     *
     * @return the value, never null
     */
    public List<Label> labels() {
        return Utils.required(labels, "labels");
    }

    /**
     * Hard cap on document content (in chars) sent to the LLM per request. Oversize content is
     * reduced via map-reduce summarization. Uses the executor's library default (120_000) when
     * absent.
     *
     * <p>The cap is in characters while the model bounds its input in tokens, so the safe value
     * depends on the corpus: dense text (OCR'd accounting tables, amounts, dates, accented French)
     * costs more tokens per character than the default assumes, and the default then overflows the
     * context window. Lower it for such a corpus; raise it for a wider-context model.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxContentChars() {
        return maxContentChars.asOptional();
    }

    /**
     * Base URL for the model API. Defaults to Mistral API when not set. Set to a vLLM/KServe
     * endpoint for self-hosted models (e.g.,
     * "http://ministral-3-8b-rocm-predictor.kserve.svc.cluster.local/v1").
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> modelBaseUrl() {
        return modelBaseUrl.asOptional();
    }

    /**
     * Model name (e.g., "mistral-large-latest")
     *
     * @return the value, never null
     */
    public String modelName() {
        return Utils.required(modelName, "model_name");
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
        ClassificationConfig that = (ClassificationConfig) o;
        return Objects.equals(apiKey, that.apiKey)
                && Objects.equals(apiKeySecret, that.apiKeySecret)
                && Objects.equals(labels, that.labels)
                && Objects.equals(maxContentChars, that.maxContentChars)
                && Objects.equals(modelBaseUrl, that.modelBaseUrl)
                && Objects.equals(modelName, that.modelName)
                && Objects.equals(ocrProvider, that.ocrProvider)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiKey,
                apiKeySecret,
                labels,
                maxContentChars,
                modelBaseUrl,
                modelName,
                ocrProvider,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ClassificationConfig{"
                + "apiKey="
                + apiKey
                + ", apiKeySecret="
                + apiKeySecret
                + ", labels="
                + labels
                + ", maxContentChars="
                + maxContentChars
                + ", modelBaseUrl="
                + modelBaseUrl
                + ", modelName="
                + modelName
                + ", ocrProvider="
                + ocrProvider
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ClassificationConfig}. */
    public static final class Builder {
        private JsonField<String> apiKey = JsonField.missing();
        private JsonField<SecretRef> apiKeySecret = JsonField.missing();
        private List<Label> labels;
        private JsonField<Long> maxContentChars = JsonField.missing();
        private JsonField<String> modelBaseUrl = JsonField.missing();
        private String modelName;
        private JsonField<OcrProviderConfig> ocrProvider = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * API key for the AI model (e.g., Mistral), as a literal.
         *
         * <p>Optional since #3691: a caller may send <code>api_key_secret</code> instead, and
         * exactly one of the two is required. It stays a plain string so every client written
         * before the secret form keeps working unchanged.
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
         * Document classification labels (supports both static and dynamic labels)
         *
         * @param labels the value
         * @return this builder
         */
        public Builder labels(List<Label> labels) {
            this.labels = Utils.mutableList(labels);
            return this;
        }

        /**
         * Adds an item to {@code labels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLabelsItem(Label item) {
            if (this.labels == null) {
                this.labels = new ArrayList<>();
            }
            this.labels.add(item);
            return this;
        }

        /**
         * Hard cap on document content (in chars) sent to the LLM per request. Oversize content is
         * reduced via map-reduce summarization. Uses the executor's library default (120_000) when
         * absent.
         *
         * <p>The cap is in characters while the model bounds its input in tokens, so the safe value
         * depends on the corpus: dense text (OCR'd accounting tables, amounts, dates, accented
         * French) costs more tokens per character than the default assumes, and the default then
         * overflows the context window. Lower it for such a corpus; raise it for a wider-context
         * model.
         *
         * @param maxContentChars the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxContentChars(Long maxContentChars) {
            this.maxContentChars = JsonField.ofNullable(maxContentChars);
            return this;
        }

        /**
         * Base URL for the model API. Defaults to Mistral API when not set. Set to a vLLM/KServe
         * endpoint for self-hosted models (e.g.,
         * "http://ministral-3-8b-rocm-predictor.kserve.svc.cluster.local/v1").
         *
         * @param modelBaseUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder modelBaseUrl(String modelBaseUrl) {
            this.modelBaseUrl = JsonField.ofNullable(modelBaseUrl);
            return this;
        }

        /**
         * Model name (e.g., "mistral-large-latest")
         *
         * @param modelName the value
         * @return this builder
         */
        public Builder modelName(String modelName) {
            this.modelName = modelName;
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
         * The {@code ClassificationConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ClassificationConfig build() {
            Utils.checkRequired(labels, "labels");
            Utils.checkRequired(modelName, "model_name");
            return new ClassificationConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code ClassificationConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ClassificationConfig fromJson(String json) {
        return Utils.parse(json, ClassificationConfig.class);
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
