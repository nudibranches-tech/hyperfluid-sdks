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
 * An entry of the organization's egress list expired: the console removed it, and the items that
 * relied on it are proposed again.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressEntryExpiredLog {
    @JsonProperty("destination")
    private String destination;

    @JsonProperty("entry_key")
    private String entryKey;

    @JsonProperty("expired_at")
    private String expiredAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressEntryExpiredLog() {}

    private EgressEntryExpiredLog(Builder builder) {
        this.destination = builder.destination;
        this.entryKey = builder.entryKey;
        this.expiredAt = builder.expiredAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressEntryExpiredLog}.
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
        builder.expiredAt = expiredAt;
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
    public String expiredAt() {
        return Utils.required(expiredAt, "expired_at");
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
        EgressEntryExpiredLog that = (EgressEntryExpiredLog) o;
        return Objects.equals(destination, that.destination)
                && Objects.equals(entryKey, that.entryKey)
                && Objects.equals(expiredAt, that.expiredAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(destination, entryKey, expiredAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressEntryExpiredLog{"
                + "destination="
                + destination
                + ", entryKey="
                + entryKey
                + ", expiredAt="
                + expiredAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressEntryExpiredLog}. */
    public static final class Builder {
        private String destination;
        private String entryKey;
        private String expiredAt;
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
         * @param expiredAt the value
         * @return this builder
         */
        public Builder expiredAt(String expiredAt) {
            this.expiredAt = expiredAt;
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
         * The {@code EgressEntryExpiredLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressEntryExpiredLog build() {
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(entryKey, "entry_key");
            Utils.checkRequired(expiredAt, "expired_at");
            return new EgressEntryExpiredLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressEntryExpiredLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressEntryExpiredLog fromJson(String json) {
        return Utils.parse(json, EgressEntryExpiredLog.class);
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
