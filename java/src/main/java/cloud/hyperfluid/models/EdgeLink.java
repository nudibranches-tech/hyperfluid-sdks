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
 * The service link behind an edge.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EdgeLink {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("ports")
    private List<LinkPort> ports;

    @JsonProperty("ready")
    private Boolean ready;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EdgeLink() {}

    private EdgeLink(Builder builder) {
        this.createdAt = builder.createdAt;
        this.name = builder.name;
        this.ports = Utils.copyList(builder.ports);
        this.ready = builder.ready;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EdgeLink}.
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
        builder.createdAt = createdAt;
        builder.name = name;
        builder.ports = Utils.mutableList(ports);
        builder.ready = ready;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When the console first registered the link. A dropped edge last seen before it predates the
     * link.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * <code>None</code> when an end of the link is hidden from the caller: the name would spell it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The <code>(port, protocol)</code> pairs the link opens; empty until the operator resolved
     * them.
     *
     * @return the value, never null
     */
    public List<LinkPort> ports() {
        return Utils.required(ports, "ports");
    }

    /**
     * The operator reports the link ready.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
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
        EdgeLink that = (EdgeLink) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(name, that.name)
                && Objects.equals(ports, that.ports)
                && Objects.equals(ready, that.ready)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(createdAt, name, ports, ready, additionalProperties);
    }

    @Override
    public String toString() {
        return "EdgeLink{"
                + "createdAt="
                + createdAt
                + ", name="
                + name
                + ", ports="
                + ports
                + ", ready="
                + ready
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EdgeLink}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<String> name = JsonField.missing();
        private List<LinkPort> ports;
        private Boolean ready;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When the console first registered the link. A dropped edge last seen before it predates
         * the link.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <code>None</code> when an end of the link is hidden from the caller: the name would spell
         * it.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The <code>(port, protocol)</code> pairs the link opens; empty until the operator resolved
         * them.
         *
         * @param ports the value
         * @return this builder
         */
        public Builder ports(List<LinkPort> ports) {
            this.ports = Utils.mutableList(ports);
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(LinkPort item) {
            if (this.ports == null) {
                this.ports = new ArrayList<>();
            }
            this.ports.add(item);
            return this;
        }

        /**
         * The operator reports the link ready.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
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
         * The {@code EdgeLink}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EdgeLink build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(ports, "ports");
            Utils.checkRequired(ready, "ready");
            return new EdgeLink(this);
        }
    }

    /**
     * Parse {@code json} as {@code EdgeLink}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EdgeLink fromJson(String json) {
        return Utils.parse(json, EdgeLink.class);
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
