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
public final class BackupTargetResponse {
    @JsonProperty("access_key_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> accessKeySecretName = JsonField.missing();

    @JsonProperty("bucket_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucketName = JsonField.missing();

    @JsonProperty("conditions")
    private Object conditions;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("destination_path")
    private String destinationPath;

    @JsonProperty("endpoint_url")
    private String endpointUrl;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("insecure")
    private Boolean insecure;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("required_retention_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> requiredRetentionDays = JsonField.missing();

    @JsonProperty("retention_days")
    private Integer retentionDays;

    @JsonProperty("secret_access_key_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> secretAccessKeySecretName = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("source_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BackupTargetSourceType> sourceType = JsonField.missing();

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BackupTargetResponse() {}

    private BackupTargetResponse(Builder builder) {
        this.accessKeySecretName = builder.accessKeySecretName;
        this.bucketName = builder.bucketName;
        this.conditions = builder.conditions;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.destinationPath = builder.destinationPath;
        this.endpointUrl = builder.endpointUrl;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.insecure = builder.insecure;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.phase = builder.phase;
        this.requiredRetentionDays = builder.requiredRetentionDays;
        this.retentionDays = builder.retentionDays;
        this.secretAccessKeySecretName = builder.secretAccessKeySecretName;
        this.slug = builder.slug;
        this.sourceType = builder.sourceType;
        this.tags = Utils.copyList(builder.tags);
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BackupTargetResponse}.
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
        builder.accessKeySecretName = accessKeySecretName;
        builder.bucketName = bucketName;
        builder.conditions = conditions;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.destinationPath = destinationPath;
        builder.endpointUrl = endpointUrl;
        builder.harborId = harborId;
        builder.id = id;
        builder.insecure = insecure;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.phase = phase;
        builder.requiredRetentionDays = requiredRetentionDays;
        builder.retentionDays = retentionDays;
        builder.secretAccessKeySecretName = secretAccessKeySecretName;
        builder.slug = slug;
        builder.sourceType = sourceType;
        builder.tags = Utils.mutableList(tags);
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_key_secret_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> accessKeySecretName() {
        return accessKeySecretName.asOptional();
    }

    /**
     * The bucket an <code>internal</code> target was created with (<code>source.bucket_name</code>
     * ). <code>null</code> for any other source, or when <code>source_type</code> is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucketName() {
        return bucketName.asOptional();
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
     * The {@code destination_path} property.
     *
     * @return the value, never null
     */
    public String destinationPath() {
        return Utils.required(destinationPath, "destination_path");
    }

    /**
     * The {@code endpoint_url} property.
     *
     * @return the value, never null
     */
    public String endpointUrl() {
        return Utils.required(endpointUrl, "endpoint_url");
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
     * The {@code insecure} property.
     *
     * @return the value, never null
     */
    public Boolean insecure() {
        return Utils.required(insecure, "insecure");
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
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * Set only on the platform's external target: the retention its operating party must configure
     * there (Object Lock). Required, not verified.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> requiredRetentionDays() {
        return requiredRetentionDays.asOptional();
    }

    /**
     * Days of backups and WAL archives this target keeps before expiring them.
     *
     * @return the value, never null
     */
    public Integer retentionDays() {
        return Utils.required(retentionDays, "retention_days");
    }

    /**
     * The {@code secret_access_key_secret_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> secretAccessKeySecretName() {
        return secretAccessKeySecretName.asOptional();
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
     * The {@code source_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BackupTargetSourceType> sourceType() {
        return sourceType.asOptional();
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
        BackupTargetResponse that = (BackupTargetResponse) o;
        return Objects.equals(accessKeySecretName, that.accessKeySecretName)
                && Objects.equals(bucketName, that.bucketName)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(destinationPath, that.destinationPath)
                && Objects.equals(endpointUrl, that.endpointUrl)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(insecure, that.insecure)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(phase, that.phase)
                && Objects.equals(requiredRetentionDays, that.requiredRetentionDays)
                && Objects.equals(retentionDays, that.retentionDays)
                && Objects.equals(secretAccessKeySecretName, that.secretAccessKeySecretName)
                && Objects.equals(slug, that.slug)
                && Objects.equals(sourceType, that.sourceType)
                && Objects.equals(tags, that.tags)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessKeySecretName,
                bucketName,
                conditions,
                createdAt,
                description,
                destinationPath,
                endpointUrl,
                harborId,
                id,
                insecure,
                name,
                organizationId,
                phase,
                requiredRetentionDays,
                retentionDays,
                secretAccessKeySecretName,
                slug,
                sourceType,
                tags,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BackupTargetResponse{"
                + "accessKeySecretName="
                + accessKeySecretName
                + ", bucketName="
                + bucketName
                + ", conditions="
                + conditions
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", destinationPath="
                + destinationPath
                + ", endpointUrl="
                + endpointUrl
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", insecure="
                + insecure
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", phase="
                + phase
                + ", requiredRetentionDays="
                + requiredRetentionDays
                + ", retentionDays="
                + retentionDays
                + ", secretAccessKeySecretName="
                + secretAccessKeySecretName
                + ", slug="
                + slug
                + ", sourceType="
                + sourceType
                + ", tags="
                + tags
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BackupTargetResponse}. */
    public static final class Builder {
        private JsonField<String> accessKeySecretName = JsonField.missing();
        private JsonField<String> bucketName = JsonField.missing();
        private Object conditions;
        private OffsetDateTime createdAt;
        private JsonField<String> description = JsonField.missing();
        private String destinationPath;
        private String endpointUrl;
        private UUID harborId;
        private UUID id;
        private Boolean insecure;
        private String name;
        private UUID organizationId;
        private String phase;
        private JsonField<Integer> requiredRetentionDays = JsonField.missing();
        private Integer retentionDays;
        private JsonField<String> secretAccessKeySecretName = JsonField.missing();
        private String slug;
        private JsonField<BackupTargetSourceType> sourceType = JsonField.missing();
        private List<String> tags;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_key_secret_name} property.
         *
         * @param accessKeySecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder accessKeySecretName(String accessKeySecretName) {
            this.accessKeySecretName = JsonField.ofNullable(accessKeySecretName);
            return this;
        }

        /**
         * The bucket an <code>internal</code> target was created with (<code>source.bucket_name
         * </code>). <code>null</code> for any other source, or when <code>source_type</code> is.
         *
         * @param bucketName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = JsonField.ofNullable(bucketName);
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
         * The {@code destination_path} property.
         *
         * @param destinationPath the value
         * @return this builder
         */
        public Builder destinationPath(String destinationPath) {
            this.destinationPath = destinationPath;
            return this;
        }

        /**
         * The {@code endpoint_url} property.
         *
         * @param endpointUrl the value
         * @return this builder
         */
        public Builder endpointUrl(String endpointUrl) {
            this.endpointUrl = endpointUrl;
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
         * The {@code insecure} property.
         *
         * @param insecure the value
         * @return this builder
         */
        public Builder insecure(Boolean insecure) {
            this.insecure = insecure;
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
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * Set only on the platform's external target: the retention its operating party must
         * configure there (Object Lock). Required, not verified.
         *
         * @param requiredRetentionDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requiredRetentionDays(Integer requiredRetentionDays) {
            this.requiredRetentionDays = JsonField.ofNullable(requiredRetentionDays);
            return this;
        }

        /**
         * Days of backups and WAL archives this target keeps before expiring them.
         *
         * @param retentionDays the value
         * @return this builder
         */
        public Builder retentionDays(Integer retentionDays) {
            this.retentionDays = retentionDays;
            return this;
        }

        /**
         * The {@code secret_access_key_secret_name} property.
         *
         * @param secretAccessKeySecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder secretAccessKeySecretName(String secretAccessKeySecretName) {
            this.secretAccessKeySecretName = JsonField.ofNullable(secretAccessKeySecretName);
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
         * The {@code source_type} property.
         *
         * @param sourceType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceType(BackupTargetSourceType sourceType) {
            this.sourceType = JsonField.ofNullable(sourceType);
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
         * The {@code BackupTargetResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BackupTargetResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(destinationPath, "destination_path");
            Utils.checkRequired(endpointUrl, "endpoint_url");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(insecure, "insecure");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(retentionDays, "retention_days");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            return new BackupTargetResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BackupTargetResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BackupTargetResponse fromJson(String json) {
        return Utils.parse(json, BackupTargetResponse.class);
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
