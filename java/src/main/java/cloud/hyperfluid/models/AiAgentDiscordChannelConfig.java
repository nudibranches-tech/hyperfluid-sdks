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
import java.util.UUID;

/**
 * The Discord channel: an application bot token, no privileged intent.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentDiscordChannelConfig {
    @JsonProperty("allowed_channels")
    private List<String> allowedChannels;

    @JsonProperty("allowed_guilds")
    private List<String> allowedGuilds;

    @JsonProperty("allowed_users")
    private List<String> allowedUsers;

    @JsonProperty("bot_token_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> botTokenSecretId = JsonField.missing();

    @JsonProperty("direct_messages")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> directMessages = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentDiscordChannelConfig() {}

    private AiAgentDiscordChannelConfig(Builder builder) {
        this.allowedChannels = Utils.copyList(builder.allowedChannels);
        this.allowedGuilds = Utils.copyList(builder.allowedGuilds);
        this.allowedUsers = Utils.copyList(builder.allowedUsers);
        this.botTokenSecretId = builder.botTokenSecretId;
        this.directMessages = builder.directMessages;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentDiscordChannelConfig}.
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
        builder.allowedChannels = Utils.mutableList(allowedChannels);
        builder.allowedGuilds = Utils.mutableList(allowedGuilds);
        builder.allowedUsers = Utils.mutableList(allowedUsers);
        builder.botTokenSecretId = botTokenSecretId;
        builder.directMessages = directMessages;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Channel ids the bot answers in; a thread counts when its parent is listed.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowedChannels() {
        return Optional.ofNullable(allowedChannels);
    }

    /**
     * Guild (server) ids, digits. Required and non-empty: the bot leaves every other server.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowedGuilds() {
        return Optional.ofNullable(allowedGuilds);
    }

    /**
     * User ids the bot answers.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowedUsers() {
        return Optional.ofNullable(allowedUsers);
    }

    /**
     * Id of a <code>plaintext</code> secret holding the bot token. Required.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> botTokenSecretId() {
        return botTokenSecretId.asOptional();
    }

    /**
     * Answer direct messages; takes effect only with <code>allowed_users</code>. Absent: off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> directMessages() {
        return directMessages.asOptional();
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
        AiAgentDiscordChannelConfig that = (AiAgentDiscordChannelConfig) o;
        return Objects.equals(allowedChannels, that.allowedChannels)
                && Objects.equals(allowedGuilds, that.allowedGuilds)
                && Objects.equals(allowedUsers, that.allowedUsers)
                && Objects.equals(botTokenSecretId, that.botTokenSecretId)
                && Objects.equals(directMessages, that.directMessages)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowedChannels,
                allowedGuilds,
                allowedUsers,
                botTokenSecretId,
                directMessages,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentDiscordChannelConfig{"
                + "allowedChannels="
                + allowedChannels
                + ", allowedGuilds="
                + allowedGuilds
                + ", allowedUsers="
                + allowedUsers
                + ", botTokenSecretId="
                + botTokenSecretId
                + ", directMessages="
                + directMessages
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentDiscordChannelConfig}. */
    public static final class Builder {
        private List<String> allowedChannels;
        private List<String> allowedGuilds;
        private List<String> allowedUsers;
        private JsonField<UUID> botTokenSecretId = JsonField.missing();
        private JsonField<Boolean> directMessages = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Channel ids the bot answers in; a thread counts when its parent is listed.
         *
         * @param allowedChannels the value
         * @return this builder
         */
        public Builder allowedChannels(List<String> allowedChannels) {
            this.allowedChannels = Utils.mutableList(allowedChannels);
            return this;
        }

        /**
         * Adds an item to {@code allowed_channels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedChannelsItem(String item) {
            if (this.allowedChannels == null) {
                this.allowedChannels = new ArrayList<>();
            }
            this.allowedChannels.add(item);
            return this;
        }

        /**
         * Guild (server) ids, digits. Required and non-empty: the bot leaves every other server.
         *
         * @param allowedGuilds the value
         * @return this builder
         */
        public Builder allowedGuilds(List<String> allowedGuilds) {
            this.allowedGuilds = Utils.mutableList(allowedGuilds);
            return this;
        }

        /**
         * Adds an item to {@code allowed_guilds}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedGuildsItem(String item) {
            if (this.allowedGuilds == null) {
                this.allowedGuilds = new ArrayList<>();
            }
            this.allowedGuilds.add(item);
            return this;
        }

        /**
         * User ids the bot answers.
         *
         * @param allowedUsers the value
         * @return this builder
         */
        public Builder allowedUsers(List<String> allowedUsers) {
            this.allowedUsers = Utils.mutableList(allowedUsers);
            return this;
        }

        /**
         * Adds an item to {@code allowed_users}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedUsersItem(String item) {
            if (this.allowedUsers == null) {
                this.allowedUsers = new ArrayList<>();
            }
            this.allowedUsers.add(item);
            return this;
        }

        /**
         * Id of a <code>plaintext</code> secret holding the bot token. Required.
         *
         * @param botTokenSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder botTokenSecretId(UUID botTokenSecretId) {
            this.botTokenSecretId = JsonField.ofNullable(botTokenSecretId);
            return this;
        }

        /**
         * Answer direct messages; takes effect only with <code>allowed_users</code>. Absent: off.
         *
         * @param directMessages the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder directMessages(Boolean directMessages) {
            this.directMessages = JsonField.ofNullable(directMessages);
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
         * The {@code AiAgentDiscordChannelConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentDiscordChannelConfig build() {
            return new AiAgentDiscordChannelConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentDiscordChannelConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentDiscordChannelConfig fromJson(String json) {
        return Utils.parse(json, AiAgentDiscordChannelConfig.class);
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
