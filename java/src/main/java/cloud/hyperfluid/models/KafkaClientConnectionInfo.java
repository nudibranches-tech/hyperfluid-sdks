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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class KafkaClientConnectionInfo {
    @JsonProperty("audience")
    private String audience;

    @JsonProperty("bootstrap_servers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bootstrapServers = JsonField.missing();

    @JsonProperty("cluster_ca_available")
    private Boolean clusterCaAvailable;

    @JsonProperty("external_bootstrap_servers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalBootstrapServers = JsonField.missing();

    @JsonProperty("granted_topics")
    private List<String> grantedTopics;

    @JsonProperty("sasl_mechanism")
    private String saslMechanism;

    @JsonProperty("security_protocol")
    private String securityProtocol;

    @JsonProperty("token_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tokenEndpoint = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaClientConnectionInfo() {}

    private KafkaClientConnectionInfo(Builder builder) {
        this.audience = builder.audience;
        this.bootstrapServers = builder.bootstrapServers;
        this.clusterCaAvailable = builder.clusterCaAvailable;
        this.externalBootstrapServers = builder.externalBootstrapServers;
        this.grantedTopics = Utils.copyList(builder.grantedTopics);
        this.saslMechanism = builder.saslMechanism;
        this.securityProtocol = builder.securityProtocol;
        this.tokenEndpoint = builder.tokenEndpoint;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaClientConnectionInfo}.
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
        builder.audience = audience;
        builder.bootstrapServers = bootstrapServers;
        builder.clusterCaAvailable = clusterCaAvailable;
        builder.externalBootstrapServers = externalBootstrapServers;
        builder.grantedTopics = Utils.mutableList(grantedTopics);
        builder.saslMechanism = saslMechanism;
        builder.securityProtocol = securityProtocol;
        builder.tokenEndpoint = tokenEndpoint;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code audience} property.
     *
     * @return the value, never null
     */
    public String audience() {
        return Utils.required(audience, "audience");
    }

    /**
     * The in-cluster listener (<code>security_protocol</code>, <code>sasl_mechanism</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bootstrapServers() {
        return bootstrapServers.asOptional();
    }

    /**
     * The {@code cluster_ca_available} property.
     *
     * @return the value, never null
     */
    public Boolean clusterCaAvailable() {
        return Utils.required(clusterCaAvailable, "cluster_ca_available");
    }

    /**
     * The gateway listener, when the cluster has external access (TLS: <code>SASL_SSL</code> with
     * the cluster CA, same SASL mechanism).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalBootstrapServers() {
        return externalBootstrapServers.asOptional();
    }

    /**
     * Topics the client may use: a prefixed grant ends with <code>*</code>, full access is <code>*
     * </code>.
     *
     * @return the value, never null
     */
    public List<String> grantedTopics() {
        return Utils.required(grantedTopics, "granted_topics");
    }

    /**
     * The {@code sasl_mechanism} property.
     *
     * @return the value, never null
     */
    public String saslMechanism() {
        return Utils.required(saslMechanism, "sasl_mechanism");
    }

    /**
     * The {@code security_protocol} property.
     *
     * @return the value, never null
     */
    public String securityProtocol() {
        return Utils.required(securityProtocol, "security_protocol");
    }

    /**
     * Absent while the client's credentials are not stored yet.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tokenEndpoint() {
        return tokenEndpoint.asOptional();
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
        KafkaClientConnectionInfo that = (KafkaClientConnectionInfo) o;
        return Objects.equals(audience, that.audience)
                && Objects.equals(bootstrapServers, that.bootstrapServers)
                && Objects.equals(clusterCaAvailable, that.clusterCaAvailable)
                && Objects.equals(externalBootstrapServers, that.externalBootstrapServers)
                && Objects.equals(grantedTopics, that.grantedTopics)
                && Objects.equals(saslMechanism, that.saslMechanism)
                && Objects.equals(securityProtocol, that.securityProtocol)
                && Objects.equals(tokenEndpoint, that.tokenEndpoint)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                audience,
                bootstrapServers,
                clusterCaAvailable,
                externalBootstrapServers,
                grantedTopics,
                saslMechanism,
                securityProtocol,
                tokenEndpoint,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaClientConnectionInfo{"
                + "audience="
                + audience
                + ", bootstrapServers="
                + bootstrapServers
                + ", clusterCaAvailable="
                + clusterCaAvailable
                + ", externalBootstrapServers="
                + externalBootstrapServers
                + ", grantedTopics="
                + grantedTopics
                + ", saslMechanism="
                + saslMechanism
                + ", securityProtocol="
                + securityProtocol
                + ", tokenEndpoint="
                + tokenEndpoint
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaClientConnectionInfo}. */
    public static final class Builder {
        private String audience;
        private JsonField<String> bootstrapServers = JsonField.missing();
        private Boolean clusterCaAvailable;
        private JsonField<String> externalBootstrapServers = JsonField.missing();
        private List<String> grantedTopics;
        private String saslMechanism;
        private String securityProtocol;
        private JsonField<String> tokenEndpoint = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code audience} property.
         *
         * @param audience the value
         * @return this builder
         */
        public Builder audience(String audience) {
            this.audience = audience;
            return this;
        }

        /**
         * The in-cluster listener (<code>security_protocol</code>, <code>sasl_mechanism</code>).
         *
         * @param bootstrapServers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bootstrapServers(String bootstrapServers) {
            this.bootstrapServers = JsonField.ofNullable(bootstrapServers);
            return this;
        }

        /**
         * The {@code cluster_ca_available} property.
         *
         * @param clusterCaAvailable the value
         * @return this builder
         */
        public Builder clusterCaAvailable(Boolean clusterCaAvailable) {
            this.clusterCaAvailable = clusterCaAvailable;
            return this;
        }

        /**
         * The gateway listener, when the cluster has external access (TLS: <code>SASL_SSL</code>
         * with the cluster CA, same SASL mechanism).
         *
         * @param externalBootstrapServers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalBootstrapServers(String externalBootstrapServers) {
            this.externalBootstrapServers = JsonField.ofNullable(externalBootstrapServers);
            return this;
        }

        /**
         * Topics the client may use: a prefixed grant ends with <code>*</code>, full access is
         * <code>*</code>.
         *
         * @param grantedTopics the value
         * @return this builder
         */
        public Builder grantedTopics(List<String> grantedTopics) {
            this.grantedTopics = Utils.mutableList(grantedTopics);
            return this;
        }

        /**
         * Adds an item to {@code granted_topics}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantedTopicsItem(String item) {
            if (this.grantedTopics == null) {
                this.grantedTopics = new ArrayList<>();
            }
            this.grantedTopics.add(item);
            return this;
        }

        /**
         * The {@code sasl_mechanism} property.
         *
         * @param saslMechanism the value
         * @return this builder
         */
        public Builder saslMechanism(String saslMechanism) {
            this.saslMechanism = saslMechanism;
            return this;
        }

        /**
         * The {@code security_protocol} property.
         *
         * @param securityProtocol the value
         * @return this builder
         */
        public Builder securityProtocol(String securityProtocol) {
            this.securityProtocol = securityProtocol;
            return this;
        }

        /**
         * Absent while the client's credentials are not stored yet.
         *
         * @param tokenEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokenEndpoint(String tokenEndpoint) {
            this.tokenEndpoint = JsonField.ofNullable(tokenEndpoint);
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
         * The {@code KafkaClientConnectionInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaClientConnectionInfo build() {
            Utils.checkRequired(audience, "audience");
            Utils.checkRequired(clusterCaAvailable, "cluster_ca_available");
            Utils.checkRequired(grantedTopics, "granted_topics");
            Utils.checkRequired(saslMechanism, "sasl_mechanism");
            Utils.checkRequired(securityProtocol, "security_protocol");
            return new KafkaClientConnectionInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaClientConnectionInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaClientConnectionInfo fromJson(String json) {
        return Utils.parse(json, KafkaClientConnectionInfo.class);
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
