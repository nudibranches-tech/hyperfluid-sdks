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

/**
 * The caller's temporary password for one database. The password itself is known to the client that
 * generated it, and to nobody else.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TemporaryPasswordInfo {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("max_minutes")
    private Integer maxMinutes;

    @JsonProperty("password_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> passwordId = JsonField.missing();

    @JsonProperty("state")
    private TemporaryPasswordState state;

    @JsonProperty("unavailable_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TemporaryPasswordUnavailableReason> unavailableReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TemporaryPasswordInfo() {}

    private TemporaryPasswordInfo(Builder builder) {
        this.available = builder.available;
        this.expiresAt = builder.expiresAt;
        this.maxMinutes = builder.maxMinutes;
        this.passwordId = builder.passwordId;
        this.state = builder.state;
        this.unavailableReason = builder.unavailableReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TemporaryPasswordInfo}.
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
        builder.available = available;
        builder.expiresAt = expiresAt;
        builder.maxMinutes = maxMinutes;
        builder.passwordId = passwordId;
        builder.state = state;
        builder.unavailableReason = unavailableReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether one can be asked for: <code>false</code> comes with a reason.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * When it ends, or ended, by itself.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The longest one may last, in minutes (0: none).
     *
     * @return the value, never null
     */
    public Integer maxMinutes() {
        return Utils.required(maxMinutes, "max_minutes");
    }

    /**
     * The <code>password_id</code> it was asked for with: a client that made one can tell that
     * another one took its place.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> passwordId() {
        return passwordId.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public TemporaryPasswordState state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code unavailable_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TemporaryPasswordUnavailableReason> unavailableReason() {
        return unavailableReason.asOptional();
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
        TemporaryPasswordInfo that = (TemporaryPasswordInfo) o;
        return Objects.equals(available, that.available)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(maxMinutes, that.maxMinutes)
                && Objects.equals(passwordId, that.passwordId)
                && Objects.equals(state, that.state)
                && Objects.equals(unavailableReason, that.unavailableReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                expiresAt,
                maxMinutes,
                passwordId,
                state,
                unavailableReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TemporaryPasswordInfo{"
                + "available="
                + available
                + ", expiresAt="
                + expiresAt
                + ", maxMinutes="
                + maxMinutes
                + ", passwordId="
                + passwordId
                + ", state="
                + state
                + ", unavailableReason="
                + unavailableReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TemporaryPasswordInfo}. */
    public static final class Builder {
        private Boolean available;
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private Integer maxMinutes;
        private JsonField<UUID> passwordId = JsonField.missing();
        private TemporaryPasswordState state;
        private JsonField<TemporaryPasswordUnavailableReason> unavailableReason =
                JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether one can be asked for: <code>false</code> comes with a reason.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * When it ends, or ended, by itself.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The longest one may last, in minutes (0: none).
         *
         * @param maxMinutes the value
         * @return this builder
         */
        public Builder maxMinutes(Integer maxMinutes) {
            this.maxMinutes = maxMinutes;
            return this;
        }

        /**
         * The <code>password_id</code> it was asked for with: a client that made one can tell that
         * another one took its place.
         *
         * @param passwordId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder passwordId(UUID passwordId) {
            this.passwordId = JsonField.ofNullable(passwordId);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(TemporaryPasswordState state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code unavailable_reason} property.
         *
         * @param unavailableReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unavailableReason(TemporaryPasswordUnavailableReason unavailableReason) {
            this.unavailableReason = JsonField.ofNullable(unavailableReason);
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
         * The {@code TemporaryPasswordInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TemporaryPasswordInfo build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(maxMinutes, "max_minutes");
            Utils.checkRequired(state, "state");
            return new TemporaryPasswordInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code TemporaryPasswordInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TemporaryPasswordInfo fromJson(String json) {
        return Utils.parse(json, TemporaryPasswordInfo.class);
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
