// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AskAiAgentResponse {
    @JsonProperty("answer")
    private String answer;

    @JsonProperty("session_id")
    private UUID sessionId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AskAiAgentResponse() {}

    private AskAiAgentResponse(Builder builder) {
        this.answer = builder.answer;
        this.sessionId = builder.sessionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AskAiAgentResponse}.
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
        builder.answer = answer;
        builder.sessionId = sessionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The agent's answer, plain text.
     *
     * @return the value, never null
     */
    public String answer() {
        return Utils.required(answer, "answer");
    }

    /**
     * The conversation this answer belongs to — either the id the caller sent, or a freshly minted
     * one. Echoed so a client that did not supply one still ends up with a conversation it can
     * continue, and so the id format has a single authority rather than every caller inventing its
     * own.
     *
     * @return the value, never null
     */
    public UUID sessionId() {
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
        AskAiAgentResponse that = (AskAiAgentResponse) o;
        return Objects.equals(answer, that.answer)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(answer, sessionId, additionalProperties);
    }

    @Override
    public String toString() {
        return "AskAiAgentResponse{"
                + "answer="
                + answer
                + ", sessionId="
                + sessionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AskAiAgentResponse}. */
    public static final class Builder {
        private String answer;
        private UUID sessionId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The agent's answer, plain text.
         *
         * @param answer the value
         * @return this builder
         */
        public Builder answer(String answer) {
            this.answer = answer;
            return this;
        }

        /**
         * The conversation this answer belongs to — either the id the caller sent, or a freshly
         * minted one. Echoed so a client that did not supply one still ends up with a conversation
         * it can continue, and so the id format has a single authority rather than every caller
         * inventing its own.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(UUID sessionId) {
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
         * The {@code AskAiAgentResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AskAiAgentResponse build() {
            Utils.checkRequired(answer, "answer");
            Utils.checkRequired(sessionId, "session_id");
            return new AskAiAgentResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AskAiAgentResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AskAiAgentResponse fromJson(String json) {
        return Utils.parse(json, AskAiAgentResponse.class);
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
