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
public final class PostMessageRequest {
    @JsonProperty("agent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> agent = JsonField.missing();

    @JsonProperty("attachments")
    private List<MessageAttachment> attachments;

    @JsonProperty("content")
    private String content;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PostMessageRequest() {}

    private PostMessageRequest(Builder builder) {
        this.agent = builder.agent;
        this.attachments = Utils.copyList(builder.attachments);
        this.content = builder.content;
        this.model = builder.model;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PostMessageRequest}.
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
        builder.attachments = Utils.mutableList(attachments);
        builder.content = content;
        builder.model = model;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * opencode agent/mode to run this turn under (e.g. "build" or "plan"). Omitted → opencode uses
     * the session default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> agent() {
        return agent.asOptional();
    }

    /**
     * Images attached to the turn (pasted / dropped / picked in the composer). Each becomes a
     * <code>data:</code> URL <code>file</code> part next to the text part. <code>content</code> may
     * be empty when at least one attachment is present.
     *
     * @return the value, empty when unset
     */
    public Optional<List<MessageAttachment>> attachments() {
        return Optional.ofNullable(attachments);
    }

    /**
     * Raw user content; the BFF wraps it in the opencode message envelope.
     *
     * @return the value, never null
     */
    public String content() {
        return Utils.required(content, "content");
    }

    /**
     * Model to run this turn on, as "providerID/modelID" (e.g.
     * "openrouter/&lt;provider&gt;/&lt;model&gt;"). Split on the FIRST slash. Omitted → opencode
     * uses the workstation default model.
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
        PostMessageRequest that = (PostMessageRequest) o;
        return Objects.equals(agent, that.agent)
                && Objects.equals(attachments, that.attachments)
                && Objects.equals(content, that.content)
                && Objects.equals(model, that.model)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agent, attachments, content, model, additionalProperties);
    }

    @Override
    public String toString() {
        return "PostMessageRequest{"
                + "agent="
                + agent
                + ", attachments="
                + attachments
                + ", content="
                + content
                + ", model="
                + model
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PostMessageRequest}. */
    public static final class Builder {
        private JsonField<String> agent = JsonField.missing();
        private List<MessageAttachment> attachments;
        private String content;
        private JsonField<String> model = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * opencode agent/mode to run this turn under (e.g. "build" or "plan"). Omitted → opencode
         * uses the session default.
         *
         * @param agent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder agent(String agent) {
            this.agent = JsonField.ofNullable(agent);
            return this;
        }

        /**
         * Images attached to the turn (pasted / dropped / picked in the composer). Each becomes a
         * <code>data:</code> URL <code>file</code> part next to the text part. <code>content</code>
         * may be empty when at least one attachment is present.
         *
         * @param attachments the value
         * @return this builder
         */
        public Builder attachments(List<MessageAttachment> attachments) {
            this.attachments = Utils.mutableList(attachments);
            return this;
        }

        /**
         * Adds an item to {@code attachments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAttachmentsItem(MessageAttachment item) {
            if (this.attachments == null) {
                this.attachments = new ArrayList<>();
            }
            this.attachments.add(item);
            return this;
        }

        /**
         * Raw user content; the BFF wraps it in the opencode message envelope.
         *
         * @param content the value
         * @return this builder
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * Model to run this turn on, as "providerID/modelID" (e.g.
         * "openrouter/&lt;provider&gt;/&lt;model&gt;"). Split on the FIRST slash. Omitted →
         * opencode uses the workstation default model.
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
         * The {@code PostMessageRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PostMessageRequest build() {
            Utils.checkRequired(content, "content");
            return new PostMessageRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PostMessageRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PostMessageRequest fromJson(String json) {
        return Utils.parse(json, PostMessageRequest.class);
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
