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
 * The provider, the model and the key a catalog calls. The key is never here: <code>secret_id
 * </code> is the id of a console secret, read server-side at call time and never returned by any
 * route.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiModel {
    @JsonProperty("model")
    private String model;

    @JsonProperty("provider")
    private InferenceProvider provider;

    @JsonProperty("secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> secretId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiModel() {}

    private AiModel(Builder builder) {
        this.model = builder.model;
        this.provider = builder.provider;
        this.secretId = builder.secretId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiModel}.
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
        builder.model = model;
        builder.provider = provider;
        builder.secretId = secretId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>sapience:flavor|shared|org/&lt;name&gt;</code> for Sapience, the provider's own id
     * otherwise (<code>anthropic/claude-sonnet-4.5</code> on OpenRouter, <code>claude-sonnet-4-5
     * </code> on Anthropic).
     *
     * @return the value, never null
     */
    public String model() {
        return Utils.required(model, "model");
    }

    /**
     * The {@code provider} property.
     *
     * @return the value, never null
     */
    public InferenceProvider provider() {
        return Utils.required(provider, "provider");
    }

    /**
     * The org-scoped <code>plaintext</code> secret holding the key: required for <code>openrouter
     * </code> and <code>claude</code>, absent for <code>sapience</code>, which needs no key.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> secretId() {
        return secretId.asOptional();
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
        AiModel that = (AiModel) o;
        return Objects.equals(model, that.model)
                && Objects.equals(provider, that.provider)
                && Objects.equals(secretId, that.secretId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, provider, secretId, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiModel{"
                + "model="
                + model
                + ", provider="
                + provider
                + ", secretId="
                + secretId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiModel}. */
    public static final class Builder {
        private String model;
        private InferenceProvider provider;
        private JsonField<UUID> secretId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>sapience:flavor|shared|org/&lt;name&gt;</code> for Sapience, the provider's own id
         * otherwise (<code>anthropic/claude-sonnet-4.5</code> on OpenRouter, <code>
         * claude-sonnet-4-5</code> on Anthropic).
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * The {@code provider} property.
         *
         * @param provider the value
         * @return this builder
         */
        public Builder provider(InferenceProvider provider) {
            this.provider = provider;
            return this;
        }

        /**
         * The org-scoped <code>plaintext</code> secret holding the key: required for <code>
         * openrouter</code> and <code>claude</code>, absent for <code>sapience</code>, which needs
         * no key.
         *
         * @param secretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder secretId(UUID secretId) {
            this.secretId = JsonField.ofNullable(secretId);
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
         * The {@code AiModel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiModel build() {
            Utils.checkRequired(model, "model");
            Utils.checkRequired(provider, "provider");
            return new AiModel(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiModel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiModel fromJson(String json) {
        return Utils.parse(json, AiModel.class);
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
