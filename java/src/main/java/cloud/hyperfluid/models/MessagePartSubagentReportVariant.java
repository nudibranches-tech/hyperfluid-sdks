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
 * What a sub-agent reported back at the end of a round of work.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MessagePartSubagentReportVariant {
    @JsonProperty("agent")
    private String agent;

    @JsonProperty("description")
    private String description;

    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("kind")
    private String kind = "subagent_report";

    @JsonProperty("status")
    private String status;

    @JsonProperty("subagent_id")
    private String subagentId;

    @JsonProperty("text")
    private String text;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MessagePartSubagentReportVariant() {}

    private MessagePartSubagentReportVariant(Builder builder) {
        this.agent = builder.agent;
        this.description = builder.description;
        this.durationMs = builder.durationMs;
        this.id = builder.id;
        this.kind = builder.kind;
        this.status = builder.status;
        this.subagentId = builder.subagentId;
        this.text = builder.text;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MessagePartSubagentReportVariant}.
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
        builder.agent = agent;
        builder.description = description;
        builder.durationMs = durationMs;
        builder.id = id;
        builder.kind = kind;
        builder.status = status;
        builder.subagentId = subagentId;
        builder.text = text;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The agent that ran, e.g. <code>Explore</code>.
     *
     * @return the value, never null
     */
    public String agent() {
        return Utils.required(agent, "agent");
    }

    /**
     * The few words the task was given.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * How long it took since it was asked, in milliseconds.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationMs() {
        return durationMs.asOptional();
    }

    /**
     * Id of the engine's message.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * completed | error | cancelled
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * The agent session it worked in.
     *
     * @return the value, never null
     */
    public String subagentId() {
        return Utils.required(subagentId, "subagent_id");
    }

    /**
     * Its answer (markdown) or why it failed; empty when it said nothing.
     *
     * @return the value, never null
     */
    public String text() {
        return Utils.required(text, "text");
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
        MessagePartSubagentReportVariant that = (MessagePartSubagentReportVariant) o;
        return Objects.equals(agent, that.agent)
                && Objects.equals(description, that.description)
                && Objects.equals(durationMs, that.durationMs)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(status, that.status)
                && Objects.equals(subagentId, that.subagentId)
                && Objects.equals(text, that.text)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agent,
                description,
                durationMs,
                id,
                kind,
                status,
                subagentId,
                text,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "MessagePartSubagentReportVariant{"
                + "agent="
                + agent
                + ", description="
                + description
                + ", durationMs="
                + durationMs
                + ", id="
                + id
                + ", kind="
                + kind
                + ", status="
                + status
                + ", subagentId="
                + subagentId
                + ", text="
                + text
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MessagePartSubagentReportVariant}. */
    public static final class Builder {
        private String agent;
        private String description;
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<String> id = JsonField.missing();
        private String kind = "subagent_report";
        private String status;
        private String subagentId;
        private String text;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The agent that ran, e.g. <code>Explore</code>.
         *
         * @param agent the value
         * @return this builder
         */
        public Builder agent(String agent) {
            this.agent = agent;
            return this;
        }

        /**
         * The few words the task was given.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * How long it took since it was asked, in milliseconds.
         *
         * @param durationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = JsonField.ofNullable(durationMs);
            return this;
        }

        /**
         * Id of the engine's message.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * completed | error | cancelled
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * The agent session it worked in.
         *
         * @param subagentId the value
         * @return this builder
         */
        public Builder subagentId(String subagentId) {
            this.subagentId = subagentId;
            return this;
        }

        /**
         * Its answer (markdown) or why it failed; empty when it said nothing.
         *
         * @param text the value
         * @return this builder
         */
        public Builder text(String text) {
            this.text = text;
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
         * The {@code MessagePartSubagentReportVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MessagePartSubagentReportVariant build() {
            Utils.checkRequired(agent, "agent");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(subagentId, "subagent_id");
            Utils.checkRequired(text, "text");
            return new MessagePartSubagentReportVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code MessagePartSubagentReportVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MessagePartSubagentReportVariant fromJson(String json) {
        return Utils.parse(json, MessagePartSubagentReportVariant.class);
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
