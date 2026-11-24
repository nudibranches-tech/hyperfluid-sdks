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
 * Audit payload for a change of an environment's Red Team settings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamSettingsChangedLog {
    @JsonProperty("default_model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> defaultModel = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamSettingsChangedLog() {}

    private RedTeamSettingsChangedLog(Builder builder) {
        this.defaultModel = builder.defaultModel;
        this.harborId = builder.harborId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamSettingsChangedLog}.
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
        builder.harborId = harborId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The environment's audit model after the change; absent: the platform default applies again.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> defaultModel() {
        return defaultModel.asOptional();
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
        RedTeamSettingsChangedLog that = (RedTeamSettingsChangedLog) o;
        return Objects.equals(defaultModel, that.defaultModel)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(defaultModel, harborId, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamSettingsChangedLog{"
                + "defaultModel="
                + defaultModel
                + ", harborId="
                + harborId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamSettingsChangedLog}. */
    public static final class Builder {
        private JsonField<String> defaultModel = JsonField.missing();
        private UUID harborId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The environment's audit model after the change; absent: the platform default applies
         * again.
         *
         * @param defaultModel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultModel(String defaultModel) {
            this.defaultModel = JsonField.ofNullable(defaultModel);
            return this;
        }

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
         * The {@code RedTeamSettingsChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamSettingsChangedLog build() {
            Utils.checkRequired(harborId, "harbor_id");
            return new RedTeamSettingsChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamSettingsChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamSettingsChangedLog fromJson(String json) {
        return Utils.parse(json, RedTeamSettingsChangedLog.class);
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
