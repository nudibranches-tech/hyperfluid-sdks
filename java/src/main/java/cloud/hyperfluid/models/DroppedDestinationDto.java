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
public final class DroppedDestinationDto {
    @JsonProperty("count")
    private Long count;

    @JsonProperty("destination")
    private String destination;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("last_seen")
    private String lastSeen;

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("protocol")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> protocol = JsonField.missing();

    @JsonProperty("resource_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceKind = JsonField.missing();

    @JsonProperty("resource_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DroppedDestinationDto() {}

    private DroppedDestinationDto(Builder builder) {
        this.count = builder.count;
        this.destination = builder.destination;
        this.kind = builder.kind;
        this.lastSeen = builder.lastSeen;
        this.port = builder.port;
        this.protocol = builder.protocol;
        this.resourceKind = builder.resourceKind;
        this.resourceName = builder.resourceName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DroppedDestinationDto}.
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
        builder.kind = kind;
        builder.lastSeen = lastSeen;
        builder.port = port;
        builder.protocol = protocol;
        builder.resourceKind = resourceKind;
        builder.resourceName = resourceName;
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
     * The {@code destination} property.
     *
     * @return the value, never null
     */
    public String destination() {
        return Utils.required(destination, "destination");
    }

    /**
     * <code>fqdn</code> | <code>cidr</code>.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code last_seen} property.
     *
     * @return the value, never null
     */
    public String lastSeen() {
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
     * The {@code protocol} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> protocol() {
        return protocol.asOptional();
    }

    /**
     * The {@code resource_kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceKind() {
        return resourceKind.asOptional();
    }

    /**
     * The {@code resource_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceName() {
        return resourceName.asOptional();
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
        DroppedDestinationDto that = (DroppedDestinationDto) o;
        return Objects.equals(count, that.count)
                && Objects.equals(destination, that.destination)
                && Objects.equals(kind, that.kind)
                && Objects.equals(lastSeen, that.lastSeen)
                && Objects.equals(port, that.port)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(resourceName, that.resourceName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                count,
                destination,
                kind,
                lastSeen,
                port,
                protocol,
                resourceKind,
                resourceName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DroppedDestinationDto{"
                + "count="
                + count
                + ", destination="
                + destination
                + ", kind="
                + kind
                + ", lastSeen="
                + lastSeen
                + ", port="
                + port
                + ", protocol="
                + protocol
                + ", resourceKind="
                + resourceKind
                + ", resourceName="
                + resourceName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DroppedDestinationDto}. */
    public static final class Builder {
        private Long count;
        private String destination;
        private String kind;
        private String lastSeen;
        private JsonField<Integer> port = JsonField.missing();
        private JsonField<String> protocol = JsonField.missing();
        private JsonField<String> resourceKind = JsonField.missing();
        private JsonField<String> resourceName = JsonField.missing();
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
         * The {@code destination} property.
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        /**
         * <code>fqdn</code> | <code>cidr</code>.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code last_seen} property.
         *
         * @param lastSeen the value
         * @return this builder
         */
        public Builder lastSeen(String lastSeen) {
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
         * The {@code protocol} property.
         *
         * @param protocol the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder protocol(String protocol) {
            this.protocol = JsonField.ofNullable(protocol);
            return this;
        }

        /**
         * The {@code resource_kind} property.
         *
         * @param resourceKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceKind(String resourceKind) {
            this.resourceKind = JsonField.ofNullable(resourceKind);
            return this;
        }

        /**
         * The {@code resource_name} property.
         *
         * @param resourceName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceName(String resourceName) {
            this.resourceName = JsonField.ofNullable(resourceName);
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
         * The {@code DroppedDestinationDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DroppedDestinationDto build() {
            Utils.checkRequired(count, "count");
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(lastSeen, "last_seen");
            return new DroppedDestinationDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code DroppedDestinationDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DroppedDestinationDto fromJson(String json) {
        return Utils.parse(json, DroppedDestinationDto.class);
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
