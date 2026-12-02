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

import java.time.OffsetDateTime;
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
public final class HelmConversionSettingsResponse {
    @JsonProperty("inference_key_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<HelmConversionInferenceKeyKind> inferenceKeyKind = JsonField.missing();

    @JsonProperty("inference_key_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> inferenceKeySecretId = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("platform_default_model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> platformDefaultModel = JsonField.missing();

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAt = JsonField.missing();

    @JsonProperty("updated_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> updatedBy = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionSettingsResponse() {}

    private HelmConversionSettingsResponse(Builder builder) {
        this.inferenceKeyKind = builder.inferenceKeyKind;
        this.inferenceKeySecretId = builder.inferenceKeySecretId;
        this.model = builder.model;
        this.platformDefaultModel = builder.platformDefaultModel;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionSettingsResponse}.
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
        builder.inferenceKeyKind = inferenceKeyKind;
        builder.inferenceKeySecretId = inferenceKeySecretId;
        builder.model = model;
        builder.platformDefaultModel = platformDefaultModel;
        builder.updatedAt = updatedAt;
        builder.updatedBy = updatedBy;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code inference_key_kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<HelmConversionInferenceKeyKind> inferenceKeyKind() {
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
     * The platform default model; absent: the platform sets none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> platformDefaultModel() {
        return platformDefaultModel.asOptional();
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> updatedAt() {
        return updatedAt.asOptional();
    }

    /**
     * The {@code updated_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> updatedBy() {
        return updatedBy.asOptional();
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
        HelmConversionSettingsResponse that = (HelmConversionSettingsResponse) o;
        return Objects.equals(inferenceKeyKind, that.inferenceKeyKind)
                && Objects.equals(inferenceKeySecretId, that.inferenceKeySecretId)
                && Objects.equals(model, that.model)
                && Objects.equals(platformDefaultModel, that.platformDefaultModel)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(updatedBy, that.updatedBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                inferenceKeyKind,
                inferenceKeySecretId,
                model,
                platformDefaultModel,
                updatedAt,
                updatedBy,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionSettingsResponse{"
                + "inferenceKeyKind="
                + inferenceKeyKind
                + ", inferenceKeySecretId="
                + inferenceKeySecretId
                + ", model="
                + model
                + ", platformDefaultModel="
                + platformDefaultModel
                + ", updatedAt="
                + updatedAt
                + ", updatedBy="
                + updatedBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionSettingsResponse}. */
    public static final class Builder {
        private JsonField<HelmConversionInferenceKeyKind> inferenceKeyKind = JsonField.missing();
        private JsonField<UUID> inferenceKeySecretId = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<String> platformDefaultModel = JsonField.missing();
        private JsonField<OffsetDateTime> updatedAt = JsonField.missing();
        private JsonField<UUID> updatedBy = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code inference_key_kind} property.
         *
         * @param inferenceKeyKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inferenceKeyKind(HelmConversionInferenceKeyKind inferenceKeyKind) {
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
         * The platform default model; absent: the platform sets none.
         *
         * @param platformDefaultModel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platformDefaultModel(String platformDefaultModel) {
            this.platformDefaultModel = JsonField.ofNullable(platformDefaultModel);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = JsonField.ofNullable(updatedAt);
            return this;
        }

        /**
         * The {@code updated_by} property.
         *
         * @param updatedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedBy(UUID updatedBy) {
            this.updatedBy = JsonField.ofNullable(updatedBy);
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
         * The {@code HelmConversionSettingsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionSettingsResponse build() {
            return new HelmConversionSettingsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionSettingsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionSettingsResponse fromJson(String json) {
        return Utils.parse(json, HelmConversionSettingsResponse.class);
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
