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
public final class CodeSendMessageRequest {
    @JsonProperty("agent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> agent = JsonField.missing();

    @JsonProperty("attachments")
    private List<AttachmentRef> attachments;

    @JsonProperty("command")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> command = JsonField.missing();

    @JsonProperty("content")
    private String content;

    @JsonProperty("effort")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> effort = JsonField.missing();

    @JsonProperty("handed_back")
    private Boolean handedBack;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeSendMessageRequest() {}

    private CodeSendMessageRequest(Builder builder) {
        this.agent = builder.agent;
        this.attachments = Utils.copyList(builder.attachments);
        this.command = builder.command;
        this.content = builder.content;
        this.effort = builder.effort;
        this.handedBack = builder.handedBack;
        this.model = builder.model;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeSendMessageRequest}.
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
        builder.command = command;
        builder.content = content;
        builder.effort = effort;
        builder.handedBack = handedBack;
        builder.model = model;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code agent} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> agent() {
        return agent.asOptional();
    }

    /**
     * Files of any type already uploaded to the session's sandbox (see <code>code_upload_attachment
     * </code>), at most 8, 25 MiB each and 50 MiB together. A file the turn's model reads natively
     * (an image to an image model) is read back and sent to it; any other stays where it is, and
     * the prompt names its path.
     *
     * @return the value, empty when unset
     */
    public Optional<List<AttachmentRef>> attachments() {
        return Optional.ofNullable(attachments);
    }

    /**
     * A <code>command</code>-kind slash command to run with <code>content</code> as arguments.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> command() {
        return command.asOptional();
    }

    /**
     * The prompt, or the arguments of <code>command</code>. May be empty when attachments are
     * present.
     *
     * @return the value, empty when unset
     */
    public Optional<String> content() {
        return Optional.ofNullable(content);
    }

    /**
     * The {@code effort} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> effort() {
        return effort.asOptional();
    }

    /**
     * The composer sends again a message Stop handed back to it. Sent to an idle agent, it goes
     * before the messages still waiting in the queue.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> handedBack() {
        return Optional.ofNullable(handedBack);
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
        CodeSendMessageRequest that = (CodeSendMessageRequest) o;
        return Objects.equals(agent, that.agent)
                && Objects.equals(attachments, that.attachments)
                && Objects.equals(command, that.command)
                && Objects.equals(content, that.content)
                && Objects.equals(effort, that.effort)
                && Objects.equals(handedBack, that.handedBack)
                && Objects.equals(model, that.model)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agent,
                attachments,
                command,
                content,
                effort,
                handedBack,
                model,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeSendMessageRequest{"
                + "agent="
                + agent
                + ", attachments="
                + attachments
                + ", command="
                + command
                + ", content="
                + content
                + ", effort="
                + effort
                + ", handedBack="
                + handedBack
                + ", model="
                + model
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeSendMessageRequest}. */
    public static final class Builder {
        private JsonField<String> agent = JsonField.missing();
        private List<AttachmentRef> attachments;
        private JsonField<String> command = JsonField.missing();
        private String content;
        private JsonField<String> effort = JsonField.missing();
        private Boolean handedBack;
        private JsonField<String> model = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code agent} property.
         *
         * @param agent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder agent(String agent) {
            this.agent = JsonField.ofNullable(agent);
            return this;
        }

        /**
         * Files of any type already uploaded to the session's sandbox (see <code>
         * code_upload_attachment</code>), at most 8, 25 MiB each and 50 MiB together. A file the
         * turn's model reads natively (an image to an image model) is read back and sent to it; any
         * other stays where it is, and the prompt names its path.
         *
         * @param attachments the value
         * @return this builder
         */
        public Builder attachments(List<AttachmentRef> attachments) {
            this.attachments = Utils.mutableList(attachments);
            return this;
        }

        /**
         * Adds an item to {@code attachments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAttachmentsItem(AttachmentRef item) {
            if (this.attachments == null) {
                this.attachments = new ArrayList<>();
            }
            this.attachments.add(item);
            return this;
        }

        /**
         * A <code>command</code>-kind slash command to run with <code>content</code> as arguments.
         *
         * @param command the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder command(String command) {
            this.command = JsonField.ofNullable(command);
            return this;
        }

        /**
         * The prompt, or the arguments of <code>command</code>. May be empty when attachments are
         * present.
         *
         * @param content the value
         * @return this builder
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * The {@code effort} property.
         *
         * @param effort the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effort(String effort) {
            this.effort = JsonField.ofNullable(effort);
            return this;
        }

        /**
         * The composer sends again a message Stop handed back to it. Sent to an idle agent, it goes
         * before the messages still waiting in the queue.
         *
         * @param handedBack the value
         * @return this builder
         */
        public Builder handedBack(Boolean handedBack) {
            this.handedBack = handedBack;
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
         * The {@code CodeSendMessageRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeSendMessageRequest build() {
            return new CodeSendMessageRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeSendMessageRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeSendMessageRequest fromJson(String json) {
        return Utils.parse(json, CodeSendMessageRequest.class);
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
