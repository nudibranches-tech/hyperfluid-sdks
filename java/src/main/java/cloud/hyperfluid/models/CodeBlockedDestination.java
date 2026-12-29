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
 * A destination the sandbox's egress policy refused.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeBlockedDestination {
    @JsonProperty("count")
    private Long count;

    @JsonProperty("destination")
    private String destination;

    @JsonProperty("last_seen")
    private OffsetDateTime lastSeen;

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeBlockedDestination() {}

    private CodeBlockedDestination(Builder builder) {
        this.count = builder.count;
        this.destination = builder.destination;
        this.lastSeen = builder.lastSeen;
        this.port = builder.port;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeBlockedDestination}.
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
        builder.count = count;
        builder.destination = destination;
        builder.lastSeen = lastSeen;
        builder.port = port;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code count} property.
     *
     * @return the value, never null
     */
    public Long count() {
        return Utils.required(count, "count");
    }

    /**
     * A host name when DNS revealed it, else an address or a network identity.
     *
     * @return the value, never null
     */
    public String destination() {
        return Utils.required(destination, "destination");
    }

    /**
     * The {@code last_seen} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastSeen() {
        return Utils.required(lastSeen, "last_seen");
    }

    /**
     * The {@code port} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> port() {
        return port.asOptional();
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
        CodeBlockedDestination that = (CodeBlockedDestination) o;
        return Objects.equals(count, that.count)
                && Objects.equals(destination, that.destination)
                && Objects.equals(lastSeen, that.lastSeen)
                && Objects.equals(port, that.port)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(count, destination, lastSeen, port, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeBlockedDestination{"
                + "count="
                + count
                + ", destination="
                + destination
                + ", lastSeen="
                + lastSeen
                + ", port="
                + port
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeBlockedDestination}. */
    public static final class Builder {
        private Long count;
        private String destination;
        private OffsetDateTime lastSeen;
        private JsonField<Integer> port = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code count} property.
         *
         * @param count the value
         * @return this builder
         */
        public Builder count(Long count) {
            this.count = count;
            return this;
        }

        /**
         * A host name when DNS revealed it, else an address or a network identity.
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        /**
         * The {@code last_seen} property.
         *
         * @param lastSeen the value
         * @return this builder
         */
        public Builder lastSeen(OffsetDateTime lastSeen) {
            this.lastSeen = lastSeen;
            return this;
        }

        /**
         * The {@code port} property.
         *
         * @param port the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = JsonField.ofNullable(port);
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
         * The {@code CodeBlockedDestination}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeBlockedDestination build() {
            Utils.checkRequired(count, "count");
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(lastSeen, "last_seen");
            return new CodeBlockedDestination(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeBlockedDestination}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeBlockedDestination fromJson(String json) {
        return Utils.parse(json, CodeBlockedDestination.class);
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
