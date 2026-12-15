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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PoolActivityEvent {
    @JsonProperty("client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientId = JsonField.missing();

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("time")
    private Long time;

    @JsonProperty("user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PoolActivityEvent() {}

    private PoolActivityEvent(Builder builder) {
        this.clientId = builder.clientId;
        this.error = builder.error;
        this.kind = builder.kind;
        this.time = builder.time;
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PoolActivityEvent}.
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
        builder.clientId = clientId;
        builder.error = error;
        builder.kind = kind;
        builder.time = time;
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code client_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientId() {
        return clientId.asOptional();
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * Milliseconds since the epoch.
     *
     * @return the value, never null
     */
    public Long time() {
        return Utils.required(time, "time");
    }

    /**
     * The {@code user_id} property.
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
        PoolActivityEvent that = (PoolActivityEvent) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(error, that.error)
                && Objects.equals(kind, that.kind)
                && Objects.equals(time, that.time)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientId, error, kind, time, userId, additionalProperties);
    }

    @Override
    public String toString() {
        return "PoolActivityEvent{"
                + "clientId="
                + clientId
                + ", error="
                + error
                + ", kind="
                + kind
                + ", time="
                + time
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PoolActivityEvent}. */
    public static final class Builder {
        private JsonField<String> clientId = JsonField.missing();
        private JsonField<String> error = JsonField.missing();
        private String kind;
        private Long time;
        private JsonField<String> userId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code client_id} property.
         *
         * @param clientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = JsonField.ofNullable(clientId);
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Milliseconds since the epoch.
         *
         * @param time the value
         * @return this builder
         */
        public Builder time(Long time) {
            this.time = time;
            return this;
        }

        /**
         * The {@code user_id} property.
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
         * The {@code PoolActivityEvent}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PoolActivityEvent build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(time, "time");
            return new PoolActivityEvent(this);
        }
    }

    /**
     * Parse {@code json} as {@code PoolActivityEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PoolActivityEvent fromJson(String json) {
        return Utils.parse(json, PoolActivityEvent.class);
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
