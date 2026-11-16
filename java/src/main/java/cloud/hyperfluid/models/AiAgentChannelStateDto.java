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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One channel's state: <code>configured</code> is the block present AND its interface listed; the
 * rest is <code>status.channels.&lt;channel&gt;</code> as the operator stored it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentChannelStateDto {
    @JsonProperty("configured")
    private Boolean configured;

    @JsonProperty("device_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> deviceId = JsonField.missing();

    @JsonProperty("identity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> identity = JsonField.missing();

    @JsonProperty("last_event_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastEventAt = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentChannelPhaseDto> phase = JsonField.missing();

    @JsonProperty("settled")
    private Boolean settled;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentChannelStateDto() {}

    private AiAgentChannelStateDto(Builder builder) {
        this.configured = builder.configured;
        this.deviceId = builder.deviceId;
        this.identity = builder.identity;
        this.lastEventAt = builder.lastEventAt;
        this.message = builder.message;
        this.phase = builder.phase;
        this.settled = builder.settled;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentChannelStateDto}.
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
        builder.configured = configured;
        builder.deviceId = deviceId;
        builder.identity = identity;
        builder.lastEventAt = lastEventAt;
        builder.message = message;
        builder.phase = phase;
        builder.settled = settled;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code configured} property.
     *
     * @return the value, never null
     */
    public Boolean configured() {
        return Utils.required(configured, "configured");
    }

    /**
     * Matrix only: the device the bot lives on.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> deviceId() {
        return deviceId.asOptional();
    }

    /**
     * The bot's identity on the network (MXID, <code>&lt;bot user&gt;&#64;&lt;team&gt;</code>…),
     * once known.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> identity() {
        return identity.asOptional();
    }

    /**
     * The {@code last_event_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastEventAt() {
        return lastEventAt.asOptional();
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
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentChannelPhaseDto> phase() {
        return phase.asOptional();
    }

    /**
     * The state below answers the agent's current spec: the operator has reconciled it, and the
     * channel gateway runs the configuration rendered for it (or the operator decided this
     * channel's state itself, e.g. refused it). Until then <code>phase</code> may describe the
     * configuration from before the last write. Wait for this, then read <code>phase</code>.
     *
     * @return the value, never null
     */
    public Boolean settled() {
        return Utils.required(settled, "settled");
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
        AiAgentChannelStateDto that = (AiAgentChannelStateDto) o;
        return Objects.equals(configured, that.configured)
                && Objects.equals(deviceId, that.deviceId)
                && Objects.equals(identity, that.identity)
                && Objects.equals(lastEventAt, that.lastEventAt)
                && Objects.equals(message, that.message)
                && Objects.equals(phase, that.phase)
                && Objects.equals(settled, that.settled)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                configured,
                deviceId,
                identity,
                lastEventAt,
                message,
                phase,
                settled,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentChannelStateDto{"
                + "configured="
                + configured
                + ", deviceId="
                + deviceId
                + ", identity="
                + identity
                + ", lastEventAt="
                + lastEventAt
                + ", message="
                + message
                + ", phase="
                + phase
                + ", settled="
                + settled
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentChannelStateDto}. */
    public static final class Builder {
        private Boolean configured;
        private JsonField<String> deviceId = JsonField.missing();
        private JsonField<String> identity = JsonField.missing();
        private JsonField<OffsetDateTime> lastEventAt = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private JsonField<AiAgentChannelPhaseDto> phase = JsonField.missing();
        private Boolean settled;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code configured} property.
         *
         * @param configured the value
         * @return this builder
         */
        public Builder configured(Boolean configured) {
            this.configured = configured;
            return this;
        }

        /**
         * Matrix only: the device the bot lives on.
         *
         * @param deviceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deviceId(String deviceId) {
            this.deviceId = JsonField.ofNullable(deviceId);
            return this;
        }

        /**
         * The bot's identity on the network (MXID, <code>&lt;bot user&gt;&#64;&lt;team&gt;</code>
         * …), once known.
         *
         * @param identity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder identity(String identity) {
            this.identity = JsonField.ofNullable(identity);
            return this;
        }

        /**
         * The {@code last_event_at} property.
         *
         * @param lastEventAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastEventAt(OffsetDateTime lastEventAt) {
            this.lastEventAt = JsonField.ofNullable(lastEventAt);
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
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(AiAgentChannelPhaseDto phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * The state below answers the agent's current spec: the operator has reconciled it, and the
         * channel gateway runs the configuration rendered for it (or the operator decided this
         * channel's state itself, e.g. refused it). Until then <code>phase</code> may describe the
         * configuration from before the last write. Wait for this, then read <code>phase</code>.
         *
         * @param settled the value
         * @return this builder
         */
        public Builder settled(Boolean settled) {
            this.settled = settled;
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
         * The {@code AiAgentChannelStateDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentChannelStateDto build() {
            Utils.checkRequired(configured, "configured");
            Utils.checkRequired(settled, "settled");
            return new AiAgentChannelStateDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentChannelStateDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentChannelStateDto fromJson(String json) {
        return Utils.parse(json, AiAgentChannelStateDto.class);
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
