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
 * One address of the database's primary. Poolers are never listed: they cannot carry this sign-in.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IdentityLoginEndpoint {
    @JsonProperty("host")
    private String host;

    @JsonProperty("kind")
    private IdentityLoginEndpointKind kind;

    @JsonProperty("port")
    private Integer port;

    @JsonProperty("tls_server_name")
    private String tlsServerName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IdentityLoginEndpoint() {}

    private IdentityLoginEndpoint(Builder builder) {
        this.host = builder.host;
        this.kind = builder.kind;
        this.port = builder.port;
        this.tlsServerName = builder.tlsServerName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IdentityLoginEndpoint}.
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
        builder.kind = kind;
        builder.port = port;
        builder.tlsServerName = tlsServerName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code host} property.
     *
     * @return the value, never null
     */
    public String host() {
        return Utils.required(host, "host");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public IdentityLoginEndpointKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code port} property.
     *
     * @return the value, never null
     */
    public Integer port() {
        return Utils.required(port, "port");
    }

    /**
     * The name the server's certificate carries: what <code>sslmode=verify-full</code> must check
     * whatever address is dialled.
     *
     * @return the value, never null
     */
    public String tlsServerName() {
        return Utils.required(tlsServerName, "tls_server_name");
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
        IdentityLoginEndpoint that = (IdentityLoginEndpoint) o;
        return Objects.equals(host, that.host)
                && Objects.equals(kind, that.kind)
                && Objects.equals(port, that.port)
                && Objects.equals(tlsServerName, that.tlsServerName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(host, kind, port, tlsServerName, additionalProperties);
    }

    @Override
    public String toString() {
        return "IdentityLoginEndpoint{"
                + "host="
                + host
                + ", kind="
                + kind
                + ", port="
                + port
                + ", tlsServerName="
                + tlsServerName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IdentityLoginEndpoint}. */
    public static final class Builder {
        private String host;
        private IdentityLoginEndpointKind kind;
        private Integer port;
        private String tlsServerName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code host} property.
         *
         * @param host the value
         * @return this builder
         */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(IdentityLoginEndpointKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code port} property.
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * The name the server's certificate carries: what <code>sslmode=verify-full</code> must
         * check whatever address is dialled.
         *
         * @param tlsServerName the value
         * @return this builder
         */
        public Builder tlsServerName(String tlsServerName) {
            this.tlsServerName = tlsServerName;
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
         * The {@code IdentityLoginEndpoint}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IdentityLoginEndpoint build() {
            Utils.checkRequired(host, "host");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(port, "port");
            Utils.checkRequired(tlsServerName, "tls_server_name");
            return new IdentityLoginEndpoint(this);
        }
    }

    /**
     * Parse {@code json} as {@code IdentityLoginEndpoint}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IdentityLoginEndpoint fromJson(String json) {
        return Utils.parse(json, IdentityLoginEndpoint.class);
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
