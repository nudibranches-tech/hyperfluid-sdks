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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What decides the model of an environment's audits.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamSettingsResponse {
    @JsonProperty("default_model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> defaultModel = JsonField.missing();

    @JsonProperty("external_models")
    private List<String> externalModels;

    @JsonProperty("platform_default_model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> platformDefaultModel = JsonField.missing();

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamSettingsResponse() {}

    private RedTeamSettingsResponse(Builder builder) {
        this.defaultModel = builder.defaultModel;
        this.externalModels = Utils.copyList(builder.externalModels);
        this.platformDefaultModel = builder.platformDefaultModel;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamSettingsResponse}.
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
        builder.defaultModel = defaultModel;
        builder.externalModels = Utils.mutableList(externalModels);
        builder.platformDefaultModel = platformDefaultModel;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The model this environment's audits use when a run names none. Absent: the platform default
     * applies.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> defaultModel() {
        return defaultModel.asOptional();
    }

    /**
     * The models the organization's <code>red_team_allowed_models</code> rule lets an audit reach
     * outside the cluster. Any other model is only reached while it is served in the cluster.
     *
     * @return the value, never null
     */
    public List<String> externalModels() {
        return Utils.required(externalModels, "external_models");
    }

    /**
     * The platform's default model. Absent: the platform sets none, so an audit needs a model from
     * the environment or from the run itself.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> platformDefaultModel() {
        return platformDefaultModel.asOptional();
    }

    /**
     * When the environment's model was last set or cleared.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> updatedAt() {
        return updatedAt.asOptional();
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
        RedTeamSettingsResponse that = (RedTeamSettingsResponse) o;
        return Objects.equals(defaultModel, that.defaultModel)
                && Objects.equals(externalModels, that.externalModels)
                && Objects.equals(platformDefaultModel, that.platformDefaultModel)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                defaultModel,
                externalModels,
                platformDefaultModel,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamSettingsResponse{"
                + "defaultModel="
                + defaultModel
                + ", externalModels="
                + externalModels
                + ", platformDefaultModel="
                + platformDefaultModel
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamSettingsResponse}. */
    public static final class Builder {
        private JsonField<String> defaultModel = JsonField.missing();
        private List<String> externalModels;
        private JsonField<String> platformDefaultModel = JsonField.missing();
        private JsonField<OffsetDateTime> updatedAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The model this environment's audits use when a run names none. Absent: the platform
         * default applies.
         *
         * @param defaultModel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultModel(String defaultModel) {
            this.defaultModel = JsonField.ofNullable(defaultModel);
            return this;
        }

        /**
         * The models the organization's <code>red_team_allowed_models</code> rule lets an audit
         * reach outside the cluster. Any other model is only reached while it is served in the
         * cluster.
         *
         * @param externalModels the value
         * @return this builder
         */
        public Builder externalModels(List<String> externalModels) {
            this.externalModels = Utils.mutableList(externalModels);
            return this;
        }

        /**
         * Adds an item to {@code external_models}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExternalModelsItem(String item) {
            if (this.externalModels == null) {
                this.externalModels = new ArrayList<>();
            }
            this.externalModels.add(item);
            return this;
        }

        /**
         * The platform's default model. Absent: the platform sets none, so an audit needs a model
         * from the environment or from the run itself.
         *
         * @param platformDefaultModel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platformDefaultModel(String platformDefaultModel) {
            this.platformDefaultModel = JsonField.ofNullable(platformDefaultModel);
            return this;
        }

        /**
         * When the environment's model was last set or cleared.
         *
         * @param updatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = JsonField.ofNullable(updatedAt);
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
         * The {@code RedTeamSettingsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamSettingsResponse build() {
            Utils.checkRequired(externalModels, "external_models");
            return new RedTeamSettingsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamSettingsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamSettingsResponse fromJson(String json) {
        return Utils.parse(json, RedTeamSettingsResponse.class);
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
