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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppResponse {
    @JsonProperty("available_replicas")
    private Integer availableReplicas;

    @JsonProperty("conditions")
    private Object conditions;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("desired_replicas")
    private Integer desiredReplicas;

    @JsonProperty("endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpoint = JsonField.missing();

    @JsonProperty("endpoints")
    private List<String> endpoints;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> image = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("placement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadPlacementView> placement = JsonField.missing();

    @JsonProperty("ram_mib")
    private Integer ramMib;

    @JsonProperty("replicas")
    private Integer replicas;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceOrigin> source = JsonField.missing();

    @JsonProperty("storage_gib")
    private Integer storageGib;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("updated_ready_replicas")
    private Integer updatedReadyReplicas;

    @JsonProperty("updated_replicas")
    private Integer updatedReplicas;

    @JsonProperty("vcpu_millis")
    private Integer vcpuMillis;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppResponse() {}

    private ContainerAppResponse(Builder builder) {
        this.availableReplicas = builder.availableReplicas;
        this.conditions = builder.conditions;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.desiredReplicas = builder.desiredReplicas;
        this.endpoint = builder.endpoint;
        this.endpoints = Utils.copyList(builder.endpoints);
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.image = builder.image;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.phase = builder.phase;
        this.placement = builder.placement;
        this.ramMib = builder.ramMib;
        this.replicas = builder.replicas;
        this.slug = builder.slug;
        this.source = builder.source;
        this.storageGib = builder.storageGib;
        this.tags = Utils.copyList(builder.tags);
        this.updatedAt = builder.updatedAt;
        this.updatedReadyReplicas = builder.updatedReadyReplicas;
        this.updatedReplicas = builder.updatedReplicas;
        this.vcpuMillis = builder.vcpuMillis;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppResponse}.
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
        builder.availableReplicas = availableReplicas;
        builder.conditions = conditions;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.desiredReplicas = desiredReplicas;
        builder.endpoint = endpoint;
        builder.endpoints = Utils.mutableList(endpoints);
        builder.harborId = harborId;
        builder.id = id;
        builder.image = image;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.phase = phase;
        builder.placement = placement;
        builder.ramMib = ramMib;
        builder.replicas = replicas;
        builder.slug = slug;
        builder.source = source;
        builder.storageGib = storageGib;
        builder.tags = Utils.mutableList(tags);
        builder.updatedAt = updatedAt;
        builder.updatedReadyReplicas = updatedReadyReplicas;
        builder.updatedReplicas = updatedReplicas;
        builder.vcpuMillis = vcpuMillis;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code available_replicas} property.
     *
     * @return the value, never null
     */
    public Integer availableReplicas() {
        return Utils.required(availableReplicas, "available_replicas");
    }

    /**
     * The {@code conditions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> conditions() {
        return Optional.ofNullable(conditions);
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code desired_replicas} property.
     *
     * @return the value, never null
     */
    public Integer desiredReplicas() {
        return Utils.required(desiredReplicas, "desired_replicas");
    }

    /**
     * The {@code endpoint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpoint() {
        return endpoint.asOptional();
    }

    /**
     * Every public URL this app answers on: the platform endpoint when it is still advertised, plus
     * each custom domain that is serving. Empty when the app has no public route. Populated on
     * list/get; the <code>From</code> impl leaves it empty because the DB row alone does not know
     * about custom domains.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> endpoints() {
        return Optional.ofNullable(endpoints);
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The image reference the app runs, from its CRD: <code>spec.image</code>, or the image its Git
     * source resolved. Populated on list only. Absent when the CRD could not be read, when a Git
     * source has resolved nothing yet, and for a freshly created app until the operator has written
     * its console id back to the CRD status (that id is what the CRD is matched on).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> image() {
        return image.asOptional();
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phase() {
        return phase.asOptional();
    }

    /**
     * The {@code placement} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadPlacementView> placement() {
        return placement.asOptional();
    }

    /**
     * The {@code ram_mib} property.
     *
     * @return the value, never null
     */
    public Integer ramMib() {
        return Utils.required(ramMib, "ram_mib");
    }

    /**
     * The {@code replicas} property.
     *
     * @return the value, never null
     */
    public Integer replicas() {
        return Utils.required(replicas, "replicas");
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceOrigin> source() {
        return source.asOptional();
    }

    /**
     * The {@code storage_gib} property.
     *
     * @return the value, never null
     */
    public Integer storageGib() {
        return Utils.required(storageGib, "storage_gib");
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, never null
     */
    public List<String> tags() {
        return Utils.required(tags, "tags");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * The {@code updated_ready_replicas} property.
     *
     * @return the value, never null
     */
    public Integer updatedReadyReplicas() {
        return Utils.required(updatedReadyReplicas, "updated_ready_replicas");
    }

    /**
     * The {@code updated_replicas} property.
     *
     * @return the value, never null
     */
    public Integer updatedReplicas() {
        return Utils.required(updatedReplicas, "updated_replicas");
    }

    /**
     * The {@code vcpu_millis} property.
     *
     * @return the value, never null
     */
    public Integer vcpuMillis() {
        return Utils.required(vcpuMillis, "vcpu_millis");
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
        ContainerAppResponse that = (ContainerAppResponse) o;
        return Objects.equals(availableReplicas, that.availableReplicas)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(desiredReplicas, that.desiredReplicas)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(endpoints, that.endpoints)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(image, that.image)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(phase, that.phase)
                && Objects.equals(placement, that.placement)
                && Objects.equals(ramMib, that.ramMib)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(slug, that.slug)
                && Objects.equals(source, that.source)
                && Objects.equals(storageGib, that.storageGib)
                && Objects.equals(tags, that.tags)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(updatedReadyReplicas, that.updatedReadyReplicas)
                && Objects.equals(updatedReplicas, that.updatedReplicas)
                && Objects.equals(vcpuMillis, that.vcpuMillis)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                availableReplicas,
                conditions,
                createdAt,
                description,
                desiredReplicas,
                endpoint,
                endpoints,
                harborId,
                id,
                image,
                name,
                organizationId,
                phase,
                placement,
                ramMib,
                replicas,
                slug,
                source,
                storageGib,
                tags,
                updatedAt,
                updatedReadyReplicas,
                updatedReplicas,
                vcpuMillis,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppResponse{"
                + "availableReplicas="
                + availableReplicas
                + ", conditions="
                + conditions
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", desiredReplicas="
                + desiredReplicas
                + ", endpoint="
                + endpoint
                + ", endpoints="
                + endpoints
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", image="
                + image
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", phase="
                + phase
                + ", placement="
                + placement
                + ", ramMib="
                + ramMib
                + ", replicas="
                + replicas
                + ", slug="
                + slug
                + ", source="
                + source
                + ", storageGib="
                + storageGib
                + ", tags="
                + tags
                + ", updatedAt="
                + updatedAt
                + ", updatedReadyReplicas="
                + updatedReadyReplicas
                + ", updatedReplicas="
                + updatedReplicas
                + ", vcpuMillis="
                + vcpuMillis
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppResponse}. */
    public static final class Builder {
        private Integer availableReplicas;
        private Object conditions;
        private OffsetDateTime createdAt;
        private JsonField<String> description = JsonField.missing();
        private Integer desiredReplicas;
        private JsonField<String> endpoint = JsonField.missing();
        private List<String> endpoints;
        private UUID harborId;
        private UUID id;
        private JsonField<String> image = JsonField.missing();
        private String name;
        private UUID organizationId;
        private JsonField<String> phase = JsonField.missing();
        private JsonField<WorkloadPlacementView> placement = JsonField.missing();
        private Integer ramMib;
        private Integer replicas;
        private String slug;
        private JsonField<ResourceOrigin> source = JsonField.missing();
        private Integer storageGib;
        private List<String> tags;
        private OffsetDateTime updatedAt;
        private Integer updatedReadyReplicas;
        private Integer updatedReplicas;
        private Integer vcpuMillis;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code available_replicas} property.
         *
         * @param availableReplicas the value
         * @return this builder
         */
        public Builder availableReplicas(Integer availableReplicas) {
            this.availableReplicas = availableReplicas;
            return this;
        }

        /**
         * The {@code conditions} property.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(Object conditions) {
            this.conditions = conditions;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code desired_replicas} property.
         *
         * @param desiredReplicas the value
         * @return this builder
         */
        public Builder desiredReplicas(Integer desiredReplicas) {
            this.desiredReplicas = desiredReplicas;
            return this;
        }

        /**
         * The {@code endpoint} property.
         *
         * @param endpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = JsonField.ofNullable(endpoint);
            return this;
        }

        /**
         * Every public URL this app answers on: the platform endpoint when it is still advertised,
         * plus each custom domain that is serving. Empty when the app has no public route.
         * Populated on list/get; the <code>From</code> impl leaves it empty because the DB row
         * alone does not know about custom domains.
         *
         * @param endpoints the value
         * @return this builder
         */
        public Builder endpoints(List<String> endpoints) {
            this.endpoints = Utils.mutableList(endpoints);
            return this;
        }

        /**
         * Adds an item to {@code endpoints}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEndpointsItem(String item) {
            if (this.endpoints == null) {
                this.endpoints = new ArrayList<>();
            }
            this.endpoints.add(item);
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The image reference the app runs, from its CRD: <code>spec.image</code>, or the image its
         * Git source resolved. Populated on list only. Absent when the CRD could not be read, when
         * a Git source has resolved nothing yet, and for a freshly created app until the operator
         * has written its console id back to the CRD status (that id is what the CRD is matched
         * on).
         *
         * @param image the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder image(String image) {
            this.image = JsonField.ofNullable(image);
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
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * The {@code placement} property.
         *
         * @param placement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder placement(WorkloadPlacementView placement) {
            this.placement = JsonField.ofNullable(placement);
            return this;
        }

        /**
         * The {@code ram_mib} property.
         *
         * @param ramMib the value
         * @return this builder
         */
        public Builder ramMib(Integer ramMib) {
            this.ramMib = ramMib;
            return this;
        }

        /**
         * The {@code replicas} property.
         *
         * @param replicas the value
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = replicas;
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder source(ResourceOrigin source) {
            this.source = JsonField.ofNullable(source);
            return this;
        }

        /**
         * The {@code storage_gib} property.
         *
         * @param storageGib the value
         * @return this builder
         */
        public Builder storageGib(Integer storageGib) {
            this.storageGib = storageGib;
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * The {@code updated_ready_replicas} property.
         *
         * @param updatedReadyReplicas the value
         * @return this builder
         */
        public Builder updatedReadyReplicas(Integer updatedReadyReplicas) {
            this.updatedReadyReplicas = updatedReadyReplicas;
            return this;
        }

        /**
         * The {@code updated_replicas} property.
         *
         * @param updatedReplicas the value
         * @return this builder
         */
        public Builder updatedReplicas(Integer updatedReplicas) {
            this.updatedReplicas = updatedReplicas;
            return this;
        }

        /**
         * The {@code vcpu_millis} property.
         *
         * @param vcpuMillis the value
         * @return this builder
         */
        public Builder vcpuMillis(Integer vcpuMillis) {
            this.vcpuMillis = vcpuMillis;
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
         * The {@code ContainerAppResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppResponse build() {
            Utils.checkRequired(availableReplicas, "available_replicas");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(desiredReplicas, "desired_replicas");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(ramMib, "ram_mib");
            Utils.checkRequired(replicas, "replicas");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(storageGib, "storage_gib");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(updatedReadyReplicas, "updated_ready_replicas");
            Utils.checkRequired(updatedReplicas, "updated_replicas");
            Utils.checkRequired(vcpuMillis, "vcpu_millis");
            return new ContainerAppResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppResponse fromJson(String json) {
        return Utils.parse(json, ContainerAppResponse.class);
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
