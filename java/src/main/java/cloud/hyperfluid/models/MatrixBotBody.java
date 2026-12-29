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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MatrixBotBody {
    @JsonProperty("allow_unencrypted_rooms")
    private Boolean allowUnencryptedRooms;

    @JsonProperty("homeserver_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> homeserverUrl = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("password_secret_id")
    private UUID passwordSecretId;

    @JsonProperty("preset")
    private MatrixBotPreset preset;

    @JsonProperty("recovery_key_secret_id")
    private UUID recoveryKeySecretId;

    @JsonProperty("user_id")
    private String userId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MatrixBotBody() {}

    private MatrixBotBody(Builder builder) {
        this.allowUnencryptedRooms = builder.allowUnencryptedRooms;
        this.homeserverUrl = builder.homeserverUrl;
        this.name = builder.name;
        this.passwordSecretId = builder.passwordSecretId;
        this.preset = builder.preset;
        this.recoveryKeySecretId = builder.recoveryKeySecretId;
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MatrixBotBody}.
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
        builder.allowUnencryptedRooms = allowUnencryptedRooms;
        builder.homeserverUrl = homeserverUrl;
        builder.name = name;
        builder.passwordSecretId = passwordSecretId;
        builder.preset = preset;
        builder.recoveryKeySecretId = recoveryKeySecretId;
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the bot may post into a room that is not end-to-end encrypted. Off unless set.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> allowUnencryptedRooms() {
        return Optional.ofNullable(allowUnencryptedRooms);
    }

    /**
     * Generic preset only (<code>https://…</code>); refused with Tchap, whose homeserver follows
     * from the MXID.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> homeserverUrl() {
        return homeserverUrl.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Plaintext secret holding the bot account's password.
     *
     * @return the value, never null
     */
    public UUID passwordSecretId() {
        return Utils.required(passwordSecretId, "password_secret_id");
    }

    /**
     * The {@code preset} property.
     *
     * @return the value, never null
     */
    public MatrixBotPreset preset() {
        return Utils.required(preset, "preset");
    }

    /**
     * Plaintext secret holding the recovery key the account showed at setup.
     *
     * @return the value, never null
     */
    public UUID recoveryKeySecretId() {
        return Utils.required(recoveryKeySecretId, "recovery_key_secret_id");
    }

    /**
     * The bot's MXID, e.g. <code>&#64;bot-alerts:agent.example.tchap.gouv.fr</code>.
     *
     * @return the value, never null
     */
    public String userId() {
        return Utils.required(userId, "user_id");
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
        MatrixBotBody that = (MatrixBotBody) o;
        return Objects.equals(allowUnencryptedRooms, that.allowUnencryptedRooms)
                && Objects.equals(homeserverUrl, that.homeserverUrl)
                && Objects.equals(name, that.name)
                && Objects.equals(passwordSecretId, that.passwordSecretId)
                && Objects.equals(preset, that.preset)
                && Objects.equals(recoveryKeySecretId, that.recoveryKeySecretId)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowUnencryptedRooms,
                homeserverUrl,
                name,
                passwordSecretId,
                preset,
                recoveryKeySecretId,
                userId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "MatrixBotBody{"
                + "allowUnencryptedRooms="
                + allowUnencryptedRooms
                + ", homeserverUrl="
                + homeserverUrl
                + ", name="
                + name
                + ", passwordSecretId="
                + passwordSecretId
                + ", preset="
                + preset
                + ", recoveryKeySecretId="
                + recoveryKeySecretId
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MatrixBotBody}. */
    public static final class Builder {
        private Boolean allowUnencryptedRooms;
        private JsonField<String> homeserverUrl = JsonField.missing();
        private String name;
        private UUID passwordSecretId;
        private MatrixBotPreset preset;
        private UUID recoveryKeySecretId;
        private String userId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the bot may post into a room that is not end-to-end encrypted. Off unless set.
         *
         * @param allowUnencryptedRooms the value
         * @return this builder
         */
        public Builder allowUnencryptedRooms(Boolean allowUnencryptedRooms) {
            this.allowUnencryptedRooms = allowUnencryptedRooms;
            return this;
        }

        /**
         * Generic preset only (<code>https://…</code>); refused with Tchap, whose homeserver
         * follows from the MXID.
         *
         * @param homeserverUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder homeserverUrl(String homeserverUrl) {
            this.homeserverUrl = JsonField.ofNullable(homeserverUrl);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Plaintext secret holding the bot account's password.
         *
         * @param passwordSecretId the value
         * @return this builder
         */
        public Builder passwordSecretId(UUID passwordSecretId) {
            this.passwordSecretId = passwordSecretId;
            return this;
        }

        /**
         * The {@code preset} property.
         *
         * @param preset the value
         * @return this builder
         */
        public Builder preset(MatrixBotPreset preset) {
            this.preset = preset;
            return this;
        }

        /**
         * Plaintext secret holding the recovery key the account showed at setup.
         *
         * @param recoveryKeySecretId the value
         * @return this builder
         */
        public Builder recoveryKeySecretId(UUID recoveryKeySecretId) {
            this.recoveryKeySecretId = recoveryKeySecretId;
            return this;
        }

        /**
         * The bot's MXID, e.g. <code>&#64;bot-alerts:agent.example.tchap.gouv.fr</code>.
         *
         * @param userId the value
         * @return this builder
         */
        public Builder userId(String userId) {
            this.userId = userId;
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
         * The {@code MatrixBotBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MatrixBotBody build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(passwordSecretId, "password_secret_id");
            Utils.checkRequired(preset, "preset");
            Utils.checkRequired(recoveryKeySecretId, "recovery_key_secret_id");
            Utils.checkRequired(userId, "user_id");
            return new MatrixBotBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code MatrixBotBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MatrixBotBody fromJson(String json) {
        return Utils.parse(json, MatrixBotBody.class);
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
