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
import java.util.UUID;

/**
 * Inference selection for an agent.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentInferenceDto {
    @JsonProperty("api_key_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> apiKeySecretId = JsonField.missing();

    @JsonProperty("endpoint_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpointUrl = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("provider")
    private String provider;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentInferenceDto() {}

    private AiAgentInferenceDto(Builder builder) {
        this.apiKeySecretId = builder.apiKeySecretId;
        this.endpointUrl = builder.endpointUrl;
        this.model = builder.model;
        this.provider = builder.provider;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentInferenceDto}.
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
        builder.apiKeySecretId = apiKeySecretId;
        builder.endpointUrl = endpointUrl;
        builder.model = model;
        builder.provider = provider;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Id of a Passe Partout secret of type <code>plaintext</code> holding the OpenRouter API key.
     * Required when <code>provider</code> is <code>openrouter</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> apiKeySecretId() {
        return apiKeySecretId.asOptional();
    }

    /**
     * TEST-ONLY (#3021): OpenAI-compatible base URL for the <code>custom</code> provider.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpointUrl() {
        return endpointUrl.asOptional();
    }

    /**
     * Model selection. For <code>sapience</code>: <code>sapience:shared/&lt;name&gt;</code> or
     * <code>sapience:org/&lt;name&gt;</code>. For <code>openrouter</code>: the bare model id (e.g.
     * <code>deepseek/deepseek-chat</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * <code>sapience</code> (in-cluster LLMaaS, default) or <code>openrouter</code> (external).
     *
     * @return the value, never null
     */
    public String provider() {
        return Utils.required(provider, "provider");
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
        AiAgentInferenceDto that = (AiAgentInferenceDto) o;
        return Objects.equals(apiKeySecretId, that.apiKeySecretId)
                && Objects.equals(endpointUrl, that.endpointUrl)
                && Objects.equals(model, that.model)
                && Objects.equals(provider, that.provider)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apiKeySecretId, endpointUrl, model, provider, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentInferenceDto{"
                + "apiKeySecretId="
                + apiKeySecretId
                + ", endpointUrl="
                + endpointUrl
                + ", model="
                + model
                + ", provider="
                + provider
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentInferenceDto}. */
    public static final class Builder {
        private JsonField<UUID> apiKeySecretId = JsonField.missing();
        private JsonField<String> endpointUrl = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private String provider;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Id of a Passe Partout secret of type <code>plaintext</code> holding the OpenRouter API
         * key. Required when <code>provider</code> is <code>openrouter</code>.
         *
         * @param apiKeySecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder apiKeySecretId(UUID apiKeySecretId) {
            this.apiKeySecretId = JsonField.ofNullable(apiKeySecretId);
            return this;
        }

        /**
         * TEST-ONLY (#3021): OpenAI-compatible base URL for the <code>custom</code> provider.
         *
         * @param endpointUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpointUrl(String endpointUrl) {
            this.endpointUrl = JsonField.ofNullable(endpointUrl);
            return this;
        }

        /**
         * Model selection. For <code>sapience</code>: <code>sapience:shared/&lt;name&gt;</code> or
         * <code>sapience:org/&lt;name&gt;</code>. For <code>openrouter</code>: the bare model id
         * (e.g. <code>deepseek/deepseek-chat</code>).
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * <code>sapience</code> (in-cluster LLMaaS, default) or <code>openrouter</code> (external).
         *
         * @param provider the value
         * @return this builder
         */
        public Builder provider(String provider) {
            this.provider = provider;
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
         * The {@code AiAgentInferenceDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentInferenceDto build() {
            Utils.checkRequired(provider, "provider");
            return new AiAgentInferenceDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentInferenceDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentInferenceDto fromJson(String json) {
        return Utils.parse(json, AiAgentInferenceDto.class);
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
