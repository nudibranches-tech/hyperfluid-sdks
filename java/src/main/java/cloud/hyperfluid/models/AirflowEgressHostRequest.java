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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * One custom egress host: a public host name or IP literal, and the TCP ports task pods may open to
 * it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AirflowEgressHostRequest {
    @JsonProperty("host")
    private String host;

    @JsonProperty("ports")
    private List<Long> ports;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AirflowEgressHostRequest() {}

    private AirflowEgressHostRequest(Builder builder) {
        this.host = builder.host;
        this.ports = Utils.copyList(builder.ports);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AirflowEgressHostRequest}.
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
        builder.host = host;
        builder.ports = Utils.mutableList(ports);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A public host name or a public IP literal, without scheme, user, port or path. Wildcards are
     * refused.
     *
     * @return the value, never null
     */
    public String host() {
        return Utils.required(host, "host");
    }

    /**
     * 1 to 5 distinct TCP ports (1-65535), no ranges.
     *
     * @return the value, never null
     */
    public List<Long> ports() {
        return Utils.required(ports, "ports");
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
        AirflowEgressHostRequest that = (AirflowEgressHostRequest) o;
        return Objects.equals(host, that.host)
                && Objects.equals(ports, that.ports)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(host, ports, additionalProperties);
    }

    @Override
    public String toString() {
        return "AirflowEgressHostRequest{"
                + "host="
                + host
                + ", ports="
                + ports
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AirflowEgressHostRequest}. */
    public static final class Builder {
        private String host;
        private List<Long> ports;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A public host name or a public IP literal, without scheme, user, port or path. Wildcards
         * are refused.
         *
         * @param host the value
         * @return this builder
         */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /**
         * 1 to 5 distinct TCP ports (1-65535), no ranges.
         *
         * @param ports the value
         * @return this builder
         */
        public Builder ports(List<Long> ports) {
            this.ports = Utils.mutableList(ports);
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(Long item) {
            if (this.ports == null) {
                this.ports = new ArrayList<>();
            }
            this.ports.add(item);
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
         * The {@code AirflowEgressHostRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AirflowEgressHostRequest build() {
            Utils.checkRequired(host, "host");
            Utils.checkRequired(ports, "ports");
            return new AirflowEgressHostRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AirflowEgressHostRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AirflowEgressHostRequest fromJson(String json) {
        return Utils.parse(json, AirflowEgressHostRequest.class);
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
