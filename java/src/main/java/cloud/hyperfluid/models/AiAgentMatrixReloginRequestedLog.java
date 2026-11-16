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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Audit payload for a Matrix re-login request on an AI agent. The actor is the enclosing request's
 * <code>oauth_id</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentMatrixReloginRequestedLog {
    @JsonProperty("agent")
    private String agent;

    @JsonProperty("ai_agent_id")
    private UUID aiAgentId;

    @JsonProperty("secret_ids")
    private List<UUID> secretIds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentMatrixReloginRequestedLog() {}

    private AiAgentMatrixReloginRequestedLog(Builder builder) {
        this.agent = builder.agent;
        this.aiAgentId = builder.aiAgentId;
        this.secretIds = Utils.copyList(builder.secretIds);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentMatrixReloginRequestedLog}.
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
        builder.aiAgentId = aiAgentId;
        builder.secretIds = Utils.mutableList(secretIds);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The agent's object name (<code>AiAgent</code> CR).
     *
     * @return the value, never null
     */
    public String agent() {
        return Utils.required(agent, "agent");
    }

    /**
     * The {@code ai_agent_id} property.
     *
     * @return the value, never null
     */
    public UUID aiAgentId() {
        return Utils.required(aiAgentId, "ai_agent_id");
    }

    /**
     * The secrets the gateway is given again: the bot's password and its recovery key.
     *
     * @return the value, never null
     */
    public List<UUID> secretIds() {
        return Utils.required(secretIds, "secret_ids");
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
        AiAgentMatrixReloginRequestedLog that = (AiAgentMatrixReloginRequestedLog) o;
        return Objects.equals(agent, that.agent)
                && Objects.equals(aiAgentId, that.aiAgentId)
                && Objects.equals(secretIds, that.secretIds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agent, aiAgentId, secretIds, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentMatrixReloginRequestedLog{"
                + "agent="
                + agent
                + ", aiAgentId="
                + aiAgentId
                + ", secretIds="
                + secretIds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentMatrixReloginRequestedLog}. */
    public static final class Builder {
        private String agent;
        private UUID aiAgentId;
        private List<UUID> secretIds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The agent's object name (<code>AiAgent</code> CR).
         *
         * @param agent the value
         * @return this builder
         */
        public Builder agent(String agent) {
            this.agent = agent;
            return this;
        }

        /**
         * The {@code ai_agent_id} property.
         *
         * @param aiAgentId the value
         * @return this builder
         */
        public Builder aiAgentId(UUID aiAgentId) {
            this.aiAgentId = aiAgentId;
            return this;
        }

        /**
         * The secrets the gateway is given again: the bot's password and its recovery key.
         *
         * @param secretIds the value
         * @return this builder
         */
        public Builder secretIds(List<UUID> secretIds) {
            this.secretIds = Utils.mutableList(secretIds);
            return this;
        }

        /**
         * Adds an item to {@code secret_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSecretIdsItem(UUID item) {
            if (this.secretIds == null) {
                this.secretIds = new ArrayList<>();
            }
            this.secretIds.add(item);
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
         * The {@code AiAgentMatrixReloginRequestedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentMatrixReloginRequestedLog build() {
            Utils.checkRequired(agent, "agent");
            Utils.checkRequired(aiAgentId, "ai_agent_id");
            Utils.checkRequired(secretIds, "secret_ids");
            return new AiAgentMatrixReloginRequestedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentMatrixReloginRequestedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentMatrixReloginRequestedLog fromJson(String json) {
        return Utils.parse(json, AiAgentMatrixReloginRequestedLog.class);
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
