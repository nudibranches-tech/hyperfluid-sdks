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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NetworkNode {
    @JsonProperty("address")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> address = JsonField.missing();

    @JsonProperty("anonymous")
    private Boolean anonymous;

    @JsonProperty("cidr")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cidr = JsonField.missing();

    @JsonProperty("component")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> component = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("exposed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> exposed = JsonField.missing();

    @JsonProperty("fqdn")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> fqdn = JsonField.missing();

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("identity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> identity = JsonField.missing();

    @JsonProperty("kind")
    private NetworkNodeKind kind;

    @JsonProperty("label")
    private String label;

    @JsonProperty("replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicas = JsonField.missing();

    @JsonProperty("resource_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> resourceId = JsonField.missing();

    @JsonProperty("resource_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceKind = JsonField.missing();

    @JsonProperty("resource_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceName = JsonField.missing();

    @JsonProperty("role")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PlatformRole> role = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NetworkNode() {}

    private NetworkNode(Builder builder) {
        this.address = builder.address;
        this.anonymous = builder.anonymous;
        this.cidr = builder.cidr;
        this.component = builder.component;
        this.displayName = builder.displayName;
        this.exposed = builder.exposed;
        this.fqdn = builder.fqdn;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.identity = builder.identity;
        this.kind = builder.kind;
        this.label = builder.label;
        this.replicas = builder.replicas;
        this.resourceId = builder.resourceId;
        this.resourceKind = builder.resourceKind;
        this.resourceName = builder.resourceName;
        this.role = builder.role;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NetworkNode}.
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
        builder.address = address;
        builder.anonymous = anonymous;
        builder.cidr = cidr;
        builder.component = component;
        builder.displayName = displayName;
        builder.exposed = exposed;
        builder.fqdn = fqdn;
        builder.harborId = harborId;
        builder.id = id;
        builder.identity = identity;
        builder.kind = kind;
        builder.label = label;
        builder.replicas = replicas;
        builder.resourceId = resourceId;
        builder.resourceKind = resourceKind;
        builder.resourceName = resourceName;
        builder.role = role;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * External peers: the IP, the CIDR Cilium matched it to, and the DNS name it was seen resolving
     * to.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> address() {
        return address.asOptional();
    }

    /**
     * A peer of another organization, or one the caller may not see, drawn without identity.
     *
     * @return the value, never null
     */
    public Boolean anonymous() {
        return Utils.required(anonymous, "anonymous");
    }

    /**
     * The {@code cidr} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cidr() {
        return cidr.asOptional();
    }

    /**
     * Platform nodes only: a stable key of the component (<code>metrics_scraper</code>, <code>
     * kubelet</code>…), for translation. Unknown values are possible in later releases: fall back
     * to <code>display_name</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> component() {
        return component.asOptional();
    }

    /**
     * Platform nodes only: an English human name ("Metrics scraper"), for clients without i18n.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * Resource nodes only: the resource has an internet-facing endpoint.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> exposed() {
        return exposed.asOptional();
    }

    /**
     * The {@code fqdn} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> fqdn() {
        return fqdn.asOptional();
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * Stable within the response; the <code>source</code> and <code>destination</code> of the
     * edges.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Platform nodes only: the raw identity as the lens subtitle shows it: <code>reserved:host
     * </code>, <code>&lt;namespace&gt;/&lt;workload&gt;</code>, <code>
     * &lt;namespace&gt;/&lt;Kind&gt;/&lt;name&gt;</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> identity() {
        return identity.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public NetworkNodeKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * What to draw: the resource's name, the address (or DNS name) of an external peer, the
     * component's name.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * Platform nodes only: the distinct raw pod identities folded into this node; <code>None</code>
     * when there is one. Counts pods seen in the window, not live replicas, and only rows stored
     * under a pod name (before the write-time normalisation): a row stored under its workload
     * counts no pod.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicas() {
        return replicas.asOptional();
    }

    /**
     * The console id of the resource, for its detail page. <code>None</code> for a kind the console
     * has no detail page for.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> resourceId() {
        return resourceId.asOptional();
    }

    /**
     * The resource's kind, as the service links name it (<code>ContainerApp</code>, <code>
     * ManagedPostgreSQL</code>, <code>HfVirtualMachine</code>…).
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
     * The {@code role} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PlatformRole> role() {
        return role.asOptional();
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
        NetworkNode that = (NetworkNode) o;
        return Objects.equals(address, that.address)
                && Objects.equals(anonymous, that.anonymous)
                && Objects.equals(cidr, that.cidr)
                && Objects.equals(component, that.component)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(exposed, that.exposed)
                && Objects.equals(fqdn, that.fqdn)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(identity, that.identity)
                && Objects.equals(kind, that.kind)
                && Objects.equals(label, that.label)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(resourceName, that.resourceName)
                && Objects.equals(role, that.role)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                address,
                anonymous,
                cidr,
                component,
                displayName,
                exposed,
                fqdn,
                harborId,
                id,
                identity,
                kind,
                label,
                replicas,
                resourceId,
                resourceKind,
                resourceName,
                role,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NetworkNode{"
                + "address="
                + address
                + ", anonymous="
                + anonymous
                + ", cidr="
                + cidr
                + ", component="
                + component
                + ", displayName="
                + displayName
                + ", exposed="
                + exposed
                + ", fqdn="
                + fqdn
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", identity="
                + identity
                + ", kind="
                + kind
                + ", label="
                + label
                + ", replicas="
                + replicas
                + ", resourceId="
                + resourceId
                + ", resourceKind="
                + resourceKind
                + ", resourceName="
                + resourceName
                + ", role="
                + role
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NetworkNode}. */
    public static final class Builder {
        private JsonField<String> address = JsonField.missing();
        private Boolean anonymous;
        private JsonField<String> cidr = JsonField.missing();
        private JsonField<String> component = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<Boolean> exposed = JsonField.missing();
        private JsonField<String> fqdn = JsonField.missing();
        private JsonField<UUID> harborId = JsonField.missing();
        private String id;
        private JsonField<String> identity = JsonField.missing();
        private NetworkNodeKind kind;
        private String label;
        private JsonField<Integer> replicas = JsonField.missing();
        private JsonField<UUID> resourceId = JsonField.missing();
        private JsonField<String> resourceKind = JsonField.missing();
        private JsonField<String> resourceName = JsonField.missing();
        private JsonField<PlatformRole> role = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * External peers: the IP, the CIDR Cilium matched it to, and the DNS name it was seen
         * resolving to.
         *
         * @param address the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder address(String address) {
            this.address = JsonField.ofNullable(address);
            return this;
        }

        /**
         * A peer of another organization, or one the caller may not see, drawn without identity.
         *
         * @param anonymous the value
         * @return this builder
         */
        public Builder anonymous(Boolean anonymous) {
            this.anonymous = anonymous;
            return this;
        }

        /**
         * The {@code cidr} property.
         *
         * @param cidr the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cidr(String cidr) {
            this.cidr = JsonField.ofNullable(cidr);
            return this;
        }

        /**
         * Platform nodes only: a stable key of the component (<code>metrics_scraper</code>, <code>
         * kubelet</code>…), for translation. Unknown values are possible in later releases: fall
         * back to <code>display_name</code>.
         *
         * @param component the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder component(String component) {
            this.component = JsonField.ofNullable(component);
            return this;
        }

        /**
         * Platform nodes only: an English human name ("Metrics scraper"), for clients without i18n.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * Resource nodes only: the resource has an internet-facing endpoint.
         *
         * @param exposed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exposed(Boolean exposed) {
            this.exposed = JsonField.ofNullable(exposed);
            return this;
        }

        /**
         * The {@code fqdn} property.
         *
         * @param fqdn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fqdn(String fqdn) {
            this.fqdn = JsonField.ofNullable(fqdn);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * Stable within the response; the <code>source</code> and <code>destination</code> of the
         * edges.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Platform nodes only: the raw identity as the lens subtitle shows it: <code>reserved:host
         * </code>, <code>&lt;namespace&gt;/&lt;workload&gt;</code>, <code>
         * &lt;namespace&gt;/&lt;Kind&gt;/&lt;name&gt;</code>.
         *
         * @param identity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder identity(String identity) {
            this.identity = JsonField.ofNullable(identity);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(NetworkNodeKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * What to draw: the resource's name, the address (or DNS name) of an external peer, the
         * component's name.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * Platform nodes only: the distinct raw pod identities folded into this node; <code>None
         * </code> when there is one. Counts pods seen in the window, not live replicas, and only
         * rows stored under a pod name (before the write-time normalisation): a row stored under
         * its workload counts no pod.
         *
         * @param replicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = JsonField.ofNullable(replicas);
            return this;
        }

        /**
         * The console id of the resource, for its detail page. <code>None</code> for a kind the
         * console has no detail page for.
         *
         * @param resourceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceId(UUID resourceId) {
            this.resourceId = JsonField.ofNullable(resourceId);
            return this;
        }

        /**
         * The resource's kind, as the service links name it (<code>ContainerApp</code>, <code>
         * ManagedPostgreSQL</code>, <code>HfVirtualMachine</code>…).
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
         * The {@code role} property.
         *
         * @param role the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder role(PlatformRole role) {
            this.role = JsonField.ofNullable(role);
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
         * The {@code NetworkNode}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NetworkNode build() {
            Utils.checkRequired(anonymous, "anonymous");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(label, "label");
            return new NetworkNode(this);
        }
    }

    /**
     * Parse {@code json} as {@code NetworkNode}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NetworkNode fromJson(String json) {
        return Utils.parse(json, NetworkNode.class);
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
