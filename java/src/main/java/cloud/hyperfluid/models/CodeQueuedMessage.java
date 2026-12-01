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
import java.util.UUID;

/**
 * A message pending in the session's queue: waiting to be sent, or held by the agent, which reads
 * it at its next step.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeQueuedMessage {
    @JsonProperty("agent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> agent = JsonField.missing();

    @JsonProperty("attachments")
    private List<CodeQueuedAttachment> attachments;

    @JsonProperty("author")
    private CodeMessageAuthor author;

    @JsonProperty("can_steer")
    private Boolean canSteer;

    @JsonProperty("command")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> command = JsonField.missing();

    @JsonProperty("content")
    private String content;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("effort")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> effort = JsonField.missing();

    @JsonProperty("failed")
    private Boolean failed;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("last_error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastError = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("steered")
    private Boolean steered;

    @JsonProperty("wait")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeQueueWait> wait_ = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeQueuedMessage() {}

    private CodeQueuedMessage(Builder builder) {
        this.agent = builder.agent;
        this.attachments = Utils.copyList(builder.attachments);
        this.author = builder.author;
        this.canSteer = builder.canSteer;
        this.command = builder.command;
        this.content = builder.content;
        this.createdAt = builder.createdAt;
        this.effort = builder.effort;
        this.failed = builder.failed;
        this.id = builder.id;
        this.lastError = builder.lastError;
        this.model = builder.model;
        this.steered = builder.steered;
        this.wait_ = builder.wait_;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeQueuedMessage}.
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
        builder.author = author;
        builder.canSteer = canSteer;
        builder.command = command;
        builder.content = content;
        builder.createdAt = createdAt;
        builder.effort = effort;
        builder.failed = failed;
        builder.id = id;
        builder.lastError = lastError;
        builder.model = model;
        builder.steered = steered;
        builder.wait_ = wait_;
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
     * The {@code attachments} property.
     *
     * @return the value, never null
     */
    public List<CodeQueuedAttachment> attachments() {
        return Utils.required(attachments, "attachments");
    }

    /**
     * The {@code author} property.
     *
     * @return the value, never null
     */
    public CodeMessageAuthor author() {
        return Utils.required(author, "author");
    }

    /**
     * "Send now" can join it to the running turn.
     *
     * @return the value, never null
     */
    public Boolean canSteer() {
        return Utils.required(canSteer, "can_steer");
    }

    /**
     * A slash command that runs with <code>content</code> as arguments.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> command() {
        return command.asOptional();
    }

    /**
     * The text as it will be sent, line comments included.
     *
     * @return the value, never null
     */
    public String content() {
        return Utils.required(content, "content");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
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
     * Refused or out of delivery attempts: it will not be sent, and can only be deleted.
     *
     * @return the value, never null
     */
    public Boolean failed() {
        return Utils.required(failed, "failed");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code last_error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastError() {
        return lastError.asOptional();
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
     * The agent holds it and reads it at its next step: it then moves to the transcript. It can no
     * longer be edited, deleted or reordered.
     *
     * @return the value, never null
     */
    public Boolean steered() {
        return Utils.required(steered, "steered");
    }

    /**
     * The {@code wait} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeQueueWait> wait_() {
        return wait_.asOptional();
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
        CodeQueuedMessage that = (CodeQueuedMessage) o;
        return Objects.equals(agent, that.agent)
                && Objects.equals(attachments, that.attachments)
                && Objects.equals(author, that.author)
                && Objects.equals(canSteer, that.canSteer)
                && Objects.equals(command, that.command)
                && Objects.equals(content, that.content)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(effort, that.effort)
                && Objects.equals(failed, that.failed)
                && Objects.equals(id, that.id)
                && Objects.equals(lastError, that.lastError)
                && Objects.equals(model, that.model)
                && Objects.equals(steered, that.steered)
                && Objects.equals(wait_, that.wait_)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agent,
                attachments,
                author,
                canSteer,
                command,
                content,
                createdAt,
                effort,
                failed,
                id,
                lastError,
                model,
                steered,
                wait_,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeQueuedMessage{"
                + "agent="
                + agent
                + ", attachments="
                + attachments
                + ", author="
                + author
                + ", canSteer="
                + canSteer
                + ", command="
                + command
                + ", content="
                + content
                + ", createdAt="
                + createdAt
                + ", effort="
                + effort
                + ", failed="
                + failed
                + ", id="
                + id
                + ", lastError="
                + lastError
                + ", model="
                + model
                + ", steered="
                + steered
                + ", wait_="
                + wait_
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeQueuedMessage}. */
    public static final class Builder {
        private JsonField<String> agent = JsonField.missing();
        private List<CodeQueuedAttachment> attachments;
        private CodeMessageAuthor author;
        private Boolean canSteer;
        private JsonField<String> command = JsonField.missing();
        private String content;
        private OffsetDateTime createdAt;
        private JsonField<String> effort = JsonField.missing();
        private Boolean failed;
        private UUID id;
        private JsonField<String> lastError = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private Boolean steered;
        private JsonField<CodeQueueWait> wait_ = JsonField.missing();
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
         * The {@code attachments} property.
         *
         * @param attachments the value
         * @return this builder
         */
        public Builder attachments(List<CodeQueuedAttachment> attachments) {
            this.attachments = Utils.mutableList(attachments);
            return this;
        }

        /**
         * Adds an item to {@code attachments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAttachmentsItem(CodeQueuedAttachment item) {
            if (this.attachments == null) {
                this.attachments = new ArrayList<>();
            }
            this.attachments.add(item);
            return this;
        }

        /**
         * The {@code author} property.
         *
         * @param author the value
         * @return this builder
         */
        public Builder author(CodeMessageAuthor author) {
            this.author = author;
            return this;
        }

        /**
         * "Send now" can join it to the running turn.
         *
         * @param canSteer the value
         * @return this builder
         */
        public Builder canSteer(Boolean canSteer) {
            this.canSteer = canSteer;
            return this;
        }

        /**
         * A slash command that runs with <code>content</code> as arguments.
         *
         * @param command the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder command(String command) {
            this.command = JsonField.ofNullable(command);
            return this;
        }

        /**
         * The text as it will be sent, line comments included.
         *
         * @param content the value
         * @return this builder
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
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
         * Refused or out of delivery attempts: it will not be sent, and can only be deleted.
         *
         * @param failed the value
         * @return this builder
         */
        public Builder failed(Boolean failed) {
            this.failed = failed;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code last_error} property.
         *
         * @param lastError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastError(String lastError) {
            this.lastError = JsonField.ofNullable(lastError);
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
         * The agent holds it and reads it at its next step: it then moves to the transcript. It can
         * no longer be edited, deleted or reordered.
         *
         * @param steered the value
         * @return this builder
         */
        public Builder steered(Boolean steered) {
            this.steered = steered;
            return this;
        }

        /**
         * The {@code wait} property.
         *
         * @param wait_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder wait_(CodeQueueWait wait_) {
            this.wait_ = JsonField.ofNullable(wait_);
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
         * The {@code CodeQueuedMessage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeQueuedMessage build() {
            Utils.checkRequired(attachments, "attachments");
            Utils.checkRequired(author, "author");
            Utils.checkRequired(canSteer, "can_steer");
            Utils.checkRequired(content, "content");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(failed, "failed");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(steered, "steered");
            return new CodeQueuedMessage(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeQueuedMessage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeQueuedMessage fromJson(String json) {
        return Utils.parse(json, CodeQueuedMessage.class);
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
