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

/**
 * One of the caller's sessions an app is signed in through.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ConnectedAppSession {
    @JsonProperty("current")
    private Boolean current;

    @JsonProperty("id")
    private String id;

    @JsonProperty("ip_address")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ipAddress = JsonField.missing();

    @JsonProperty("last_access_at")
    private OffsetDateTime lastAccessAt;

    @JsonProperty("shared_with")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SessionSharedWith> sharedWith = JsonField.missing();

    @JsonProperty("started_at")
    private OffsetDateTime startedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ConnectedAppSession() {}

    private ConnectedAppSession(Builder builder) {
        this.current = builder.current;
        this.id = builder.id;
        this.ipAddress = builder.ipAddress;
        this.lastAccessAt = builder.lastAccessAt;
        this.sharedWith = builder.sharedWith;
        this.startedAt = builder.startedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ConnectedAppSession}.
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
        builder.current = current;
        builder.id = id;
        builder.ipAddress = ipAddress;
        builder.lastAccessAt = lastAccessAt;
        builder.sharedWith = sharedWith;
        builder.startedAt = startedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The session the request was made from.
     *
     * @return the value, never null
     */
    public Boolean current() {
        return Utils.required(current, "current");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code ip_address} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ipAddress() {
        return ipAddress.asOptional();
    }

    /**
     * The {@code last_access_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastAccessAt() {
        return Utils.required(lastAccessAt, "last_access_at");
    }

    /**
     * The {@code shared_with} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SessionSharedWith> sharedWith() {
        return sharedWith.asOptional();
    }

    /**
     * The {@code started_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime startedAt() {
        return Utils.required(startedAt, "started_at");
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
        ConnectedAppSession that = (ConnectedAppSession) o;
        return Objects.equals(current, that.current)
                && Objects.equals(id, that.id)
                && Objects.equals(ipAddress, that.ipAddress)
                && Objects.equals(lastAccessAt, that.lastAccessAt)
                && Objects.equals(sharedWith, that.sharedWith)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                current, id, ipAddress, lastAccessAt, sharedWith, startedAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "ConnectedAppSession{"
                + "current="
                + current
                + ", id="
                + id
                + ", ipAddress="
                + ipAddress
                + ", lastAccessAt="
                + lastAccessAt
                + ", sharedWith="
                + sharedWith
                + ", startedAt="
                + startedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ConnectedAppSession}. */
    public static final class Builder {
        private Boolean current;
        private String id;
        private JsonField<String> ipAddress = JsonField.missing();
        private OffsetDateTime lastAccessAt;
        private JsonField<SessionSharedWith> sharedWith = JsonField.missing();
        private OffsetDateTime startedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The session the request was made from.
         *
         * @param current the value
         * @return this builder
         */
        public Builder current(Boolean current) {
            this.current = current;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code ip_address} property.
         *
         * @param ipAddress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ipAddress(String ipAddress) {
            this.ipAddress = JsonField.ofNullable(ipAddress);
            return this;
        }

        /**
         * The {@code last_access_at} property.
         *
         * @param lastAccessAt the value
         * @return this builder
         */
        public Builder lastAccessAt(OffsetDateTime lastAccessAt) {
            this.lastAccessAt = lastAccessAt;
            return this;
        }

        /**
         * The {@code shared_with} property.
         *
         * @param sharedWith the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sharedWith(SessionSharedWith sharedWith) {
            this.sharedWith = JsonField.ofNullable(sharedWith);
            return this;
        }

        /**
         * The {@code started_at} property.
         *
         * @param startedAt the value
         * @return this builder
         */
        public Builder startedAt(OffsetDateTime startedAt) {
            this.startedAt = startedAt;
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
         * The {@code ConnectedAppSession}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ConnectedAppSession build() {
            Utils.checkRequired(current, "current");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(lastAccessAt, "last_access_at");
            Utils.checkRequired(startedAt, "started_at");
            return new ConnectedAppSession(this);
        }
    }

    /**
     * Parse {@code json} as {@code ConnectedAppSession}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ConnectedAppSession fromJson(String json) {
        return Utils.parse(json, ConnectedAppSession.class);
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
