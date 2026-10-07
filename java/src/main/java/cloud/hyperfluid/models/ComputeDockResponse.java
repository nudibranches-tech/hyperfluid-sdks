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
public final class ComputeDockResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("engine")
    private String engine;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("partitions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<ComputeDockPartitionStatus>> partitions = JsonField.missing();

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("rest_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> restEndpoint = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("ssh_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sshEndpoint = JsonField.missing();

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ComputeDockResponse() {}

    private ComputeDockResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.enabled = builder.enabled;
        this.engine = builder.engine;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.partitions = builder.partitions.map(Utils::copyList);
        this.phase = builder.phase;
        this.restEndpoint = builder.restEndpoint;
        this.slug = builder.slug;
        this.sshEndpoint = builder.sshEndpoint;
        this.tags = Utils.copyList(builder.tags);
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ComputeDockResponse}.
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
        builder.createdAt = createdAt;
        builder.description = description;
        builder.enabled = enabled;
        builder.engine = engine;
        builder.harborId = harborId;
        builder.id = id;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.partitions = partitions.map(Utils::mutableList);
        builder.phase = phase;
        builder.restEndpoint = restEndpoint;
        builder.slug = slug;
        builder.sshEndpoint = sshEndpoint;
        builder.tags = Utils.mutableList(tags);
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code engine} property.
     *
     * @return the value, never null
     */
    public String engine() {
        return Utils.required(engine, "engine");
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
     * The {@code partitions} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<ComputeDockPartitionStatus>> partitions() {
        return partitions.asOptional();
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
     * The {@code rest_endpoint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> restEndpoint() {
        return restEndpoint.asOptional();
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
     * The {@code ssh_endpoint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sshEndpoint() {
        return sshEndpoint.asOptional();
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
        ComputeDockResponse that = (ComputeDockResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(engine, that.engine)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(partitions, that.partitions)
                && Objects.equals(phase, that.phase)
                && Objects.equals(restEndpoint, that.restEndpoint)
                && Objects.equals(slug, that.slug)
                && Objects.equals(sshEndpoint, that.sshEndpoint)
                && Objects.equals(tags, that.tags)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                description,
                enabled,
                engine,
                harborId,
                id,
                name,
                organizationId,
                partitions,
                phase,
                restEndpoint,
                slug,
                sshEndpoint,
                tags,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ComputeDockResponse{"
                + "createdAt="
                + createdAt
                + ", description="
                + description
                + ", enabled="
                + enabled
                + ", engine="
                + engine
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", partitions="
                + partitions
                + ", phase="
                + phase
                + ", restEndpoint="
                + restEndpoint
                + ", slug="
                + slug
                + ", sshEndpoint="
                + sshEndpoint
                + ", tags="
                + tags
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ComputeDockResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<String> description = JsonField.missing();
        private Boolean enabled;
        private String engine;
        private UUID harborId;
        private UUID id;
        private String name;
        private UUID organizationId;
        private JsonField<List<ComputeDockPartitionStatus>> partitions = JsonField.missing();
        private JsonField<String> phase = JsonField.missing();
        private JsonField<String> restEndpoint = JsonField.missing();
        private String slug;
        private JsonField<String> sshEndpoint = JsonField.missing();
        private List<String> tags;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code engine} property.
         *
         * @param engine the value
         * @return this builder
         */
        public Builder engine(String engine) {
            this.engine = engine;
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
         * The {@code partitions} property.
         *
         * @param partitions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder partitions(List<ComputeDockPartitionStatus> partitions) {
            this.partitions = JsonField.ofNullable(Utils.mutableList(partitions));
            return this;
        }

        /**
         * Adds an item to {@code partitions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartitionsItem(ComputeDockPartitionStatus item) {
            List<ComputeDockPartitionStatus> items = this.partitions.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.partitions = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code rest_endpoint} property.
         *
         * @param restEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder restEndpoint(String restEndpoint) {
            this.restEndpoint = JsonField.ofNullable(restEndpoint);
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
         * The {@code ssh_endpoint} property.
         *
         * @param sshEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sshEndpoint(String sshEndpoint) {
            this.sshEndpoint = JsonField.ofNullable(sshEndpoint);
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
         * The {@code ComputeDockResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ComputeDockResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(engine, "engine");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            return new ComputeDockResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ComputeDockResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ComputeDockResponse fromJson(String json) {
        return Utils.parse(json, ComputeDockResponse.class);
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
