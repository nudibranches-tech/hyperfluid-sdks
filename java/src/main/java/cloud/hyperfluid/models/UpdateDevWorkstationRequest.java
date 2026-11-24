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
 * Partial update of a workstation's inference settings. Every field is optional; only present
 * fields are applied to the CR <code>spec.inference</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateDevWorkstationRequest {
    @JsonProperty("inference_model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> inferenceModel = JsonField.missing();

    @JsonProperty("inference_provider")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> inferenceProvider = JsonField.missing();

    @JsonProperty("openrouter_key_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> openrouterKeySecretId = JsonField.missing();

    @JsonProperty("volume_backup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateDevWorkstationRequest() {}

    private UpdateDevWorkstationRequest(Builder builder) {
        this.inferenceModel = builder.inferenceModel;
        this.inferenceProvider = builder.inferenceProvider;
        this.openrouterKeySecretId = builder.openrouterKeySecretId;
        this.volumeBackup = builder.volumeBackup;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateDevWorkstationRequest}.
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
        builder.inferenceModel = inferenceModel;
        builder.inferenceProvider = inferenceProvider;
        builder.openrouterKeySecretId = openrouterKeySecretId;
        builder.volumeBackup = volumeBackup;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Provider-qualified opencode model id to default to. When present (even empty), replaces the
     * workstation's default model; an empty string clears it so the entrypoint's curated default
     * applies again.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> inferenceModel() {
        return inferenceModel.asOptional();
    }

    /**
     * Inference provider: <code>sapience</code> (in-cluster LLMaaS), <code>openrouter</code>
     * (external), or <code>claude</code> (Claude Code as the workstation agent). When present,
     * replaces the workstation's provider.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> inferenceProvider() {
        return inferenceProvider.asOptional();
    }

    /**
     * Id of a Passe Partout secret of type <code>plaintext</code> holding the OpenRouter API key.
     * When present, replaces the workstation's key secret reference.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> openrouterKeySecretId() {
        return openrouterKeySecretId.asOptional();
    }

    /**
     * The {@code volume_backup} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupInput> volumeBackup() {
        return volumeBackup.asOptional();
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
        UpdateDevWorkstationRequest that = (UpdateDevWorkstationRequest) o;
        return Objects.equals(inferenceModel, that.inferenceModel)
                && Objects.equals(inferenceProvider, that.inferenceProvider)
                && Objects.equals(openrouterKeySecretId, that.openrouterKeySecretId)
                && Objects.equals(volumeBackup, that.volumeBackup)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                inferenceModel,
                inferenceProvider,
                openrouterKeySecretId,
                volumeBackup,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateDevWorkstationRequest{"
                + "inferenceModel="
                + inferenceModel
                + ", inferenceProvider="
                + inferenceProvider
                + ", openrouterKeySecretId="
                + openrouterKeySecretId
                + ", volumeBackup="
                + volumeBackup
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateDevWorkstationRequest}. */
    public static final class Builder {
        private JsonField<String> inferenceModel = JsonField.missing();
        private JsonField<String> inferenceProvider = JsonField.missing();
        private JsonField<UUID> openrouterKeySecretId = JsonField.missing();
        private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Provider-qualified opencode model id to default to. When present (even empty), replaces
         * the workstation's default model; an empty string clears it so the entrypoint's curated
         * default applies again.
         *
         * @param inferenceModel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inferenceModel(String inferenceModel) {
            this.inferenceModel = JsonField.ofNullable(inferenceModel);
            return this;
        }

        /**
         * Inference provider: <code>sapience</code> (in-cluster LLMaaS), <code>openrouter</code>
         * (external), or <code>claude</code> (Claude Code as the workstation agent). When present,
         * replaces the workstation's provider.
         *
         * @param inferenceProvider the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inferenceProvider(String inferenceProvider) {
            this.inferenceProvider = JsonField.ofNullable(inferenceProvider);
            return this;
        }

        /**
         * Id of a Passe Partout secret of type <code>plaintext</code> holding the OpenRouter API
         * key. When present, replaces the workstation's key secret reference.
         *
         * @param openrouterKeySecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder openrouterKeySecretId(UUID openrouterKeySecretId) {
            this.openrouterKeySecretId = JsonField.ofNullable(openrouterKeySecretId);
            return this;
        }

        /**
         * The {@code volume_backup} property.
         *
         * @param volumeBackup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackup(VolumeBackupInput volumeBackup) {
            this.volumeBackup = JsonField.ofNullable(volumeBackup);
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
         * The {@code UpdateDevWorkstationRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateDevWorkstationRequest build() {
            return new UpdateDevWorkstationRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateDevWorkstationRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateDevWorkstationRequest fromJson(String json) {
        return Utils.parse(json, UpdateDevWorkstationRequest.class);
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
