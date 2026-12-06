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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HelmConversionSettingsUpdatedLog {
    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("inference_key_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> inferenceKeyKind = JsonField.missing();

    @JsonProperty("inference_key_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> inferenceKeySecretId = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionSettingsUpdatedLog() {}

    private HelmConversionSettingsUpdatedLog(Builder builder) {
        this.harborId = builder.harborId;
        this.inferenceKeyKind = builder.inferenceKeyKind;
        this.inferenceKeySecretId = builder.inferenceKeySecretId;
        this.model = builder.model;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionSettingsUpdatedLog}.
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
        builder.harborId = harborId;
        builder.inferenceKeyKind = inferenceKeyKind;
        builder.inferenceKeySecretId = inferenceKeySecretId;
        builder.model = model;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * <code>openRouterKey</code> or <code>hyperfluidModel</code> (<code>anthropicApiKey</code> and
     * <code>claudeOauthToken</code> in entries written before they were retired).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> inferenceKeyKind() {
        return inferenceKeyKind.asOptional();
    }

    /**
     * The {@code inference_key_secret_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> inferenceKeySecretId() {
        return inferenceKeySecretId.asOptional();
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
        HelmConversionSettingsUpdatedLog that = (HelmConversionSettingsUpdatedLog) o;
        return Objects.equals(harborId, that.harborId)
                && Objects.equals(inferenceKeyKind, that.inferenceKeyKind)
                && Objects.equals(inferenceKeySecretId, that.inferenceKeySecretId)
                && Objects.equals(model, that.model)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                harborId, inferenceKeyKind, inferenceKeySecretId, model, additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionSettingsUpdatedLog{"
                + "harborId="
                + harborId
                + ", inferenceKeyKind="
                + inferenceKeyKind
                + ", inferenceKeySecretId="
                + inferenceKeySecretId
                + ", model="
                + model
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionSettingsUpdatedLog}. */
    public static final class Builder {
        private UUID harborId;
        private JsonField<String> inferenceKeyKind = JsonField.missing();
        private JsonField<UUID> inferenceKeySecretId = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * <code>openRouterKey</code> or <code>hyperfluidModel</code> (<code>anthropicApiKey</code>
         * and <code>claudeOauthToken</code> in entries written before they were retired).
         *
         * @param inferenceKeyKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inferenceKeyKind(String inferenceKeyKind) {
            this.inferenceKeyKind = JsonField.ofNullable(inferenceKeyKind);
            return this;
        }

        /**
         * The {@code inference_key_secret_id} property.
         *
         * @param inferenceKeySecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inferenceKeySecretId(UUID inferenceKeySecretId) {
            this.inferenceKeySecretId = JsonField.ofNullable(inferenceKeySecretId);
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
         * The {@code HelmConversionSettingsUpdatedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionSettingsUpdatedLog build() {
            Utils.checkRequired(harborId, "harbor_id");
            return new HelmConversionSettingsUpdatedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionSettingsUpdatedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionSettingsUpdatedLog fromJson(String json) {
        return Utils.parse(json, HelmConversionSettingsUpdatedLog.class);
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
