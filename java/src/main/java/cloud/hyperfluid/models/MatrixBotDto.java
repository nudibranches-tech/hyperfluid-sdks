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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MatrixBotDto {
    @JsonProperty("allow_unencrypted_rooms")
    private Boolean allowUnencryptedRooms;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("homeserver_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> homeserverUrl = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("password_secret_id")
    private UUID passwordSecretId;

    @JsonProperty("preset")
    private MatrixBotPreset preset;

    @JsonProperty("recovery_key_secret_id")
    private UUID recoveryKeySecretId;

    @JsonProperty("status")
    private MatrixBotStatusDto status;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("user_id")
    private String userId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MatrixBotDto() {}

    private MatrixBotDto(Builder builder) {
        this.allowUnencryptedRooms = builder.allowUnencryptedRooms;
        this.createdAt = builder.createdAt;
        this.homeserverUrl = builder.homeserverUrl;
        this.id = builder.id;
        this.name = builder.name;
        this.passwordSecretId = builder.passwordSecretId;
        this.preset = builder.preset;
        this.recoveryKeySecretId = builder.recoveryKeySecretId;
        this.status = builder.status;
        this.updatedAt = builder.updatedAt;
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MatrixBotDto}.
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
        builder.createdAt = createdAt;
        builder.homeserverUrl = homeserverUrl;
        builder.id = id;
        builder.name = name;
        builder.passwordSecretId = passwordSecretId;
        builder.preset = preset;
        builder.recoveryKeySecretId = recoveryKeySecretId;
        builder.status = status;
        builder.updatedAt = updatedAt;
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code allow_unencrypted_rooms} property.
     *
     * @return the value, never null
     */
    public Boolean allowUnencryptedRooms() {
        return Utils.required(allowUnencryptedRooms, "allow_unencrypted_rooms");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * Generic preset only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> homeserverUrl() {
        return homeserverUrl.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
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
     * The {@code password_secret_id} property.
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
     * The {@code recovery_key_secret_id} property.
     *
     * @return the value, never null
     */
    public UUID recoveryKeySecretId() {
        return Utils.required(recoveryKeySecretId, "recovery_key_secret_id");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public MatrixBotStatusDto status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * The bot's MXID.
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
        MatrixBotDto that = (MatrixBotDto) o;
        return Objects.equals(allowUnencryptedRooms, that.allowUnencryptedRooms)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(homeserverUrl, that.homeserverUrl)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(passwordSecretId, that.passwordSecretId)
                && Objects.equals(preset, that.preset)
                && Objects.equals(recoveryKeySecretId, that.recoveryKeySecretId)
                && Objects.equals(status, that.status)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowUnencryptedRooms,
                createdAt,
                homeserverUrl,
                id,
                name,
                passwordSecretId,
                preset,
                recoveryKeySecretId,
                status,
                updatedAt,
                userId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "MatrixBotDto{"
                + "allowUnencryptedRooms="
                + allowUnencryptedRooms
                + ", createdAt="
                + createdAt
                + ", homeserverUrl="
                + homeserverUrl
                + ", id="
                + id
                + ", name="
                + name
                + ", passwordSecretId="
                + passwordSecretId
                + ", preset="
                + preset
                + ", recoveryKeySecretId="
                + recoveryKeySecretId
                + ", status="
                + status
                + ", updatedAt="
                + updatedAt
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MatrixBotDto}. */
    public static final class Builder {
        private Boolean allowUnencryptedRooms;
        private OffsetDateTime createdAt;
        private JsonField<String> homeserverUrl = JsonField.missing();
        private UUID id;
        private String name;
        private UUID passwordSecretId;
        private MatrixBotPreset preset;
        private UUID recoveryKeySecretId;
        private MatrixBotStatusDto status;
        private OffsetDateTime updatedAt;
        private String userId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code allow_unencrypted_rooms} property.
         *
         * @param allowUnencryptedRooms the value
         * @return this builder
         */
        public Builder allowUnencryptedRooms(Boolean allowUnencryptedRooms) {
            this.allowUnencryptedRooms = allowUnencryptedRooms;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * Generic preset only.
         *
         * @param homeserverUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder homeserverUrl(String homeserverUrl) {
            this.homeserverUrl = JsonField.ofNullable(homeserverUrl);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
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
         * The {@code password_secret_id} property.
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
         * The {@code recovery_key_secret_id} property.
         *
         * @param recoveryKeySecretId the value
         * @return this builder
         */
        public Builder recoveryKeySecretId(UUID recoveryKeySecretId) {
            this.recoveryKeySecretId = recoveryKeySecretId;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(MatrixBotStatusDto status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * The bot's MXID.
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
         * The {@code MatrixBotDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MatrixBotDto build() {
            Utils.checkRequired(allowUnencryptedRooms, "allow_unencrypted_rooms");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(passwordSecretId, "password_secret_id");
            Utils.checkRequired(preset, "preset");
            Utils.checkRequired(recoveryKeySecretId, "recovery_key_secret_id");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(userId, "user_id");
            return new MatrixBotDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code MatrixBotDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MatrixBotDto fromJson(String json) {
        return Utils.parse(json, MatrixBotDto.class);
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
