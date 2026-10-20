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
import java.util.UUID;

/**
 * One workload row — containers of a <code>(namespace, kind, name)</code> group rolled up to the
 * images they run and the worst-case posture across them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkloadRow {
    @JsonProperty("containers")
    private Long containers;

    @JsonProperty("counts")
    private VulnerabilityCounts counts;

    @JsonProperty("egress_policy")
    private Boolean egressPolicy;

    @JsonProperty("exposed")
    private Boolean exposed;

    @JsonProperty("exposure_hosts")
    private List<String> exposureHosts;

    @JsonProperty("fixable")
    private FixableCounts fixable;

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("harbor_slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> harborSlug = JsonField.missing();

    @JsonProperty("images")
    private List<ImageRef> images;

    @JsonProperty("ingress_policy")
    private Boolean ingressPolicy;

    @JsonProperty("internal")
    private Boolean internal;

    @JsonProperty("kind")
    private WorkloadKind kind;

    @JsonProperty("last_termination_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastTerminationReason = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("organization_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> organizationId = JsonField.missing();

    @JsonProperty("restart_count")
    private Integer restartCount;

    @JsonProperty("risk_tier")
    private Integer riskTier;

    @JsonProperty("scan_state")
    private ScanState scanState;

    @JsonProperty("severity_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> severityMax = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkloadRow() {}

    private WorkloadRow(Builder builder) {
        this.containers = builder.containers;
        this.counts = builder.counts;
        this.egressPolicy = builder.egressPolicy;
        this.exposed = builder.exposed;
        this.exposureHosts = Utils.copyList(builder.exposureHosts);
        this.fixable = builder.fixable;
        this.harborId = builder.harborId;
        this.harborSlug = builder.harborSlug;
        this.images = Utils.copyList(builder.images);
        this.ingressPolicy = builder.ingressPolicy;
        this.internal = builder.internal;
        this.kind = builder.kind;
        this.lastTerminationReason = builder.lastTerminationReason;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.organizationId = builder.organizationId;
        this.restartCount = builder.restartCount;
        this.riskTier = builder.riskTier;
        this.scanState = builder.scanState;
        this.severityMax = builder.severityMax;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkloadRow}.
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
        builder.containers = containers;
        builder.counts = counts;
        builder.egressPolicy = egressPolicy;
        builder.exposed = exposed;
        builder.exposureHosts = Utils.mutableList(exposureHosts);
        builder.fixable = fixable;
        builder.harborId = harborId;
        builder.harborSlug = harborSlug;
        builder.images = Utils.mutableList(images);
        builder.ingressPolicy = ingressPolicy;
        builder.internal = internal;
        builder.kind = kind;
        builder.lastTerminationReason = lastTerminationReason;
        builder.name = name;
        builder.namespace = namespace;
        builder.organizationId = organizationId;
        builder.restartCount = restartCount;
        builder.riskTier = riskTier;
        builder.scanState = scanState;
        builder.severityMax = severityMax;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code containers} property.
     *
     * @return the value, never null
     */
    public Long containers() {
        return Utils.required(containers, "containers");
    }

    /**
     * The {@code counts} property.
     *
     * @return the value, never null
     */
    public VulnerabilityCounts counts() {
        return Utils.required(counts, "counts");
    }

    /**
     * The {@code egress_policy} property.
     *
     * @return the value, never null
     */
    public Boolean egressPolicy() {
        return Utils.required(egressPolicy, "egress_policy");
    }

    /**
     * The {@code exposed} property.
     *
     * @return the value, never null
     */
    public Boolean exposed() {
        return Utils.required(exposed, "exposed");
    }

    /**
     * The {@code exposure_hosts} property.
     *
     * @return the value, never null
     */
    public List<String> exposureHosts() {
        return Utils.required(exposureHosts, "exposure_hosts");
    }

    /**
     * The {@code fixable} property.
     *
     * @return the value, never null
     */
    public FixableCounts fixable() {
        return Utils.required(fixable, "fixable");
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
     * The {@code harbor_slug} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> harborSlug() {
        return harborSlug.asOptional();
    }

    /**
     * The {@code images} property.
     *
     * @return the value, never null
     */
    public List<ImageRef> images() {
        return Utils.required(images, "images");
    }

    /**
     * The {@code ingress_policy} property.
     *
     * @return the value, never null
     */
    public Boolean ingressPolicy() {
        return Utils.required(ingressPolicy, "ingress_policy");
    }

    /**
     * Every container of this workload is platform machinery (the per-org OPA, the DataDock's
     * Trino, Strimzi's entity operator…). Only ever <code>true</code> in a cockpit ([<code>
     * Audience::Platform</code>]) response — an organization never sees such a workload at all.
     *
     * @return the value, never null
     */
    public Boolean internal() {
        return Utils.required(internal, "internal");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public WorkloadKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code last_termination_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastTerminationReason() {
        return lastTerminationReason.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code namespace} property.
     *
     * @return the value, never null
     */
    public String namespace() {
        return Utils.required(namespace, "namespace");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> organizationId() {
        return organizationId.asOptional();
    }

    /**
     * The {@code restart_count} property.
     *
     * @return the value, never null
     */
    public Integer restartCount() {
        return Utils.required(restartCount, "restart_count");
    }

    /**
     * The {@code risk_tier} property.
     *
     * @return the value, never null
     */
    public Integer riskTier() {
        return Utils.required(riskTier, "risk_tier");
    }

    /**
     * The {@code scan_state} property.
     *
     * @return the value, never null
     */
    public ScanState scanState() {
        return Utils.required(scanState, "scan_state");
    }

    /**
     * The {@code severity_max} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> severityMax() {
        return severityMax.asOptional();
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
        WorkloadRow that = (WorkloadRow) o;
        return Objects.equals(containers, that.containers)
                && Objects.equals(counts, that.counts)
                && Objects.equals(egressPolicy, that.egressPolicy)
                && Objects.equals(exposed, that.exposed)
                && Objects.equals(exposureHosts, that.exposureHosts)
                && Objects.equals(fixable, that.fixable)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(harborSlug, that.harborSlug)
                && Objects.equals(images, that.images)
                && Objects.equals(ingressPolicy, that.ingressPolicy)
                && Objects.equals(internal, that.internal)
                && Objects.equals(kind, that.kind)
                && Objects.equals(lastTerminationReason, that.lastTerminationReason)
                && Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(restartCount, that.restartCount)
                && Objects.equals(riskTier, that.riskTier)
                && Objects.equals(scanState, that.scanState)
                && Objects.equals(severityMax, that.severityMax)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                containers,
                counts,
                egressPolicy,
                exposed,
                exposureHosts,
                fixable,
                harborId,
                harborSlug,
                images,
                ingressPolicy,
                internal,
                kind,
                lastTerminationReason,
                name,
                namespace,
                organizationId,
                restartCount,
                riskTier,
                scanState,
                severityMax,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkloadRow{"
                + "containers="
                + containers
                + ", counts="
                + counts
                + ", egressPolicy="
                + egressPolicy
                + ", exposed="
                + exposed
                + ", exposureHosts="
                + exposureHosts
                + ", fixable="
                + fixable
                + ", harborId="
                + harborId
                + ", harborSlug="
                + harborSlug
                + ", images="
                + images
                + ", ingressPolicy="
                + ingressPolicy
                + ", internal="
                + internal
                + ", kind="
                + kind
                + ", lastTerminationReason="
                + lastTerminationReason
                + ", name="
                + name
                + ", namespace="
                + namespace
                + ", organizationId="
                + organizationId
                + ", restartCount="
                + restartCount
                + ", riskTier="
                + riskTier
                + ", scanState="
                + scanState
                + ", severityMax="
                + severityMax
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkloadRow}. */
    public static final class Builder {
        private Long containers;
        private VulnerabilityCounts counts;
        private Boolean egressPolicy;
        private Boolean exposed;
        private List<String> exposureHosts;
        private FixableCounts fixable;
        private JsonField<UUID> harborId = JsonField.missing();
        private JsonField<String> harborSlug = JsonField.missing();
        private List<ImageRef> images;
        private Boolean ingressPolicy;
        private Boolean internal;
        private WorkloadKind kind;
        private JsonField<String> lastTerminationReason = JsonField.missing();
        private String name;
        private String namespace;
        private JsonField<UUID> organizationId = JsonField.missing();
        private Integer restartCount;
        private Integer riskTier;
        private ScanState scanState;
        private JsonField<String> severityMax = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code containers} property.
         *
         * @param containers the value
         * @return this builder
         */
        public Builder containers(Long containers) {
            this.containers = containers;
            return this;
        }

        /**
         * The {@code counts} property.
         *
         * @param counts the value
         * @return this builder
         */
        public Builder counts(VulnerabilityCounts counts) {
            this.counts = counts;
            return this;
        }

        /**
         * The {@code egress_policy} property.
         *
         * @param egressPolicy the value
         * @return this builder
         */
        public Builder egressPolicy(Boolean egressPolicy) {
            this.egressPolicy = egressPolicy;
            return this;
        }

        /**
         * The {@code exposed} property.
         *
         * @param exposed the value
         * @return this builder
         */
        public Builder exposed(Boolean exposed) {
            this.exposed = exposed;
            return this;
        }

        /**
         * The {@code exposure_hosts} property.
         *
         * @param exposureHosts the value
         * @return this builder
         */
        public Builder exposureHosts(List<String> exposureHosts) {
            this.exposureHosts = Utils.mutableList(exposureHosts);
            return this;
        }

        /**
         * Adds an item to {@code exposure_hosts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExposureHostsItem(String item) {
            if (this.exposureHosts == null) {
                this.exposureHosts = new ArrayList<>();
            }
            this.exposureHosts.add(item);
            return this;
        }

        /**
         * The {@code fixable} property.
         *
         * @param fixable the value
         * @return this builder
         */
        public Builder fixable(FixableCounts fixable) {
            this.fixable = fixable;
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
         * The {@code harbor_slug} property.
         *
         * @param harborSlug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborSlug(String harborSlug) {
            this.harborSlug = JsonField.ofNullable(harborSlug);
            return this;
        }

        /**
         * The {@code images} property.
         *
         * @param images the value
         * @return this builder
         */
        public Builder images(List<ImageRef> images) {
            this.images = Utils.mutableList(images);
            return this;
        }

        /**
         * Adds an item to {@code images}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addImagesItem(ImageRef item) {
            if (this.images == null) {
                this.images = new ArrayList<>();
            }
            this.images.add(item);
            return this;
        }

        /**
         * The {@code ingress_policy} property.
         *
         * @param ingressPolicy the value
         * @return this builder
         */
        public Builder ingressPolicy(Boolean ingressPolicy) {
            this.ingressPolicy = ingressPolicy;
            return this;
        }

        /**
         * Every container of this workload is platform machinery (the per-org OPA, the DataDock's
         * Trino, Strimzi's entity operator…). Only ever <code>true</code> in a cockpit ([<code>
         * Audience::Platform</code>]) response — an organization never sees such a workload at all.
         *
         * @param internal the value
         * @return this builder
         */
        public Builder internal(Boolean internal) {
            this.internal = internal;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(WorkloadKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code last_termination_reason} property.
         *
         * @param lastTerminationReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastTerminationReason(String lastTerminationReason) {
            this.lastTerminationReason = JsonField.ofNullable(lastTerminationReason);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code namespace} property.
         *
         * @param namespace the value
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = JsonField.ofNullable(organizationId);
            return this;
        }

        /**
         * The {@code restart_count} property.
         *
         * @param restartCount the value
         * @return this builder
         */
        public Builder restartCount(Integer restartCount) {
            this.restartCount = restartCount;
            return this;
        }

        /**
         * The {@code risk_tier} property.
         *
         * @param riskTier the value
         * @return this builder
         */
        public Builder riskTier(Integer riskTier) {
            this.riskTier = riskTier;
            return this;
        }

        /**
         * The {@code scan_state} property.
         *
         * @param scanState the value
         * @return this builder
         */
        public Builder scanState(ScanState scanState) {
            this.scanState = scanState;
            return this;
        }

        /**
         * The {@code severity_max} property.
         *
         * @param severityMax the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder severityMax(String severityMax) {
            this.severityMax = JsonField.ofNullable(severityMax);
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
         * The {@code WorkloadRow}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkloadRow build() {
            Utils.checkRequired(containers, "containers");
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(egressPolicy, "egress_policy");
            Utils.checkRequired(exposed, "exposed");
            Utils.checkRequired(exposureHosts, "exposure_hosts");
            Utils.checkRequired(fixable, "fixable");
            Utils.checkRequired(images, "images");
            Utils.checkRequired(ingressPolicy, "ingress_policy");
            Utils.checkRequired(internal, "internal");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(namespace, "namespace");
            Utils.checkRequired(restartCount, "restart_count");
            Utils.checkRequired(riskTier, "risk_tier");
            Utils.checkRequired(scanState, "scan_state");
            return new WorkloadRow(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkloadRow}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkloadRow fromJson(String json) {
        return Utils.parse(json, WorkloadRow.class);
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
