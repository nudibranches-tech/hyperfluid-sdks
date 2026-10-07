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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AskAiAgentRequest {
    @JsonProperty("question")
    private String question;

    @JsonProperty("session_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> sessionId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AskAiAgentRequest() {}

    private AskAiAgentRequest(Builder builder) {
        this.question = builder.question;
        this.sessionId = builder.sessionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AskAiAgentRequest}.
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
        builder.question = question;
        builder.sessionId = sessionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Natural-language question for the agent.
     *
     * @return the value, never null
     */
    public String question() {
        return Utils.required(question, "question");
    }

    /**
     * Conversation this question belongs to, so the agent can answer with the history of the
     * exchange rather than treating every message as the first.
     *
     * <p>Omit it to start a new conversation — the response carries the id that was minted, and
     * sending it back on the next question continues the thread. Mail needs no equivalent: it
     * derives its conversation from the message headers.
     *
     * <p>This id IS the conversation's key: the same value comes back from <code>GET …/sessions
     * </code> and addresses the transcript and delete routes. Typed as a <code>Uuid</code> so a
     * value the read routes could not accept is rejected here rather than reaching the agent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> sessionId() {
        return sessionId.asOptional();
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
        AskAiAgentRequest that = (AskAiAgentRequest) o;
        return Objects.equals(question, that.question)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, sessionId, additionalProperties);
    }

    @Override
    public String toString() {
        return "AskAiAgentRequest{"
                + "question="
                + question
                + ", sessionId="
                + sessionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AskAiAgentRequest}. */
    public static final class Builder {
        private String question;
        private JsonField<UUID> sessionId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Natural-language question for the agent.
         *
         * @param question the value
         * @return this builder
         */
        public Builder question(String question) {
            this.question = question;
            return this;
        }

        /**
         * Conversation this question belongs to, so the agent can answer with the history of the
         * exchange rather than treating every message as the first.
         *
         * <p>Omit it to start a new conversation — the response carries the id that was minted, and
         * sending it back on the next question continues the thread. Mail needs no equivalent: it
         * derives its conversation from the message headers.
         *
         * <p>This id IS the conversation's key: the same value comes back from <code>GET …/sessions
         * </code> and addresses the transcript and delete routes. Typed as a <code>Uuid</code> so a
         * value the read routes could not accept is rejected here rather than reaching the agent.
         *
         * @param sessionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sessionId(UUID sessionId) {
            this.sessionId = JsonField.ofNullable(sessionId);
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
         * The {@code AskAiAgentRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AskAiAgentRequest build() {
            Utils.checkRequired(question, "question");
            return new AskAiAgentRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AskAiAgentRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AskAiAgentRequest fromJson(String json) {
        return Utils.parse(json, AskAiAgentRequest.class);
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
