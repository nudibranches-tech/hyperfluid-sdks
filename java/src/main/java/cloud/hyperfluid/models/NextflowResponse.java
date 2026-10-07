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
public final class NextflowResponse {
    @JsonProperty("accepts_runs")
    private Boolean acceptsRuns;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("resolved_runtime_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resolvedRuntimeImage = JsonField.missing();

    @JsonProperty("run_counts")
    private NextflowRunCountsResponse runCounts;

    @JsonProperty("runtime_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runtimeImage = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("status")
    private String status;

    @JsonProperty("storage_size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storageSize = JsonField.missing();

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("task_namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> taskNamespace = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("work_volume_capacity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> workVolumeCapacity = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowResponse() {}

    private NextflowResponse(Builder builder) {
        this.acceptsRuns = builder.acceptsRuns;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.resolvedRuntimeImage = builder.resolvedRuntimeImage;
        this.runCounts = builder.runCounts;
        this.runtimeImage = builder.runtimeImage;
        this.slug = builder.slug;
        this.status = builder.status;
        this.storageSize = builder.storageSize;
        this.tags = Utils.copyList(builder.tags);
        this.taskNamespace = builder.taskNamespace;
        this.updatedAt = builder.updatedAt;
        this.workVolumeCapacity = builder.workVolumeCapacity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowResponse}.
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
        builder.acceptsRuns = acceptsRuns;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.harborId = harborId;
        builder.id = id;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.resolvedRuntimeImage = resolvedRuntimeImage;
        builder.runCounts = runCounts;
        builder.runtimeImage = runtimeImage;
        builder.slug = slug;
        builder.status = status;
        builder.storageSize = storageSize;
        builder.tags = Utils.mutableList(tags);
        builder.taskNamespace = taskNamespace;
        builder.updatedAt = updatedAt;
        builder.workVolumeCapacity = workVolumeCapacity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the environment may currently accept a new run: not in <code>Error</code> phase, and
     * (when known - the CR is only read on the single-item paths, never per row on the list) not
     * being deleted.
     *
     * @return the value, never null
     */
    public Boolean acceptsRuns() {
        return Utils.required(acceptsRuns, "accepts_runs");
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
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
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
     * The {@code resolved_runtime_image} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resolvedRuntimeImage() {
        return resolvedRuntimeImage.asOptional();
    }

    /**
     * The {@code run_counts} property.
     *
     * @return the value, never null
     */
    public NextflowRunCountsResponse runCounts() {
        return Utils.required(runCounts, "run_counts");
    }

    /**
     * The {@code runtime_image} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runtimeImage() {
        return runtimeImage.asOptional();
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
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code storage_size} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storageSize() {
        return storageSize.asOptional();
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
     * The {@code task_namespace} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> taskNamespace() {
        return taskNamespace.asOptional();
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
     * The {@code work_volume_capacity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> workVolumeCapacity() {
        return workVolumeCapacity.asOptional();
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
        NextflowResponse that = (NextflowResponse) o;
        return Objects.equals(acceptsRuns, that.acceptsRuns)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(resolvedRuntimeImage, that.resolvedRuntimeImage)
                && Objects.equals(runCounts, that.runCounts)
                && Objects.equals(runtimeImage, that.runtimeImage)
                && Objects.equals(slug, that.slug)
                && Objects.equals(status, that.status)
                && Objects.equals(storageSize, that.storageSize)
                && Objects.equals(tags, that.tags)
                && Objects.equals(taskNamespace, that.taskNamespace)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(workVolumeCapacity, that.workVolumeCapacity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acceptsRuns,
                createdAt,
                description,
                harborId,
                id,
                name,
                organizationId,
                resolvedRuntimeImage,
                runCounts,
                runtimeImage,
                slug,
                status,
                storageSize,
                tags,
                taskNamespace,
                updatedAt,
                workVolumeCapacity,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowResponse{"
                + "acceptsRuns="
                + acceptsRuns
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", resolvedRuntimeImage="
                + resolvedRuntimeImage
                + ", runCounts="
                + runCounts
                + ", runtimeImage="
                + runtimeImage
                + ", slug="
                + slug
                + ", status="
                + status
                + ", storageSize="
                + storageSize
                + ", tags="
                + tags
                + ", taskNamespace="
                + taskNamespace
                + ", updatedAt="
                + updatedAt
                + ", workVolumeCapacity="
                + workVolumeCapacity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowResponse}. */
    public static final class Builder {
        private Boolean acceptsRuns;
        private OffsetDateTime createdAt;
        private String description;
        private UUID harborId;
        private UUID id;
        private String name;
        private UUID organizationId;
        private JsonField<String> resolvedRuntimeImage = JsonField.missing();
        private NextflowRunCountsResponse runCounts;
        private JsonField<String> runtimeImage = JsonField.missing();
        private String slug;
        private String status;
        private JsonField<String> storageSize = JsonField.missing();
        private List<String> tags;
        private JsonField<String> taskNamespace = JsonField.missing();
        private OffsetDateTime updatedAt;
        private JsonField<String> workVolumeCapacity = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the environment may currently accept a new run: not in <code>Error</code> phase,
         * and (when known - the CR is only read on the single-item paths, never per row on the
         * list) not being deleted.
         *
         * @param acceptsRuns the value
         * @return this builder
         */
        public Builder acceptsRuns(Boolean acceptsRuns) {
            this.acceptsRuns = acceptsRuns;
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
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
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
         * The {@code resolved_runtime_image} property.
         *
         * @param resolvedRuntimeImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resolvedRuntimeImage(String resolvedRuntimeImage) {
            this.resolvedRuntimeImage = JsonField.ofNullable(resolvedRuntimeImage);
            return this;
        }

        /**
         * The {@code run_counts} property.
         *
         * @param runCounts the value
         * @return this builder
         */
        public Builder runCounts(NextflowRunCountsResponse runCounts) {
            this.runCounts = runCounts;
            return this;
        }

        /**
         * The {@code runtime_image} property.
         *
         * @param runtimeImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runtimeImage(String runtimeImage) {
            this.runtimeImage = JsonField.ofNullable(runtimeImage);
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
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code storage_size} property.
         *
         * @param storageSize the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageSize(String storageSize) {
            this.storageSize = JsonField.ofNullable(storageSize);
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
         * The {@code task_namespace} property.
         *
         * @param taskNamespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taskNamespace(String taskNamespace) {
            this.taskNamespace = JsonField.ofNullable(taskNamespace);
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
         * The {@code work_volume_capacity} property.
         *
         * @param workVolumeCapacity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder workVolumeCapacity(String workVolumeCapacity) {
            this.workVolumeCapacity = JsonField.ofNullable(workVolumeCapacity);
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
         * The {@code NextflowResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowResponse build() {
            Utils.checkRequired(acceptsRuns, "accepts_runs");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(runCounts, "run_counts");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            return new NextflowResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowResponse fromJson(String json) {
        return Utils.parse(json, NextflowResponse.class);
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
