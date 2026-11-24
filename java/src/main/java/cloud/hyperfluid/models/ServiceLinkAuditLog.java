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
import java.util.Optional;
import java.util.UUID;

/**
 * Audit payload for a service link created or deleted through the console. The actor is the
 * enclosing request's <code>oauth_id</code>; <code>actor_kind</code> says whether that is a <code>
 * user</code> or a <code>service_account</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceLinkAuditLog {
    @JsonProperty("actor_kind")
    private String actorKind;

    @JsonProperty("consumer")
    private ServiceLinkAuditEndpoint consumer;

    @JsonProperty("harbor")
    private String harbor;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("link")
    private String link;

    @JsonProperty("ports")
    private List<String> ports;

    @JsonProperty("resolved_ports")
    private List<String> resolvedPorts;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("target")
    private ServiceLinkAuditEndpoint target;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceLinkAuditLog() {}

    private ServiceLinkAuditLog(Builder builder) {
        this.actorKind = builder.actorKind;
        this.consumer = builder.consumer;
        this.harbor = builder.harbor;
        this.harborId = builder.harborId;
        this.link = builder.link;
        this.ports = Utils.copyList(builder.ports);
        this.resolvedPorts = Utils.copyList(builder.resolvedPorts);
        this.resourceId = builder.resourceId;
        this.target = builder.target;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceLinkAuditLog}.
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
        builder.actorKind = actorKind;
        builder.consumer = consumer;
        builder.harbor = harbor;
        builder.harborId = harborId;
        builder.link = link;
        builder.ports = Utils.mutableList(ports);
        builder.resolvedPorts = Utils.mutableList(resolvedPorts);
        builder.resourceId = resourceId;
        builder.target = target;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>user</code> or <code>service_account</code>.
     *
     * @return the value, never null
     */
    public String actorKind() {
        return Utils.required(actorKind, "actor_kind");
    }

    /**
     * The {@code consumer} property.
     *
     * @return the value, never null
     */
    public ServiceLinkAuditEndpoint consumer() {
        return Utils.required(consumer, "consumer");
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
     * The ServiceLink object name.
     *
     * @return the value, never null
     */
    public String link() {
        return Utils.required(link, "link");
    }

    /**
     * The ports the link names, as the creator asked for them: port names (<code>ssh</code>) for a
     * virtual machine target, <code>&lt;port&gt;/&lt;protocol&gt;</code> pairs otherwise. Empty
     * when the operator resolves the default.
     *
     * @return the value, never null
     */
    public List<String> ports() {
        return Utils.required(ports, "ports");
    }

    /**
     * What those ports resolved to when the event was recorded, as <code>
     * &lt;port&gt;/&lt;protocol&gt;</code>: against the target's declaration at create, and the
     * ports the link had opened at delete. A name can later be rebound to another number, so <code>
     * ports</code> alone does not say which port was opened.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> resolvedPorts() {
        return Optional.ofNullable(resolvedPorts);
    }

    /**
     * <code>&lt;harbor_slug&gt;/&lt;link_name&gt;</code>, named <code>resource_id</code> so the
     * audit-log API's <code>event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this
     * event.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code target} property.
     *
     * @return the value, never null
     */
    public ServiceLinkAuditEndpoint target() {
        return Utils.required(target, "target");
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
        ServiceLinkAuditLog that = (ServiceLinkAuditLog) o;
        return Objects.equals(actorKind, that.actorKind)
                && Objects.equals(consumer, that.consumer)
                && Objects.equals(harbor, that.harbor)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(link, that.link)
                && Objects.equals(ports, that.ports)
                && Objects.equals(resolvedPorts, that.resolvedPorts)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(target, that.target)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actorKind,
                consumer,
                harbor,
                harborId,
                link,
                ports,
                resolvedPorts,
                resourceId,
                target,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceLinkAuditLog{"
                + "actorKind="
                + actorKind
                + ", consumer="
                + consumer
                + ", harbor="
                + harbor
                + ", harborId="
                + harborId
                + ", link="
                + link
                + ", ports="
                + ports
                + ", resolvedPorts="
                + resolvedPorts
                + ", resourceId="
                + resourceId
                + ", target="
                + target
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceLinkAuditLog}. */
    public static final class Builder {
        private String actorKind;
        private ServiceLinkAuditEndpoint consumer;
        private String harbor;
        private UUID harborId;
        private String link;
        private List<String> ports;
        private List<String> resolvedPorts;
        private String resourceId;
        private ServiceLinkAuditEndpoint target;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>user</code> or <code>service_account</code>.
         *
         * @param actorKind the value
         * @return this builder
         */
        public Builder actorKind(String actorKind) {
            this.actorKind = actorKind;
            return this;
        }

        /**
         * The {@code consumer} property.
         *
         * @param consumer the value
         * @return this builder
         */
        public Builder consumer(ServiceLinkAuditEndpoint consumer) {
            this.consumer = consumer;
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
         * The ServiceLink object name.
         *
         * @param link the value
         * @return this builder
         */
        public Builder link(String link) {
            this.link = link;
            return this;
        }

        /**
         * The ports the link names, as the creator asked for them: port names (<code>ssh</code>)
         * for a virtual machine target, <code>&lt;port&gt;/&lt;protocol&gt;</code> pairs otherwise.
         * Empty when the operator resolves the default.
         *
         * @param ports the value
         * @return this builder
         */
        public Builder ports(List<String> ports) {
            this.ports = Utils.mutableList(ports);
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(String item) {
            if (this.ports == null) {
                this.ports = new ArrayList<>();
            }
            this.ports.add(item);
            return this;
        }

        /**
         * What those ports resolved to when the event was recorded, as <code>
         * &lt;port&gt;/&lt;protocol&gt;</code>: against the target's declaration at create, and the
         * ports the link had opened at delete. A name can later be rebound to another number, so
         * <code>ports</code> alone does not say which port was opened.
         *
         * @param resolvedPorts the value
         * @return this builder
         */
        public Builder resolvedPorts(List<String> resolvedPorts) {
            this.resolvedPorts = Utils.mutableList(resolvedPorts);
            return this;
        }

        /**
         * Adds an item to {@code resolved_ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResolvedPortsItem(String item) {
            if (this.resolvedPorts == null) {
                this.resolvedPorts = new ArrayList<>();
            }
            this.resolvedPorts.add(item);
            return this;
        }

        /**
         * <code>&lt;harbor_slug&gt;/&lt;link_name&gt;</code>, named <code>resource_id</code> so the
         * audit-log API's <code>event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this
         * event.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The {@code target} property.
         *
         * @param target the value
         * @return this builder
         */
        public Builder target(ServiceLinkAuditEndpoint target) {
            this.target = target;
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
         * The {@code ServiceLinkAuditLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceLinkAuditLog build() {
            Utils.checkRequired(actorKind, "actor_kind");
            Utils.checkRequired(consumer, "consumer");
            Utils.checkRequired(harbor, "harbor");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(link, "link");
            Utils.checkRequired(ports, "ports");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(target, "target");
            return new ServiceLinkAuditLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceLinkAuditLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceLinkAuditLog fromJson(String json) {
        return Utils.parse(json, ServiceLinkAuditLog.class);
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
