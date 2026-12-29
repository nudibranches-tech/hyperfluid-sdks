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

/**
 * A chat message in the stable shape the React panel renders. <code>content</code> stays for a
 * quick text-only render; <code>parts</code> carries the full ordered agentic stream.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NormalizedMessage {
    @JsonProperty("completed")
    private Boolean completed;

    @JsonProperty("completed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> completedAt = JsonField.missing();

    @JsonProperty("content")
    private String content;

    @JsonProperty("cost")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> cost = JsonField.missing();

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("interrupted")
    private Boolean interrupted;

    @JsonProperty("parts")
    private List<MessagePart> parts;

    @JsonProperty("retry")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MessageRetry> retry = JsonField.missing();

    @JsonProperty("role")
    private MessageRole role;

    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tokens = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NormalizedMessage() {}

    private NormalizedMessage(Builder builder) {
        this.completed = builder.completed;
        this.completedAt = builder.completedAt;
        this.content = builder.content;
        this.cost = builder.cost;
        this.createdAt = builder.createdAt;
        this.error = builder.error;
        this.id = builder.id;
        this.interrupted = builder.interrupted;
        this.parts = Utils.copyList(builder.parts);
        this.retry = builder.retry;
        this.role = builder.role;
        this.sessionId = builder.sessionId;
        this.tokens = builder.tokens;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NormalizedMessage}.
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
        builder.completed = completed;
        builder.completedAt = completedAt;
        builder.content = content;
        builder.cost = cost;
        builder.createdAt = createdAt;
        builder.error = error;
        builder.id = id;
        builder.interrupted = interrupted;
        builder.parts = Utils.mutableList(parts);
        builder.retry = retry;
        builder.role = role;
        builder.sessionId = sessionId;
        builder.tokens = tokens;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether opencode marked the message finished (<code>info.time.completed</code>). <code>false
     * </code> on the assistant message of a turn still streaming — the UI uses this to decide which
     * message hosts the live thinking indicator, so a follow-up send can't briefly animate the
     * PREVIOUS turn's message.
     *
     * @return the value, never null
     */
    public Boolean completed() {
        return Utils.required(completed, "completed");
    }

    /**
     * ISO-8601 time the message was finished, once it is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> completedAt() {
        return completedAt.asOptional();
    }

    /**
     * Concatenated text of every <code>text</code> part, in order.
     *
     * @return the value, never null
     */
    public String content() {
        return Utils.required(content, "content");
    }

    /**
     * Cost in USD for the turn, if reported.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> cost() {
        return cost.asOptional();
    }

    /**
     * ISO-8601 timestamp derived from opencode's <code>info.time.created</code> (epoch ms).
     *
     * @return the value, never null
     */
    public String createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * Human-readable failure of the turn, when opencode aborted it (<code>info.error</code>, e.g. a
     * provider rejecting the API key). The UI renders it as an error callout in the assistant
     * bubble — without this, a failed turn shows as an EMPTY assistant message and looks like a
     * mystery instead of an actionable error.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * Opencode message id (<code>msg_...</code>).
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The user stopped the turn while this message was written.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> interrupted() {
        return Optional.ofNullable(interrupted);
    }

    /**
     * Ordered agentic parts: prose, reasoning, tool calls, patches.
     *
     * @return the value, never null
     */
    public List<MessagePart> parts() {
        return Utils.required(parts, "parts");
    }

    /**
     * The {@code retry} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MessageRetry> retry() {
        return retry.asOptional();
    }

    /**
     * The {@code role} property.
     *
     * @return the value, never null
     */
    public MessageRole role() {
        return Utils.required(role, "role");
    }

    /**
     * The {@code session_id} property.
     *
     * @return the value, never null
     */
    public String sessionId() {
        return Utils.required(sessionId, "session_id");
    }

    /**
     * Total tokens for the turn, if opencode reported a step-finish.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tokens() {
        return tokens.asOptional();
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
        NormalizedMessage that = (NormalizedMessage) o;
        return Objects.equals(completed, that.completed)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(content, that.content)
                && Objects.equals(cost, that.cost)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(error, that.error)
                && Objects.equals(id, that.id)
                && Objects.equals(interrupted, that.interrupted)
                && Objects.equals(parts, that.parts)
                && Objects.equals(retry, that.retry)
                && Objects.equals(role, that.role)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(tokens, that.tokens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                completed,
                completedAt,
                content,
                cost,
                createdAt,
                error,
                id,
                interrupted,
                parts,
                retry,
                role,
                sessionId,
                tokens,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NormalizedMessage{"
                + "completed="
                + completed
                + ", completedAt="
                + completedAt
                + ", content="
                + content
                + ", cost="
                + cost
                + ", createdAt="
                + createdAt
                + ", error="
                + error
                + ", id="
                + id
                + ", interrupted="
                + interrupted
                + ", parts="
                + parts
                + ", retry="
                + retry
                + ", role="
                + role
                + ", sessionId="
                + sessionId
                + ", tokens="
                + tokens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NormalizedMessage}. */
    public static final class Builder {
        private Boolean completed;
        private JsonField<String> completedAt = JsonField.missing();
        private String content;
        private JsonField<Double> cost = JsonField.missing();
        private String createdAt;
        private JsonField<String> error = JsonField.missing();
        private String id;
        private Boolean interrupted;
        private List<MessagePart> parts;
        private JsonField<MessageRetry> retry = JsonField.missing();
        private MessageRole role;
        private String sessionId;
        private JsonField<Integer> tokens = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether opencode marked the message finished (<code>info.time.completed</code>). <code>
         * false</code> on the assistant message of a turn still streaming — the UI uses this to
         * decide which message hosts the live thinking indicator, so a follow-up send can't briefly
         * animate the PREVIOUS turn's message.
         *
         * @param completed the value
         * @return this builder
         */
        public Builder completed(Boolean completed) {
            this.completed = completed;
            return this;
        }

        /**
         * ISO-8601 time the message was finished, once it is.
         *
         * @param completedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder completedAt(String completedAt) {
            this.completedAt = JsonField.ofNullable(completedAt);
            return this;
        }

        /**
         * Concatenated text of every <code>text</code> part, in order.
         *
         * @param content the value
         * @return this builder
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * Cost in USD for the turn, if reported.
         *
         * @param cost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cost(Double cost) {
            this.cost = JsonField.ofNullable(cost);
            return this;
        }

        /**
         * ISO-8601 timestamp derived from opencode's <code>info.time.created</code> (epoch ms).
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * Human-readable failure of the turn, when opencode aborted it (<code>info.error</code>,
         * e.g. a provider rejecting the API key). The UI renders it as an error callout in the
         * assistant bubble — without this, a failed turn shows as an EMPTY assistant message and
         * looks like a mystery instead of an actionable error.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * Opencode message id (<code>msg_...</code>).
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The user stopped the turn while this message was written.
         *
         * @param interrupted the value
         * @return this builder
         */
        public Builder interrupted(Boolean interrupted) {
            this.interrupted = interrupted;
            return this;
        }

        /**
         * Ordered agentic parts: prose, reasoning, tool calls, patches.
         *
         * @param parts the value
         * @return this builder
         */
        public Builder parts(List<MessagePart> parts) {
            this.parts = Utils.mutableList(parts);
            return this;
        }

        /**
         * Adds an item to {@code parts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartsItem(MessagePart item) {
            if (this.parts == null) {
                this.parts = new ArrayList<>();
            }
            this.parts.add(item);
            return this;
        }

        /**
         * The {@code retry} property.
         *
         * @param retry the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder retry(MessageRetry retry) {
            this.retry = JsonField.ofNullable(retry);
            return this;
        }

        /**
         * The {@code role} property.
         *
         * @param role the value
         * @return this builder
         */
        public Builder role(MessageRole role) {
            this.role = role;
            return this;
        }

        /**
         * The {@code session_id} property.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * Total tokens for the turn, if opencode reported a step-finish.
         *
         * @param tokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokens(Integer tokens) {
            this.tokens = JsonField.ofNullable(tokens);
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
         * The {@code NormalizedMessage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NormalizedMessage build() {
            Utils.checkRequired(completed, "completed");
            Utils.checkRequired(content, "content");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(parts, "parts");
            Utils.checkRequired(role, "role");
            Utils.checkRequired(sessionId, "session_id");
            return new NormalizedMessage(this);
        }
    }

    /**
     * Parse {@code json} as {@code NormalizedMessage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NormalizedMessage fromJson(String json) {
        return Utils.parse(json, NormalizedMessage.class);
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
