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
 * Mail runtime state (PRD-006 FR7): mode, resolved address, and — managed mode only — a
 * phase/message mirroring the owned <code>MailAccount</code>. Read-only, sourced verbatim from
 * <code>AiAgent.status.mail</code> (the console never talks to Stalwart, ADR-0027 §2).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentMailStatusDto {
    @JsonProperty("address")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> address = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("mode")
    private AiAgentMailModeDto mode;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentMailboxPhaseDto> phase = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentMailStatusDto() {}

    private AiAgentMailStatusDto(Builder builder) {
        this.address = builder.address;
        this.message = builder.message;
        this.mode = builder.mode;
        this.phase = builder.phase;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentMailStatusDto}.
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
        builder.address = address;
        builder.message = message;
        builder.mode = mode;
        builder.phase = phase;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The address the agent is reachable at. <code>None</code> in managed mode until the mailbox is
     * provisioned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> address() {
        return address.asOptional();
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public AiAgentMailModeDto mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentMailboxPhaseDto> phase() {
        return phase.asOptional();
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
        AiAgentMailStatusDto that = (AiAgentMailStatusDto) o;
        return Objects.equals(address, that.address)
                && Objects.equals(message, that.message)
                && Objects.equals(mode, that.mode)
                && Objects.equals(phase, that.phase)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(address, message, mode, phase, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentMailStatusDto{"
                + "address="
                + address
                + ", message="
                + message
                + ", mode="
                + mode
                + ", phase="
                + phase
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentMailStatusDto}. */
    public static final class Builder {
        private JsonField<String> address = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private AiAgentMailModeDto mode;
        private JsonField<AiAgentMailboxPhaseDto> phase = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The address the agent is reachable at. <code>None</code> in managed mode until the
         * mailbox is provisioned.
         *
         * @param address the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder address(String address) {
            this.address = JsonField.ofNullable(address);
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(AiAgentMailModeDto mode) {
            this.mode = mode;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(AiAgentMailboxPhaseDto phase) {
            this.phase = JsonField.ofNullable(phase);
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
         * The {@code AiAgentMailStatusDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentMailStatusDto build() {
            Utils.checkRequired(mode, "mode");
            return new AiAgentMailStatusDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentMailStatusDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentMailStatusDto fromJson(String json) {
        return Utils.parse(json, AiAgentMailStatusDto.class);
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
