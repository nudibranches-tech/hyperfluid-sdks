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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentStatusResponse {
    @JsonProperty("mail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentMailStatusDto> mail = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("phase")
    private String phase;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentStatusResponse() {}

    private AiAgentStatusResponse(Builder builder) {
        this.mail = builder.mail;
        this.message = builder.message;
        this.phase = builder.phase;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentStatusResponse}.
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
        builder.mail = mail;
        builder.message = message;
        builder.phase = phase;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code mail} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentMailStatusDto> mail() {
        return mail.asOptional();
    }

    /**
     * Human-readable detail for the current phase.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Operator-reported phase: Pending, Provisioning, AwaitingServiceAccount, AwaitingRuntime,
     * Running, Failed, Terminating.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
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
        AiAgentStatusResponse that = (AiAgentStatusResponse) o;
        return Objects.equals(mail, that.mail)
                && Objects.equals(message, that.message)
                && Objects.equals(phase, that.phase)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mail, message, phase, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentStatusResponse{"
                + "mail="
                + mail
                + ", message="
                + message
                + ", phase="
                + phase
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentStatusResponse}. */
    public static final class Builder {
        private JsonField<AiAgentMailStatusDto> mail = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String phase;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code mail} property.
         *
         * @param mail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mail(AiAgentMailStatusDto mail) {
            this.mail = JsonField.ofNullable(mail);
            return this;
        }

        /**
         * Human-readable detail for the current phase.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Operator-reported phase: Pending, Provisioning, AwaitingServiceAccount, AwaitingRuntime,
         * Running, Failed, Terminating.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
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
         * The {@code AiAgentStatusResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentStatusResponse build() {
            Utils.checkRequired(phase, "phase");
            return new AiAgentStatusResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentStatusResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentStatusResponse fromJson(String json) {
        return Utils.parse(json, AiAgentStatusResponse.class);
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
