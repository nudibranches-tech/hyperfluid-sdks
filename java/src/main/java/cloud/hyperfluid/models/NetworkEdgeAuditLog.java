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
import java.util.UUID;

/**
 * Audit payload for an edge of the network map that was cut or restored (#5723), by an organization
 * member from the console or a platform administrator from the cockpit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NetworkEdgeAuditLog {
    @JsonProperty("actor")
    private String actor;

    @JsonProperty("declaration_kind")
    private String declarationKind;

    @JsonProperty("declaration_name")
    private String declarationName;

    @JsonProperty("destination")
    private String destination;

    @JsonProperty("edge_id")
    private UUID edgeId;

    @JsonProperty("harbor")
    private String harbor;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("owner")
    private String owner;

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("protocol")
    private String protocol;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("source")
    private String source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NetworkEdgeAuditLog() {}

    private NetworkEdgeAuditLog(Builder builder) {
        this.actor = builder.actor;
        this.declarationKind = builder.declarationKind;
        this.declarationName = builder.declarationName;
        this.destination = builder.destination;
        this.edgeId = builder.edgeId;
        this.harbor = builder.harbor;
        this.harborId = builder.harborId;
        this.owner = builder.owner;
        this.port = builder.port;
        this.protocol = builder.protocol;
        this.reason = builder.reason;
        this.resourceId = builder.resourceId;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NetworkEdgeAuditLog}.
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
        builder.actor = actor;
        builder.declarationKind = declarationKind;
        builder.declarationName = declarationName;
        builder.destination = destination;
        builder.edgeId = edgeId;
        builder.harbor = harbor;
        builder.harborId = harborId;
        builder.owner = owner;
        builder.port = port;
        builder.protocol = protocol;
        builder.reason = reason;
        builder.resourceId = resourceId;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The principal: <code>user:&lt;uuid&gt;</code>, <code>service_account:&lt;uuid&gt;</code> or
     * <code>platform_admin:&lt;subject&gt;</code>.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The declaration the cut was written to: <code>service_link</code>, <code>public_ingress
     * </code> or <code>internet_egress</code>.
     *
     * @return the value, never null
     */
    public String declarationKind() {
        return Utils.required(declarationKind, "declaration_kind");
    }

    /**
     * The object that carries it: the service link, or the <code>ContainerApp</code>.
     *
     * @return the value, never null
     */
    public String declarationName() {
        return Utils.required(declarationName, "declaration_name");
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
     * The stored edge the caller acted on.
     *
     * @return the value, never null
     */
    public UUID edgeId() {
        return Utils.required(edgeId, "edge_id");
    }

    /**
     * The {@code harbor} property.
     *
     * @return the value, never null
     */
    public String harbor() {
        return Utils.required(harbor, "harbor");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * <code>organization</code> or <code>platform</code>: whose lock the cut is.
     *
     * @return the value, never null
     */
    public String owner() {
        return Utils.required(owner, "owner");
    }

    /**
     * The destination port, <code>None</code> for a protocol without one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> port() {
        return port.asOptional();
    }

    /**
     * The {@code protocol} property.
     *
     * @return the value, never null
     */
    public String protocol() {
        return Utils.required(protocol, "protocol");
    }

    /**
     * Why, as the caller wrote it.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * <code>&lt;harbor_slug&gt;/&lt;declaring object name&gt;</code>, named <code>resource_id
     * </code> so the audit-log API's <code>event-&gt;'data'-&gt;&gt;'resource_id'</code> filter
     * reaches this event.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The edge's peers, as the map keys them.
     *
     * @return the value, never null
     */
    public String source() {
        return Utils.required(source, "source");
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
        NetworkEdgeAuditLog that = (NetworkEdgeAuditLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(declarationKind, that.declarationKind)
                && Objects.equals(declarationName, that.declarationName)
                && Objects.equals(destination, that.destination)
                && Objects.equals(edgeId, that.edgeId)
                && Objects.equals(harbor, that.harbor)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(owner, that.owner)
                && Objects.equals(port, that.port)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                declarationKind,
                declarationName,
                destination,
                edgeId,
                harbor,
                harborId,
                owner,
                port,
                protocol,
                reason,
                resourceId,
                source,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NetworkEdgeAuditLog{"
                + "actor="
                + actor
                + ", declarationKind="
                + declarationKind
                + ", declarationName="
                + declarationName
                + ", destination="
                + destination
                + ", edgeId="
                + edgeId
                + ", harbor="
                + harbor
                + ", harborId="
                + harborId
                + ", owner="
                + owner
                + ", port="
                + port
                + ", protocol="
                + protocol
                + ", reason="
                + reason
                + ", resourceId="
                + resourceId
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NetworkEdgeAuditLog}. */
    public static final class Builder {
        private String actor;
        private String declarationKind;
        private String declarationName;
        private String destination;
        private UUID edgeId;
        private String harbor;
        private UUID harborId;
        private String owner;
        private JsonField<Integer> port = JsonField.missing();
        private String protocol;
        private String reason;
        private String resourceId;
        private String source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The principal: <code>user:&lt;uuid&gt;</code>, <code>service_account:&lt;uuid&gt;</code>
         * or <code>platform_admin:&lt;subject&gt;</code>.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The declaration the cut was written to: <code>service_link</code>, <code>public_ingress
         * </code> or <code>internet_egress</code>.
         *
         * @param declarationKind the value
         * @return this builder
         */
        public Builder declarationKind(String declarationKind) {
            this.declarationKind = declarationKind;
            return this;
        }

        /**
         * The object that carries it: the service link, or the <code>ContainerApp</code>.
         *
         * @param declarationName the value
         * @return this builder
         */
        public Builder declarationName(String declarationName) {
            this.declarationName = declarationName;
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
         * The stored edge the caller acted on.
         *
         * @param edgeId the value
         * @return this builder
         */
        public Builder edgeId(UUID edgeId) {
            this.edgeId = edgeId;
            return this;
        }

        /**
         * The {@code harbor} property.
         *
         * @param harbor the value
         * @return this builder
         */
        public Builder harbor(String harbor) {
            this.harbor = harbor;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * <code>organization</code> or <code>platform</code>: whose lock the cut is.
         *
         * @param owner the value
         * @return this builder
         */
        public Builder owner(String owner) {
            this.owner = owner;
            return this;
        }

        /**
         * The destination port, <code>None</code> for a protocol without one.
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
         * @param protocol the value
         * @return this builder
         */
        public Builder protocol(String protocol) {
            this.protocol = protocol;
            return this;
        }

        /**
         * Why, as the caller wrote it.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * <code>&lt;harbor_slug&gt;/&lt;declaring object name&gt;</code>, named <code>resource_id
         * </code> so the audit-log API's <code>event-&gt;'data'-&gt;&gt;'resource_id'</code> filter
         * reaches this event.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The edge's peers, as the map keys them.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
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
         * The {@code NetworkEdgeAuditLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NetworkEdgeAuditLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(declarationKind, "declaration_kind");
            Utils.checkRequired(declarationName, "declaration_name");
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(edgeId, "edge_id");
            Utils.checkRequired(harbor, "harbor");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(owner, "owner");
            Utils.checkRequired(protocol, "protocol");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(source, "source");
            return new NetworkEdgeAuditLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code NetworkEdgeAuditLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NetworkEdgeAuditLog fromJson(String json) {
        return Utils.parse(json, NetworkEdgeAuditLog.class);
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
