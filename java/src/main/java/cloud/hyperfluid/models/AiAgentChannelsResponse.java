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
 * Every chat channel of an agent, what every channel route returns.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentChannelsResponse {
    @JsonProperty("allow_platform_tools")
    private Boolean allowPlatformTools;

    @JsonProperty("channel_limits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentChannelLimitsDto> channelLimits = JsonField.missing();

    @JsonProperty("discord")
    private AiAgentDiscordChannelView discord;

    @JsonProperty("matrix")
    private AiAgentMatrixChannelView matrix;

    @JsonProperty("slack")
    private AiAgentSlackChannelView slack;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentChannelsResponse() {}

    private AiAgentChannelsResponse(Builder builder) {
        this.allowPlatformTools = builder.allowPlatformTools;
        this.channelLimits = builder.channelLimits;
        this.discord = builder.discord;
        this.matrix = builder.matrix;
        this.slack = builder.slack;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentChannelsResponse}.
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
        builder.allowPlatformTools = allowPlatformTools;
        builder.channelLimits = channelLimits;
        builder.discord = discord;
        builder.matrix = matrix;
        builder.slack = slack;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The chat channels may drive general <code>hfctl</code> (set through <code>PATCH</code> on the
     * agent).
     *
     * @return the value, never null
     */
    public Boolean allowPlatformTools() {
        return Utils.required(allowPlatformTools, "allow_platform_tools");
    }

    /**
     * The {@code channel_limits} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentChannelLimitsDto> channelLimits() {
        return channelLimits.asOptional();
    }

    /**
     * The {@code discord} property.
     *
     * @return the value, never null
     */
    public AiAgentDiscordChannelView discord() {
        return Utils.required(discord, "discord");
    }

    /**
     * The {@code matrix} property.
     *
     * @return the value, never null
     */
    public AiAgentMatrixChannelView matrix() {
        return Utils.required(matrix, "matrix");
    }

    /**
     * The {@code slack} property.
     *
     * @return the value, never null
     */
    public AiAgentSlackChannelView slack() {
        return Utils.required(slack, "slack");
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
        AiAgentChannelsResponse that = (AiAgentChannelsResponse) o;
        return Objects.equals(allowPlatformTools, that.allowPlatformTools)
                && Objects.equals(channelLimits, that.channelLimits)
                && Objects.equals(discord, that.discord)
                && Objects.equals(matrix, that.matrix)
                && Objects.equals(slack, that.slack)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowPlatformTools, channelLimits, discord, matrix, slack, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentChannelsResponse{"
                + "allowPlatformTools="
                + allowPlatformTools
                + ", channelLimits="
                + channelLimits
                + ", discord="
                + discord
                + ", matrix="
                + matrix
                + ", slack="
                + slack
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentChannelsResponse}. */
    public static final class Builder {
        private Boolean allowPlatformTools;
        private JsonField<AiAgentChannelLimitsDto> channelLimits = JsonField.missing();
        private AiAgentDiscordChannelView discord;
        private AiAgentMatrixChannelView matrix;
        private AiAgentSlackChannelView slack;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The chat channels may drive general <code>hfctl</code> (set through <code>PATCH</code> on
         * the agent).
         *
         * @param allowPlatformTools the value
         * @return this builder
         */
        public Builder allowPlatformTools(Boolean allowPlatformTools) {
            this.allowPlatformTools = allowPlatformTools;
            return this;
        }

        /**
         * The {@code channel_limits} property.
         *
         * @param channelLimits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder channelLimits(AiAgentChannelLimitsDto channelLimits) {
            this.channelLimits = JsonField.ofNullable(channelLimits);
            return this;
        }

        /**
         * The {@code discord} property.
         *
         * @param discord the value
         * @return this builder
         */
        public Builder discord(AiAgentDiscordChannelView discord) {
            this.discord = discord;
            return this;
        }

        /**
         * The {@code matrix} property.
         *
         * @param matrix the value
         * @return this builder
         */
        public Builder matrix(AiAgentMatrixChannelView matrix) {
            this.matrix = matrix;
            return this;
        }

        /**
         * The {@code slack} property.
         *
         * @param slack the value
         * @return this builder
         */
        public Builder slack(AiAgentSlackChannelView slack) {
            this.slack = slack;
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
         * The {@code AiAgentChannelsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentChannelsResponse build() {
            Utils.checkRequired(allowPlatformTools, "allow_platform_tools");
            Utils.checkRequired(discord, "discord");
            Utils.checkRequired(matrix, "matrix");
            Utils.checkRequired(slack, "slack");
            return new AiAgentChannelsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentChannelsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentChannelsResponse fromJson(String json) {
        return Utils.parse(json, AiAgentChannelsResponse.class);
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
