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
 * One opencode question request that is CURRENTLY pending (awaiting the user's answers), normalized
 * like <code>PendingPermission</code>. The list endpoint returns ALL pending requests across ALL
 * sessions of the workstation so the browser can reconcile prompts it never saw on the socket.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PendingQuestion {
    @JsonProperty("call_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> callId = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("message_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> messageId = JsonField.missing();

    @JsonProperty("questions")
    private List<QuestionInfo> questions;

    @JsonProperty("session_id")
    private String sessionId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PendingQuestion() {}

    private PendingQuestion(Builder builder) {
        this.callId = builder.callId;
        this.id = builder.id;
        this.messageId = builder.messageId;
        this.questions = Utils.copyList(builder.questions);
        this.sessionId = builder.sessionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PendingQuestion}.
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
        builder.callId = callId;
        builder.id = id;
        builder.messageId = messageId;
        builder.questions = Utils.mutableList(questions);
        builder.sessionId = sessionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The asking tool call's id (<code>call_...</code>); matches the message part's <code>call_id
     * </code> so the UI can render the prompt inline in the thread.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> callId() {
        return callId.asOptional();
    }

    /**
     * Opencode question request id (<code>que_...</code>); reply via the <code>
     * .../questions/{rid}/reply</code> route.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Message the asking <code>question</code> tool call belongs to (<code>msg_...</code>), when
     * opencode linked the request to a tool call.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> messageId() {
        return messageId.asOptional();
    }

    /**
     * The questions to put to the user, in order.
     *
     * @return the value, never null
     */
    public List<QuestionInfo> questions() {
        return Utils.required(questions, "questions");
    }

    /**
     * Opencode session id (<code>ses_...</code>) the request belongs to.
     *
     * @return the value, never null
     */
    public String sessionId() {
        return Utils.required(sessionId, "session_id");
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
        PendingQuestion that = (PendingQuestion) o;
        return Objects.equals(callId, that.callId)
                && Objects.equals(id, that.id)
                && Objects.equals(messageId, that.messageId)
                && Objects.equals(questions, that.questions)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(callId, id, messageId, questions, sessionId, additionalProperties);
    }

    @Override
    public String toString() {
        return "PendingQuestion{"
                + "callId="
                + callId
                + ", id="
                + id
                + ", messageId="
                + messageId
                + ", questions="
                + questions
                + ", sessionId="
                + sessionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PendingQuestion}. */
    public static final class Builder {
        private JsonField<String> callId = JsonField.missing();
        private String id;
        private JsonField<String> messageId = JsonField.missing();
        private List<QuestionInfo> questions;
        private String sessionId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The asking tool call's id (<code>call_...</code>); matches the message part's <code>
         * call_id</code> so the UI can render the prompt inline in the thread.
         *
         * @param callId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder callId(String callId) {
            this.callId = JsonField.ofNullable(callId);
            return this;
        }

        /**
         * Opencode question request id (<code>que_...</code>); reply via the <code>
         * .../questions/{rid}/reply</code> route.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Message the asking <code>question</code> tool call belongs to (<code>msg_...</code>),
         * when opencode linked the request to a tool call.
         *
         * @param messageId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder messageId(String messageId) {
            this.messageId = JsonField.ofNullable(messageId);
            return this;
        }

        /**
         * The questions to put to the user, in order.
         *
         * @param questions the value
         * @return this builder
         */
        public Builder questions(List<QuestionInfo> questions) {
            this.questions = Utils.mutableList(questions);
            return this;
        }

        /**
         * Adds an item to {@code questions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addQuestionsItem(QuestionInfo item) {
            if (this.questions == null) {
                this.questions = new ArrayList<>();
            }
            this.questions.add(item);
            return this;
        }

        /**
         * Opencode session id (<code>ses_...</code>) the request belongs to.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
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
         * The {@code PendingQuestion}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PendingQuestion build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(questions, "questions");
            Utils.checkRequired(sessionId, "session_id");
            return new PendingQuestion(this);
        }
    }

    /**
     * Parse {@code json} as {@code PendingQuestion}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PendingQuestion fromJson(String json) {
        return Utils.parse(json, PendingQuestion.class);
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
