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

/**
 * One foreign row: exactly what the operator publishes (D8), plus the verdict.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ForeignAirflowConnectionResponse {
    @JsonProperty("conn_id")
    private String connId;

    @JsonProperty("conn_type")
    private String connType;

    @JsonProperty("host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> host = JsonField.missing();

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("reachability")
    private ForeignConnectionReachability reachability;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ForeignAirflowConnectionResponse() {}

    private ForeignAirflowConnectionResponse(Builder builder) {
        this.connId = builder.connId;
        this.connType = builder.connType;
        this.host = builder.host;
        this.port = builder.port;
        this.reachability = builder.reachability;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ForeignAirflowConnectionResponse}.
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
        builder.connId = connId;
        builder.connType = connType;
        builder.host = host;
        builder.port = port;
        builder.reachability = reachability;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code conn_id} property.
     *
     * @return the value, never null
     */
    public String connId() {
        return Utils.required(connId, "conn_id");
    }

    /**
     * The {@code conn_type} property.
     *
     * @return the value, never null
     */
    public String connType() {
        return Utils.required(connType, "conn_type");
    }

    /**
     * The {@code host} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> host() {
        return host.asOptional();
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
     * The {@code reachability} property.
     *
     * @return the value, never null
     */
    public ForeignConnectionReachability reachability() {
        return Utils.required(reachability, "reachability");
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
        ForeignAirflowConnectionResponse that = (ForeignAirflowConnectionResponse) o;
        return Objects.equals(connId, that.connId)
                && Objects.equals(connType, that.connType)
                && Objects.equals(host, that.host)
                && Objects.equals(port, that.port)
                && Objects.equals(reachability, that.reachability)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(connId, connType, host, port, reachability, additionalProperties);
    }

    @Override
    public String toString() {
        return "ForeignAirflowConnectionResponse{"
                + "connId="
                + connId
                + ", connType="
                + connType
                + ", host="
                + host
                + ", port="
                + port
                + ", reachability="
                + reachability
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ForeignAirflowConnectionResponse}. */
    public static final class Builder {
        private String connId;
        private String connType;
        private JsonField<String> host = JsonField.missing();
        private JsonField<Integer> port = JsonField.missing();
        private ForeignConnectionReachability reachability;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code conn_id} property.
         *
         * @param connId the value
         * @return this builder
         */
        public Builder connId(String connId) {
            this.connId = connId;
            return this;
        }

        /**
         * The {@code conn_type} property.
         *
         * @param connType the value
         * @return this builder
         */
        public Builder connType(String connType) {
            this.connType = connType;
            return this;
        }

        /**
         * The {@code host} property.
         *
         * @param host the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder host(String host) {
            this.host = JsonField.ofNullable(host);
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
         * The {@code reachability} property.
         *
         * @param reachability the value
         * @return this builder
         */
        public Builder reachability(ForeignConnectionReachability reachability) {
            this.reachability = reachability;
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
         * The {@code ForeignAirflowConnectionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ForeignAirflowConnectionResponse build() {
            Utils.checkRequired(connId, "conn_id");
            Utils.checkRequired(connType, "conn_type");
            Utils.checkRequired(reachability, "reachability");
            return new ForeignAirflowConnectionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ForeignAirflowConnectionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ForeignAirflowConnectionResponse fromJson(String json) {
        return Utils.parse(json, ForeignAirflowConnectionResponse.class);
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
