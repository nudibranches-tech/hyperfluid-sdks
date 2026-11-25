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

/**
 * The bot and room of a Matrix channel.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MatrixChannelDto {
    @JsonProperty("bot_id")
    private UUID botId;

    @JsonProperty("bot_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> botName = JsonField.missing();

    @JsonProperty("room_id")
    private String roomId;

    @JsonProperty("room_label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> roomLabel = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MatrixChannelDto() {}

    private MatrixChannelDto(Builder builder) {
        this.botId = builder.botId;
        this.botName = builder.botName;
        this.roomId = builder.roomId;
        this.roomLabel = builder.roomLabel;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MatrixChannelDto}.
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
        builder.botId = botId;
        builder.botName = botName;
        builder.roomId = roomId;
        builder.roomLabel = roomLabel;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The bot's display name, <code>None</code> for a bot that no longer exists.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> botName() {
        return botName.asOptional();
    }

    /**
     * The room id the alerts are posted to.
     *
     * @return the value, never null
     */
    public String roomId() {
        return Utils.required(roomId, "room_id");
    }

    /**
     * The alias the room was named by, when it was, for display.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> roomLabel() {
        return roomLabel.asOptional();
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
        MatrixChannelDto that = (MatrixChannelDto) o;
        return Objects.equals(botId, that.botId)
                && Objects.equals(botName, that.botName)
                && Objects.equals(roomId, that.roomId)
                && Objects.equals(roomLabel, that.roomLabel)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(botId, botName, roomId, roomLabel, additionalProperties);
    }

    @Override
    public String toString() {
        return "MatrixChannelDto{"
                + "botId="
                + botId
                + ", botName="
                + botName
                + ", roomId="
                + roomId
                + ", roomLabel="
                + roomLabel
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MatrixChannelDto}. */
    public static final class Builder {
        private UUID botId;
        private JsonField<String> botName = JsonField.missing();
        private String roomId;
        private JsonField<String> roomLabel = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The bot's display name, <code>None</code> for a bot that no longer exists.
         *
         * @param botName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder botName(String botName) {
            this.botName = JsonField.ofNullable(botName);
            return this;
        }

        /**
         * The room id the alerts are posted to.
         *
         * @param roomId the value
         * @return this builder
         */
        public Builder roomId(String roomId) {
            this.roomId = roomId;
            return this;
        }

        /**
         * The alias the room was named by, when it was, for display.
         *
         * @param roomLabel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder roomLabel(String roomLabel) {
            this.roomLabel = JsonField.ofNullable(roomLabel);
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
         * The {@code MatrixChannelDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MatrixChannelDto build() {
            Utils.checkRequired(botId, "bot_id");
            Utils.checkRequired(roomId, "room_id");
            return new MatrixChannelDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code MatrixChannelDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MatrixChannelDto fromJson(String json) {
        return Utils.parse(json, MatrixChannelDto.class);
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
