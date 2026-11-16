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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentWidgetResponse {
    @JsonProperty("config")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentWidgetConfig> config = JsonField.missing();

    @JsonProperty("effective_max_question_length")
    private Integer effectiveMaxQuestionLength;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("ineligible_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ineligibleReason = JsonField.missing();

    @JsonProperty("phase")
    private AiAgentWidgetPhaseDto phase;

    @JsonProperty("script")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentWidgetScript> script = JsonField.missing();

    @JsonProperty("warnings")
    private List<String> warnings;

    @JsonProperty("widget_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> widgetId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentWidgetResponse() {}

    private AiAgentWidgetResponse(Builder builder) {
        this.config = builder.config;
        this.effectiveMaxQuestionLength = builder.effectiveMaxQuestionLength;
        this.enabled = builder.enabled;
        this.ineligibleReason = builder.ineligibleReason;
        this.phase = builder.phase;
        this.script = builder.script;
        this.warnings = Utils.copyList(builder.warnings);
        this.widgetId = builder.widgetId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentWidgetResponse}.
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
        builder.config = config;
        builder.effectiveMaxQuestionLength = effectiveMaxQuestionLength;
        builder.enabled = enabled;
        builder.ineligibleReason = ineligibleReason;
        builder.phase = phase;
        builder.script = script;
        builder.warnings = Utils.mutableList(warnings);
        builder.widgetId = widgetId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code config} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentWidgetConfig> config() {
        return config.asOptional();
    }

    /**
     * The question cap visitors get, with the default applied.
     *
     * @return the value, never null
     */
    public Integer effectiveMaxQuestionLength() {
        return Utils.required(effectiveMaxQuestionLength, "effective_max_question_length");
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * Why this agent cannot have a widget (a capability, no explicit tool list, general hfctl),
     * when it cannot: enabling is refused with this message.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ineligibleReason() {
        return ineligibleReason.asOptional();
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public AiAgentWidgetPhaseDto phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code script} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentWidgetScript> script() {
        return script.asOptional();
    }

    /**
     * What the owner should know before exposing this agent to anonymous visitors: what it can
     * read, its service account's rights, and a proxy configuration that makes every visitor share
     * one rate limit. Never blocks on its own.
     *
     * @return the value, never null
     */
    public List<String> warnings() {
        return Utils.required(warnings, "warnings");
    }

    /**
     * <code>wa_…</code>, the snippet's <code>data-agent</code>. Absent until the first enable.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> widgetId() {
        return widgetId.asOptional();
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
        AiAgentWidgetResponse that = (AiAgentWidgetResponse) o;
        return Objects.equals(config, that.config)
                && Objects.equals(effectiveMaxQuestionLength, that.effectiveMaxQuestionLength)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(ineligibleReason, that.ineligibleReason)
                && Objects.equals(phase, that.phase)
                && Objects.equals(script, that.script)
                && Objects.equals(warnings, that.warnings)
                && Objects.equals(widgetId, that.widgetId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config,
                effectiveMaxQuestionLength,
                enabled,
                ineligibleReason,
                phase,
                script,
                warnings,
                widgetId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentWidgetResponse{"
                + "config="
                + config
                + ", effectiveMaxQuestionLength="
                + effectiveMaxQuestionLength
                + ", enabled="
                + enabled
                + ", ineligibleReason="
                + ineligibleReason
                + ", phase="
                + phase
                + ", script="
                + script
                + ", warnings="
                + warnings
                + ", widgetId="
                + widgetId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentWidgetResponse}. */
    public static final class Builder {
        private JsonField<AiAgentWidgetConfig> config = JsonField.missing();
        private Integer effectiveMaxQuestionLength;
        private Boolean enabled;
        private JsonField<String> ineligibleReason = JsonField.missing();
        private AiAgentWidgetPhaseDto phase;
        private JsonField<AiAgentWidgetScript> script = JsonField.missing();
        private List<String> warnings;
        private JsonField<String> widgetId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code config} property.
         *
         * @param config the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder config(AiAgentWidgetConfig config) {
            this.config = JsonField.ofNullable(config);
            return this;
        }

        /**
         * The question cap visitors get, with the default applied.
         *
         * @param effectiveMaxQuestionLength the value
         * @return this builder
         */
        public Builder effectiveMaxQuestionLength(Integer effectiveMaxQuestionLength) {
            this.effectiveMaxQuestionLength = effectiveMaxQuestionLength;
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * Why this agent cannot have a widget (a capability, no explicit tool list, general hfctl),
         * when it cannot: enabling is refused with this message.
         *
         * @param ineligibleReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ineligibleReason(String ineligibleReason) {
            this.ineligibleReason = JsonField.ofNullable(ineligibleReason);
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(AiAgentWidgetPhaseDto phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code script} property.
         *
         * @param script the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder script(AiAgentWidgetScript script) {
            this.script = JsonField.ofNullable(script);
            return this;
        }

        /**
         * What the owner should know before exposing this agent to anonymous visitors: what it can
         * read, its service account's rights, and a proxy configuration that makes every visitor
         * share one rate limit. Never blocks on its own.
         *
         * @param warnings the value
         * @return this builder
         */
        public Builder warnings(List<String> warnings) {
            this.warnings = Utils.mutableList(warnings);
            return this;
        }

        /**
         * Adds an item to {@code warnings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWarningsItem(String item) {
            if (this.warnings == null) {
                this.warnings = new ArrayList<>();
            }
            this.warnings.add(item);
            return this;
        }

        /**
         * <code>wa_…</code>, the snippet's <code>data-agent</code>. Absent until the first enable.
         *
         * @param widgetId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder widgetId(String widgetId) {
            this.widgetId = JsonField.ofNullable(widgetId);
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
         * The {@code AiAgentWidgetResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentWidgetResponse build() {
            Utils.checkRequired(effectiveMaxQuestionLength, "effective_max_question_length");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(warnings, "warnings");
            return new AiAgentWidgetResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentWidgetResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentWidgetResponse fromJson(String json) {
        return Utils.parse(json, AiAgentWidgetResponse.class);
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
