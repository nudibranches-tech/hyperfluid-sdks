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
public final class ManagedPostgresqlUserResponse {
    @JsonProperty("conditions")
    private Object conditions;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("managed_postgresql_id")
    private UUID managedPostgresqlId;

    @JsonProperty("observed_permission_level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> observedPermissionLevel = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("permission_level")
    private String permissionLevel;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("username")
    private String username;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlUserResponse() {}

    private ManagedPostgresqlUserResponse(Builder builder) {
        this.conditions = builder.conditions;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.id = builder.id;
        this.managedPostgresqlId = builder.managedPostgresqlId;
        this.observedPermissionLevel = builder.observedPermissionLevel;
        this.organizationId = builder.organizationId;
        this.permissionLevel = builder.permissionLevel;
        this.phase = builder.phase;
        this.slug = builder.slug;
        this.tags = Utils.copyList(builder.tags);
        this.updatedAt = builder.updatedAt;
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlUserResponse}.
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
        builder.conditions = conditions;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.id = id;
        builder.managedPostgresqlId = managedPostgresqlId;
        builder.observedPermissionLevel = observedPermissionLevel;
        builder.organizationId = organizationId;
        builder.permissionLevel = permissionLevel;
        builder.phase = phase;
        builder.slug = slug;
        builder.tags = Utils.mutableList(tags);
        builder.updatedAt = updatedAt;
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code managed_postgresql_id} property.
     *
     * @return the value, never null
     */
    public UUID managedPostgresqlId() {
        return Utils.required(managedPostgresqlId, "managed_postgresql_id");
    }

    /**
     * The {@code observed_permission_level} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> observedPermissionLevel() {
        return observedPermissionLevel.asOptional();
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
     * The {@code permission_level} property.
     *
     * @return the value, never null
     */
    public String permissionLevel() {
        return Utils.required(permissionLevel, "permission_level");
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
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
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
     * The {@code username} property.
     *
     * @return the value, never null
     */
    public String username() {
        return Utils.required(username, "username");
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
        ManagedPostgresqlUserResponse that = (ManagedPostgresqlUserResponse) o;
        return Objects.equals(conditions, that.conditions)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(managedPostgresqlId, that.managedPostgresqlId)
                && Objects.equals(observedPermissionLevel, that.observedPermissionLevel)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(permissionLevel, that.permissionLevel)
                && Objects.equals(phase, that.phase)
                && Objects.equals(slug, that.slug)
                && Objects.equals(tags, that.tags)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                conditions,
                createdAt,
                description,
                id,
                managedPostgresqlId,
                observedPermissionLevel,
                organizationId,
                permissionLevel,
                phase,
                slug,
                tags,
                updatedAt,
                username,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlUserResponse{"
                + "conditions="
                + conditions
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", id="
                + id
                + ", managedPostgresqlId="
                + managedPostgresqlId
                + ", observedPermissionLevel="
                + observedPermissionLevel
                + ", organizationId="
                + organizationId
                + ", permissionLevel="
                + permissionLevel
                + ", phase="
                + phase
                + ", slug="
                + slug
                + ", tags="
                + tags
                + ", updatedAt="
                + updatedAt
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlUserResponse}. */
    public static final class Builder {
        private Object conditions;
        private OffsetDateTime createdAt;
        private JsonField<String> description = JsonField.missing();
        private UUID id;
        private UUID managedPostgresqlId;
        private JsonField<String> observedPermissionLevel = JsonField.missing();
        private UUID organizationId;
        private String permissionLevel;
        private JsonField<String> phase = JsonField.missing();
        private String slug;
        private List<String> tags;
        private OffsetDateTime updatedAt;
        private String username;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code managed_postgresql_id} property.
         *
         * @param managedPostgresqlId the value
         * @return this builder
         */
        public Builder managedPostgresqlId(UUID managedPostgresqlId) {
            this.managedPostgresqlId = managedPostgresqlId;
            return this;
        }

        /**
         * The {@code observed_permission_level} property.
         *
         * @param observedPermissionLevel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder observedPermissionLevel(String observedPermissionLevel) {
            this.observedPermissionLevel = JsonField.ofNullable(observedPermissionLevel);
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
         * The {@code permission_level} property.
         *
         * @param permissionLevel the value
         * @return this builder
         */
        public Builder permissionLevel(String permissionLevel) {
            this.permissionLevel = permissionLevel;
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
         * The {@code username} property.
         *
         * @param username the value
         * @return this builder
         */
        public Builder username(String username) {
            this.username = username;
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
         * The {@code ManagedPostgresqlUserResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlUserResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(managedPostgresqlId, "managed_postgresql_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(permissionLevel, "permission_level");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(username, "username");
            return new ManagedPostgresqlUserResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlUserResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlUserResponse fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlUserResponse.class);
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
