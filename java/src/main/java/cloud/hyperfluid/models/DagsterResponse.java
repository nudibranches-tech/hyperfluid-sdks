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
public final class DagsterResponse {
    @JsonProperty("code_location_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> codeLocationImage = JsonField.missing();

    @JsonProperty("compute_log_bucket")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> computeLogBucket = JsonField.missing();

    @JsonProperty("cpu_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuLimit = JsonField.missing();

    @JsonProperty("cpu_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuRequest = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("managed_postgresql_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> managedPostgresqlName = JsonField.missing();

    @JsonProperty("memory_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryLimit = JsonField.missing();

    @JsonProperty("memory_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryRequest = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("status")
    private String status;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("webserver_replicas")
    private Integer webserverReplicas;

    @JsonProperty("webserver_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> webserverUrl = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DagsterResponse() {}

    private DagsterResponse(Builder builder) {
        this.codeLocationImage = builder.codeLocationImage;
        this.computeLogBucket = builder.computeLogBucket;
        this.cpuLimit = builder.cpuLimit;
        this.cpuRequest = builder.cpuRequest;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.managedPostgresqlName = builder.managedPostgresqlName;
        this.memoryLimit = builder.memoryLimit;
        this.memoryRequest = builder.memoryRequest;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.slug = builder.slug;
        this.status = builder.status;
        this.tags = Utils.copyList(builder.tags);
        this.updatedAt = builder.updatedAt;
        this.webserverReplicas = builder.webserverReplicas;
        this.webserverUrl = builder.webserverUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DagsterResponse}.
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
        builder.codeLocationImage = codeLocationImage;
        builder.computeLogBucket = computeLogBucket;
        builder.cpuLimit = cpuLimit;
        builder.cpuRequest = cpuRequest;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.harborId = harborId;
        builder.id = id;
        builder.managedPostgresqlName = managedPostgresqlName;
        builder.memoryLimit = memoryLimit;
        builder.memoryRequest = memoryRequest;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.slug = slug;
        builder.status = status;
        builder.tags = Utils.mutableList(tags);
        builder.updatedAt = updatedAt;
        builder.webserverReplicas = webserverReplicas;
        builder.webserverUrl = webserverUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code code_location_image} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> codeLocationImage() {
        return codeLocationImage.asOptional();
    }

    /**
     * The {@code compute_log_bucket} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> computeLogBucket() {
        return computeLogBucket.asOptional();
    }

    /**
     * The {@code cpu_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpuLimit() {
        return cpuLimit.asOptional();
    }

    /**
     * The {@code cpu_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpuRequest() {
        return cpuRequest.asOptional();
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
     * The {@code managed_postgresql_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> managedPostgresqlName() {
        return managedPostgresqlName.asOptional();
    }

    /**
     * The {@code memory_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memoryLimit() {
        return memoryLimit.asOptional();
    }

    /**
     * The {@code memory_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memoryRequest() {
        return memoryRequest.asOptional();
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
     * The {@code webserver_replicas} property.
     *
     * @return the value, never null
     */
    public Integer webserverReplicas() {
        return Utils.required(webserverReplicas, "webserver_replicas");
    }

    /**
     * The {@code webserver_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> webserverUrl() {
        return webserverUrl.asOptional();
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
        DagsterResponse that = (DagsterResponse) o;
        return Objects.equals(codeLocationImage, that.codeLocationImage)
                && Objects.equals(computeLogBucket, that.computeLogBucket)
                && Objects.equals(cpuLimit, that.cpuLimit)
                && Objects.equals(cpuRequest, that.cpuRequest)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(managedPostgresqlName, that.managedPostgresqlName)
                && Objects.equals(memoryLimit, that.memoryLimit)
                && Objects.equals(memoryRequest, that.memoryRequest)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(slug, that.slug)
                && Objects.equals(status, that.status)
                && Objects.equals(tags, that.tags)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(webserverReplicas, that.webserverReplicas)
                && Objects.equals(webserverUrl, that.webserverUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                codeLocationImage,
                computeLogBucket,
                cpuLimit,
                cpuRequest,
                createdAt,
                description,
                harborId,
                id,
                managedPostgresqlName,
                memoryLimit,
                memoryRequest,
                name,
                organizationId,
                slug,
                status,
                tags,
                updatedAt,
                webserverReplicas,
                webserverUrl,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DagsterResponse{"
                + "codeLocationImage="
                + codeLocationImage
                + ", computeLogBucket="
                + computeLogBucket
                + ", cpuLimit="
                + cpuLimit
                + ", cpuRequest="
                + cpuRequest
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", managedPostgresqlName="
                + managedPostgresqlName
                + ", memoryLimit="
                + memoryLimit
                + ", memoryRequest="
                + memoryRequest
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", slug="
                + slug
                + ", status="
                + status
                + ", tags="
                + tags
                + ", updatedAt="
                + updatedAt
                + ", webserverReplicas="
                + webserverReplicas
                + ", webserverUrl="
                + webserverUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DagsterResponse}. */
    public static final class Builder {
        private JsonField<String> codeLocationImage = JsonField.missing();
        private JsonField<String> computeLogBucket = JsonField.missing();
        private JsonField<String> cpuLimit = JsonField.missing();
        private JsonField<String> cpuRequest = JsonField.missing();
        private OffsetDateTime createdAt;
        private String description;
        private UUID harborId;
        private UUID id;
        private JsonField<String> managedPostgresqlName = JsonField.missing();
        private JsonField<String> memoryLimit = JsonField.missing();
        private JsonField<String> memoryRequest = JsonField.missing();
        private String name;
        private UUID organizationId;
        private String slug;
        private String status;
        private List<String> tags;
        private OffsetDateTime updatedAt;
        private Integer webserverReplicas;
        private JsonField<String> webserverUrl = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code code_location_image} property.
         *
         * @param codeLocationImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder codeLocationImage(String codeLocationImage) {
            this.codeLocationImage = JsonField.ofNullable(codeLocationImage);
            return this;
        }

        /**
         * The {@code compute_log_bucket} property.
         *
         * @param computeLogBucket the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder computeLogBucket(String computeLogBucket) {
            this.computeLogBucket = JsonField.ofNullable(computeLogBucket);
            return this;
        }

        /**
         * The {@code cpu_limit} property.
         *
         * @param cpuLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuLimit(String cpuLimit) {
            this.cpuLimit = JsonField.ofNullable(cpuLimit);
            return this;
        }

        /**
         * The {@code cpu_request} property.
         *
         * @param cpuRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuRequest(String cpuRequest) {
            this.cpuRequest = JsonField.ofNullable(cpuRequest);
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
         * The {@code managed_postgresql_name} property.
         *
         * @param managedPostgresqlName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedPostgresqlName(String managedPostgresqlName) {
            this.managedPostgresqlName = JsonField.ofNullable(managedPostgresqlName);
            return this;
        }

        /**
         * The {@code memory_limit} property.
         *
         * @param memoryLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryLimit(String memoryLimit) {
            this.memoryLimit = JsonField.ofNullable(memoryLimit);
            return this;
        }

        /**
         * The {@code memory_request} property.
         *
         * @param memoryRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryRequest(String memoryRequest) {
            this.memoryRequest = JsonField.ofNullable(memoryRequest);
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
         * The {@code webserver_replicas} property.
         *
         * @param webserverReplicas the value
         * @return this builder
         */
        public Builder webserverReplicas(Integer webserverReplicas) {
            this.webserverReplicas = webserverReplicas;
            return this;
        }

        /**
         * The {@code webserver_url} property.
         *
         * @param webserverUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder webserverUrl(String webserverUrl) {
            this.webserverUrl = JsonField.ofNullable(webserverUrl);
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
         * The {@code DagsterResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DagsterResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(webserverReplicas, "webserver_replicas");
            return new DagsterResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DagsterResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DagsterResponse fromJson(String json) {
        return Utils.parse(json, DagsterResponse.class);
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
