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
 * Audit payload for a Matrix re-login request on an organization's alert bot (ADR-0069). The actor
 * is the enclosing request's <code>oauth_id</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MatrixBotReloginRequestedLog {
    @JsonProperty("bot")
    private String bot;

    @JsonProperty("bot_id")
    private UUID botId;

    @JsonProperty("secret_ids")
    private List<UUID> secretIds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MatrixBotReloginRequestedLog() {}

    private MatrixBotReloginRequestedLog(Builder builder) {
        this.bot = builder.bot;
        this.botId = builder.botId;
        this.secretIds = Utils.copyList(builder.secretIds);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MatrixBotReloginRequestedLog}.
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
        builder.bot = bot;
        builder.botId = botId;
        builder.secretIds = Utils.mutableList(secretIds);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The bot's display name.
     *
     * @return the value, never null
     */
    public String bot() {
        return Utils.required(bot, "bot");
    }

    /**
     * The {@code bot_id} property.
     *
     * @return the value, never null
     */
    public UUID botId() {
        return Utils.required(botId, "bot_id");
    }

    /**
     * The secrets the notifier is given again: the bot's password and its recovery key.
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
        MatrixBotReloginRequestedLog that = (MatrixBotReloginRequestedLog) o;
        return Objects.equals(bot, that.bot)
                && Objects.equals(botId, that.botId)
                && Objects.equals(secretIds, that.secretIds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bot, botId, secretIds, additionalProperties);
    }

    @Override
    public String toString() {
        return "MatrixBotReloginRequestedLog{"
                + "bot="
                + bot
                + ", botId="
                + botId
                + ", secretIds="
                + secretIds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MatrixBotReloginRequestedLog}. */
    public static final class Builder {
        private String bot;
        private UUID botId;
        private List<UUID> secretIds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The bot's display name.
         *
         * @param bot the value
         * @return this builder
         */
        public Builder bot(String bot) {
            this.bot = bot;
            return this;
        }

        /**
         * The {@code bot_id} property.
         *
         * @param botId the value
         * @return this builder
         */
        public Builder botId(UUID botId) {
            this.botId = botId;
            return this;
        }

        /**
         * The secrets the notifier is given again: the bot's password and its recovery key.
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
         * The {@code MatrixBotReloginRequestedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MatrixBotReloginRequestedLog build() {
            Utils.checkRequired(bot, "bot");
            Utils.checkRequired(botId, "bot_id");
            Utils.checkRequired(secretIds, "secret_ids");
            return new MatrixBotReloginRequestedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code MatrixBotReloginRequestedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MatrixBotReloginRequestedLog fromJson(String json) {
        return Utils.parse(json, MatrixBotReloginRequestedLog.class);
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
