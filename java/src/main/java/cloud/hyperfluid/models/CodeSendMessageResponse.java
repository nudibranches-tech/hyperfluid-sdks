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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeSendMessageResponse {
    @JsonProperty("queued")
    private Boolean queued;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeSendMessageResponse() {}

    private CodeSendMessageResponse(Builder builder) {
        this.queued = builder.queued;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeSendMessageResponse}.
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
        builder.queued = queued;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The message is pending in the session's queue, not in the transcript yet: the agent is
     * running a turn and reads it at its next step, or it waits for the end of the turn (a slash
     * command, a change of model or agent) or for the sandbox (asleep or starting; the request also
     * woke it).
     *
     * @return the value, never null
     */
    public Boolean queued() {
        return Utils.required(queued, "queued");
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
        CodeSendMessageResponse that = (CodeSendMessageResponse) o;
        return Objects.equals(queued, that.queued)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(queued, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeSendMessageResponse{"
                + "queued="
                + queued
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeSendMessageResponse}. */
    public static final class Builder {
        private Boolean queued;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The message is pending in the session's queue, not in the transcript yet: the agent is
         * running a turn and reads it at its next step, or it waits for the end of the turn (a
         * slash command, a change of model or agent) or for the sandbox (asleep or starting; the
         * request also woke it).
         *
         * @param queued the value
         * @return this builder
         */
        public Builder queued(Boolean queued) {
            this.queued = queued;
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
         * The {@code CodeSendMessageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeSendMessageResponse build() {
            Utils.checkRequired(queued, "queued");
            return new CodeSendMessageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeSendMessageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeSendMessageResponse fromJson(String json) {
        return Utils.parse(json, CodeSendMessageResponse.class);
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
