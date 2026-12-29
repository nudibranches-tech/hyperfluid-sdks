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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * An entry of the organization's egress list expires soon; the list's managers were told.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressEntryExpiringLog {
    @JsonProperty("destination")
    private String destination;

    @JsonProperty("entry_key")
    private String entryKey;

    @JsonProperty("expires_at")
    private String expiresAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressEntryExpiringLog() {}

    private EgressEntryExpiringLog(Builder builder) {
        this.destination = builder.destination;
        this.entryKey = builder.entryKey;
        this.expiresAt = builder.expiresAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressEntryExpiringLog}.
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
        builder.destination = destination;
        builder.entryKey = entryKey;
        builder.expiresAt = expiresAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Display form of the entry (<code>example.com:443/TCP</code>, or the platform rule's name).
     *
     * @return the value, never null
     */
    public String destination() {
        return Utils.required(destination, "destination");
    }

    /**
     * <code>platform-rule:&lt;name&gt;</code> for a reference, else the item key of the rule.
     *
     * @return the value, never null
     */
    public String entryKey() {
        return Utils.required(entryKey, "entry_key");
    }

    /**
     * RFC 3339.
     *
     * @return the value, never null
     */
    public String expiresAt() {
        return Utils.required(expiresAt, "expires_at");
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
        EgressEntryExpiringLog that = (EgressEntryExpiringLog) o;
        return Objects.equals(destination, that.destination)
                && Objects.equals(entryKey, that.entryKey)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(destination, entryKey, expiresAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressEntryExpiringLog{"
                + "destination="
                + destination
                + ", entryKey="
                + entryKey
                + ", expiresAt="
                + expiresAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressEntryExpiringLog}. */
    public static final class Builder {
        private String destination;
        private String entryKey;
        private String expiresAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Display form of the entry (<code>example.com:443/TCP</code>, or the platform rule's
         * name).
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        /**
         * <code>platform-rule:&lt;name&gt;</code> for a reference, else the item key of the rule.
         *
         * @param entryKey the value
         * @return this builder
         */
        public Builder entryKey(String entryKey) {
            this.entryKey = entryKey;
            return this;
        }

        /**
         * RFC 3339.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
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
         * The {@code EgressEntryExpiringLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressEntryExpiringLog build() {
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(entryKey, "entry_key");
            Utils.checkRequired(expiresAt, "expires_at");
            return new EgressEntryExpiringLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressEntryExpiringLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressEntryExpiringLog fromJson(String json) {
        return Utils.parse(json, EgressEntryExpiringLog.class);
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
