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
 * The Matrix / Tchap channel. The same document is sent to set the channel and returned when it is
 * read, so a client can round-trip it. An unset option is the gateway's default and is never
 * stored; an empty list does not restrict.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentMatrixChannelConfig {
    @JsonProperty("allow_external_inference")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> allowExternalInference = JsonField.missing();

    @JsonProperty("allowed_rooms")
    private List<String> allowedRooms;

    @JsonProperty("allowed_users")
    private List<String> allowedUsers;

    @JsonProperty("auto_join")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MatrixAutoJoinDto> autoJoin = JsonField.missing();

    @JsonProperty("direct_messages")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> directMessages = JsonField.missing();

    @JsonProperty("extra_auth_hosts")
    private List<String> extraAuthHosts;

    @JsonProperty("homeserver_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> homeserverUrl = JsonField.missing();

    @JsonProperty("password_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> passwordSecretId = JsonField.missing();

    @JsonProperty("preset")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MatrixPresetDto> preset = JsonField.missing();

    @JsonProperty("recovery_key_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> recoveryKeySecretId = JsonField.missing();

    @JsonProperty("unencrypted_rooms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MatrixUnencryptedRoomsDto> unencryptedRooms = JsonField.missing();

    @JsonProperty("user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentMatrixChannelConfig() {}

    private AiAgentMatrixChannelConfig(Builder builder) {
        this.allowExternalInference = builder.allowExternalInference;
        this.allowedRooms = Utils.copyList(builder.allowedRooms);
        this.allowedUsers = Utils.copyList(builder.allowedUsers);
        this.autoJoin = builder.autoJoin;
        this.directMessages = builder.directMessages;
        this.extraAuthHosts = Utils.copyList(builder.extraAuthHosts);
        this.homeserverUrl = builder.homeserverUrl;
        this.passwordSecretId = builder.passwordSecretId;
        this.preset = builder.preset;
        this.recoveryKeySecretId = builder.recoveryKeySecretId;
        this.unencryptedRooms = builder.unencryptedRooms;
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentMatrixChannelConfig}.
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
        builder.allowExternalInference = allowExternalInference;
        builder.allowedRooms = Utils.mutableList(allowedRooms);
        builder.allowedUsers = Utils.mutableList(allowedUsers);
        builder.autoJoin = autoJoin;
        builder.directMessages = directMessages;
        builder.extraAuthHosts = Utils.mutableList(extraAuthHosts);
        builder.homeserverUrl = homeserverUrl;
        builder.passwordSecretId = passwordSecretId;
        builder.preset = preset;
        builder.recoveryKeySecretId = recoveryKeySecretId;
        builder.unencryptedRooms = unencryptedRooms;
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Lets a Tchap bot hand decrypted messages to a model outside the cluster.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> allowExternalInference() {
        return allowExternalInference.asOptional();
    }

    /**
     * Room ids (<code>!opaque:server.name</code>) the bot answers in.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowedRooms() {
        return Optional.ofNullable(allowedRooms);
    }

    /**
     * MXID globs (<code>*</code>, <code>?</code>) of the people the bot answers.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowedUsers() {
        return Optional.ofNullable(allowedUsers);
    }

    /**
     * The {@code auto_join} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MatrixAutoJoinDto> autoJoin() {
        return autoJoin.asOptional();
    }

    /**
     * Answer direct messages; needs a non-empty <code>allowed_users</code>. Absent: <code>true
     * </code> with an <code>allowed_users</code>, else off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> directMessages() {
        return directMessages.asOptional();
    }

    /**
     * Extra MAS hosts, for the gateway's <code>.well-known</code> check.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> extraAuthHosts() {
        return Optional.ofNullable(extraAuthHosts);
    }

    /**
     * Client-server API base URL, <code>https://</code>. Required with <code>generic</code>;
     * refused with <code>tchap</code>, whose homeserver is <code>https://matrix.&lt;server name&gt;
     * </code> of the MXID, a server under <code>tchap.gouv.fr</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> homeserverUrl() {
        return homeserverUrl.asOptional();
    }

    /**
     * Id of a <code>plaintext</code> Passe Partout secret of this organization holding the bot's
     * password. Required. Used only while the bot has no device.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> passwordSecretId() {
        return passwordSecretId.asOptional();
    }

    /**
     * The {@code preset} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MatrixPresetDto> preset() {
        return preset.asOptional();
    }

    /**
     * Id of a <code>plaintext</code> secret holding the recovery key Tchap web showed at account
     * setup. Required. Used only while the bot has no device.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> recoveryKeySecretId() {
        return recoveryKeySecretId.asOptional();
    }

    /**
     * The {@code unencrypted_rooms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MatrixUnencryptedRoomsDto> unencryptedRooms() {
        return unencryptedRooms.asOptional();
    }

    /**
     * The bot's MXID (<code>&#64;localpart:server.name</code>). Required.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> userId() {
        return userId.asOptional();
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
        AiAgentMatrixChannelConfig that = (AiAgentMatrixChannelConfig) o;
        return Objects.equals(allowExternalInference, that.allowExternalInference)
                && Objects.equals(allowedRooms, that.allowedRooms)
                && Objects.equals(allowedUsers, that.allowedUsers)
                && Objects.equals(autoJoin, that.autoJoin)
                && Objects.equals(directMessages, that.directMessages)
                && Objects.equals(extraAuthHosts, that.extraAuthHosts)
                && Objects.equals(homeserverUrl, that.homeserverUrl)
                && Objects.equals(passwordSecretId, that.passwordSecretId)
                && Objects.equals(preset, that.preset)
                && Objects.equals(recoveryKeySecretId, that.recoveryKeySecretId)
                && Objects.equals(unencryptedRooms, that.unencryptedRooms)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowExternalInference,
                allowedRooms,
                allowedUsers,
                autoJoin,
                directMessages,
                extraAuthHosts,
                homeserverUrl,
                passwordSecretId,
                preset,
                recoveryKeySecretId,
                unencryptedRooms,
                userId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentMatrixChannelConfig{"
                + "allowExternalInference="
                + allowExternalInference
                + ", allowedRooms="
                + allowedRooms
                + ", allowedUsers="
                + allowedUsers
                + ", autoJoin="
                + autoJoin
                + ", directMessages="
                + directMessages
                + ", extraAuthHosts="
                + extraAuthHosts
                + ", homeserverUrl="
                + homeserverUrl
                + ", passwordSecretId="
                + passwordSecretId
                + ", preset="
                + preset
                + ", recoveryKeySecretId="
                + recoveryKeySecretId
                + ", unencryptedRooms="
                + unencryptedRooms
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentMatrixChannelConfig}. */
    public static final class Builder {
        private JsonField<Boolean> allowExternalInference = JsonField.missing();
        private List<String> allowedRooms;
        private List<String> allowedUsers;
        private JsonField<MatrixAutoJoinDto> autoJoin = JsonField.missing();
        private JsonField<Boolean> directMessages = JsonField.missing();
        private List<String> extraAuthHosts;
        private JsonField<String> homeserverUrl = JsonField.missing();
        private JsonField<UUID> passwordSecretId = JsonField.missing();
        private JsonField<MatrixPresetDto> preset = JsonField.missing();
        private JsonField<UUID> recoveryKeySecretId = JsonField.missing();
        private JsonField<MatrixUnencryptedRoomsDto> unencryptedRooms = JsonField.missing();
        private JsonField<String> userId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Lets a Tchap bot hand decrypted messages to a model outside the cluster.
         *
         * @param allowExternalInference the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allowExternalInference(Boolean allowExternalInference) {
            this.allowExternalInference = JsonField.ofNullable(allowExternalInference);
            return this;
        }

        /**
         * Room ids (<code>!opaque:server.name</code>) the bot answers in.
         *
         * @param allowedRooms the value
         * @return this builder
         */
        public Builder allowedRooms(List<String> allowedRooms) {
            this.allowedRooms = Utils.mutableList(allowedRooms);
            return this;
        }

        /**
         * Adds an item to {@code allowed_rooms}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedRoomsItem(String item) {
            if (this.allowedRooms == null) {
                this.allowedRooms = new ArrayList<>();
            }
            this.allowedRooms.add(item);
            return this;
        }

        /**
         * MXID globs (<code>*</code>, <code>?</code>) of the people the bot answers.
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
         * The {@code auto_join} property.
         *
         * @param autoJoin the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoJoin(MatrixAutoJoinDto autoJoin) {
            this.autoJoin = JsonField.ofNullable(autoJoin);
            return this;
        }

        /**
         * Answer direct messages; needs a non-empty <code>allowed_users</code>. Absent: <code>true
         * </code> with an <code>allowed_users</code>, else off.
         *
         * @param directMessages the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder directMessages(Boolean directMessages) {
            this.directMessages = JsonField.ofNullable(directMessages);
            return this;
        }

        /**
         * Extra MAS hosts, for the gateway's <code>.well-known</code> check.
         *
         * @param extraAuthHosts the value
         * @return this builder
         */
        public Builder extraAuthHosts(List<String> extraAuthHosts) {
            this.extraAuthHosts = Utils.mutableList(extraAuthHosts);
            return this;
        }

        /**
         * Adds an item to {@code extra_auth_hosts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraAuthHostsItem(String item) {
            if (this.extraAuthHosts == null) {
                this.extraAuthHosts = new ArrayList<>();
            }
            this.extraAuthHosts.add(item);
            return this;
        }

        /**
         * Client-server API base URL, <code>https://</code>. Required with <code>generic</code>;
         * refused with <code>tchap</code>, whose homeserver is <code>
         * https://matrix.&lt;server name&gt;</code> of the MXID, a server under <code>tchap.gouv.fr
         * </code>.
         *
         * @param homeserverUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder homeserverUrl(String homeserverUrl) {
            this.homeserverUrl = JsonField.ofNullable(homeserverUrl);
            return this;
        }

        /**
         * Id of a <code>plaintext</code> Passe Partout secret of this organization holding the
         * bot's password. Required. Used only while the bot has no device.
         *
         * @param passwordSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder passwordSecretId(UUID passwordSecretId) {
            this.passwordSecretId = JsonField.ofNullable(passwordSecretId);
            return this;
        }

        /**
         * The {@code preset} property.
         *
         * @param preset the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder preset(MatrixPresetDto preset) {
            this.preset = JsonField.ofNullable(preset);
            return this;
        }

        /**
         * Id of a <code>plaintext</code> secret holding the recovery key Tchap web showed at
         * account setup. Required. Used only while the bot has no device.
         *
         * @param recoveryKeySecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder recoveryKeySecretId(UUID recoveryKeySecretId) {
            this.recoveryKeySecretId = JsonField.ofNullable(recoveryKeySecretId);
            return this;
        }

        /**
         * The {@code unencrypted_rooms} property.
         *
         * @param unencryptedRooms the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unencryptedRooms(MatrixUnencryptedRoomsDto unencryptedRooms) {
            this.unencryptedRooms = JsonField.ofNullable(unencryptedRooms);
            return this;
        }

        /**
         * The bot's MXID (<code>&#64;localpart:server.name</code>). Required.
         *
         * @param userId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userId(String userId) {
            this.userId = JsonField.ofNullable(userId);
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
         * The {@code AiAgentMatrixChannelConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentMatrixChannelConfig build() {
            return new AiAgentMatrixChannelConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentMatrixChannelConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentMatrixChannelConfig fromJson(String json) {
        return Utils.parse(json, AiAgentMatrixChannelConfig.class);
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
