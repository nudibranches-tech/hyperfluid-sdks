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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What the operator reports about the bot's notifier, read live from its custom resource.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MatrixBotStatusDto {
    @JsonProperty("device_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> deviceId = JsonField.missing();

    @JsonProperty("last_event_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastEventAt = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("phase")
    private MatrixBotPhase phase;

    @JsonProperty("relogin_pending")
    private Boolean reloginPending;

    @JsonProperty("relogin_required")
    private Boolean reloginRequired;

    @JsonProperty("rooms")
    private List<MatrixBotRoomDto> rooms;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MatrixBotStatusDto() {}

    private MatrixBotStatusDto(Builder builder) {
        this.deviceId = builder.deviceId;
        this.lastEventAt = builder.lastEventAt;
        this.message = builder.message;
        this.phase = builder.phase;
        this.reloginPending = builder.reloginPending;
        this.reloginRequired = builder.reloginRequired;
        this.rooms = Utils.copyList(builder.rooms);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MatrixBotStatusDto}.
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
        builder.deviceId = deviceId;
        builder.lastEventAt = lastEventAt;
        builder.message = message;
        builder.phase = phase;
        builder.reloginPending = reloginPending;
        builder.reloginRequired = reloginRequired;
        builder.rooms = Utils.mutableList(rooms);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Matrix device the bot lives on, once its first login completed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> deviceId() {
        return deviceId.asOptional();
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
     * What the phase is about; names the action when a re-login is needed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public MatrixBotPhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * A re-login request is being served.
     *
     * @return the value, never null
     */
    public Boolean reloginPending() {
        return Utils.required(reloginPending, "relogin_pending");
    }

    /**
     * The session ended: <code>POST …/relogin</code> makes the bot log in again.
     *
     * @return the value, never null
     */
    public Boolean reloginRequired() {
        return Utils.required(reloginRequired, "relogin_required");
    }

    /**
     * The rooms the bot's channels name, and where the bot stands in each.
     *
     * @return the value, never null
     */
    public List<MatrixBotRoomDto> rooms() {
        return Utils.required(rooms, "rooms");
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
        MatrixBotStatusDto that = (MatrixBotStatusDto) o;
        return Objects.equals(deviceId, that.deviceId)
                && Objects.equals(lastEventAt, that.lastEventAt)
                && Objects.equals(message, that.message)
                && Objects.equals(phase, that.phase)
                && Objects.equals(reloginPending, that.reloginPending)
                && Objects.equals(reloginRequired, that.reloginRequired)
                && Objects.equals(rooms, that.rooms)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                deviceId,
                lastEventAt,
                message,
                phase,
                reloginPending,
                reloginRequired,
                rooms,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "MatrixBotStatusDto{"
                + "deviceId="
                + deviceId
                + ", lastEventAt="
                + lastEventAt
                + ", message="
                + message
                + ", phase="
                + phase
                + ", reloginPending="
                + reloginPending
                + ", reloginRequired="
                + reloginRequired
                + ", rooms="
                + rooms
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MatrixBotStatusDto}. */
    public static final class Builder {
        private JsonField<String> deviceId = JsonField.missing();
        private JsonField<OffsetDateTime> lastEventAt = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private MatrixBotPhase phase;
        private Boolean reloginPending;
        private Boolean reloginRequired;
        private List<MatrixBotRoomDto> rooms;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Matrix device the bot lives on, once its first login completed.
         *
         * @param deviceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deviceId(String deviceId) {
            this.deviceId = JsonField.ofNullable(deviceId);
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
         * What the phase is about; names the action when a re-login is needed.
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
         * @param phase the value
         * @return this builder
         */
        public Builder phase(MatrixBotPhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * A re-login request is being served.
         *
         * @param reloginPending the value
         * @return this builder
         */
        public Builder reloginPending(Boolean reloginPending) {
            this.reloginPending = reloginPending;
            return this;
        }

        /**
         * The session ended: <code>POST …/relogin</code> makes the bot log in again.
         *
         * @param reloginRequired the value
         * @return this builder
         */
        public Builder reloginRequired(Boolean reloginRequired) {
            this.reloginRequired = reloginRequired;
            return this;
        }

        /**
         * The rooms the bot's channels name, and where the bot stands in each.
         *
         * @param rooms the value
         * @return this builder
         */
        public Builder rooms(List<MatrixBotRoomDto> rooms) {
            this.rooms = Utils.mutableList(rooms);
            return this;
        }

        /**
         * Adds an item to {@code rooms}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRoomsItem(MatrixBotRoomDto item) {
            if (this.rooms == null) {
                this.rooms = new ArrayList<>();
            }
            this.rooms.add(item);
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
         * The {@code MatrixBotStatusDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MatrixBotStatusDto build() {
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(reloginPending, "relogin_pending");
            Utils.checkRequired(reloginRequired, "relogin_required");
            Utils.checkRequired(rooms, "rooms");
            return new MatrixBotStatusDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code MatrixBotStatusDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MatrixBotStatusDto fromJson(String json) {
        return Utils.parse(json, MatrixBotStatusDto.class);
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
