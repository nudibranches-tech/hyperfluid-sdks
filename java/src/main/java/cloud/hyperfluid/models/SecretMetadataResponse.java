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
public final class SecretMetadataResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    private UUID createdBy;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("owner_user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> ownerUserId = JsonField.missing();

    @JsonProperty("scope")
    private SecretScope scope;

    @JsonProperty("secret_path")
    private String secretPath;

    @JsonProperty("secret_type")
    private SecretType secretType;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SecretMetadataResponse() {}

    private SecretMetadataResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.description = builder.description;
        this.id = builder.id;
        this.name = builder.name;
        this.ownerUserId = builder.ownerUserId;
        this.scope = builder.scope;
        this.secretPath = builder.secretPath;
        this.secretType = builder.secretType;
        this.tags = Utils.copyList(builder.tags);
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SecretMetadataResponse}.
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
        builder.createdBy = createdBy;
        builder.description = description;
        builder.id = id;
        builder.name = name;
        builder.ownerUserId = ownerUserId;
        builder.scope = scope;
        builder.secretPath = secretPath;
        builder.secretType = secretType;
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
     * The {@code created_by} property.
     *
     * @return the value, never null
     */
    public UUID createdBy() {
        return Utils.required(createdBy, "created_by");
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Set only for user-scoped secrets: the owning principal's oidc sub, which is also the second
     * segment of <code>name</code> (<code>users/&lt;owner_user_id&gt;/&lt;leaf&gt;</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> ownerUserId() {
        return ownerUserId.asOptional();
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public SecretScope scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * The {@code secret_path} property.
     *
     * @return the value, never null
     */
    public String secretPath() {
        return Utils.required(secretPath, "secret_path");
    }

    /**
     * The {@code secret_type} property.
     *
     * @return the value, never null
     */
    public SecretType secretType() {
        return Utils.required(secretType, "secret_type");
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
        SecretMetadataResponse that = (SecretMetadataResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(ownerUserId, that.ownerUserId)
                && Objects.equals(scope, that.scope)
                && Objects.equals(secretPath, that.secretPath)
                && Objects.equals(secretType, that.secretType)
                && Objects.equals(tags, that.tags)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                createdBy,
                description,
                id,
                name,
                ownerUserId,
                scope,
                secretPath,
                secretType,
                tags,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SecretMetadataResponse{"
                + "createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", description="
                + description
                + ", id="
                + id
                + ", name="
                + name
                + ", ownerUserId="
                + ownerUserId
                + ", scope="
                + scope
                + ", secretPath="
                + secretPath
                + ", secretType="
                + secretType
                + ", tags="
                + tags
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SecretMetadataResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private UUID createdBy;
        private JsonField<String> description = JsonField.missing();
        private UUID id;
        private String name;
        private JsonField<UUID> ownerUserId = JsonField.missing();
        private SecretScope scope;
        private String secretPath;
        private SecretType secretType;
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
         * The {@code created_by} property.
         *
         * @param createdBy the value
         * @return this builder
         */
        public Builder createdBy(UUID createdBy) {
            this.createdBy = createdBy;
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
         * Set only for user-scoped secrets: the owning principal's oidc sub, which is also the
         * second segment of <code>name</code> (<code>users/&lt;owner_user_id&gt;/&lt;leaf&gt;
         * </code>).
         *
         * @param ownerUserId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerUserId(UUID ownerUserId) {
            this.ownerUserId = JsonField.ofNullable(ownerUserId);
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(SecretScope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * The {@code secret_path} property.
         *
         * @param secretPath the value
         * @return this builder
         */
        public Builder secretPath(String secretPath) {
            this.secretPath = secretPath;
            return this;
        }

        /**
         * The {@code secret_type} property.
         *
         * @param secretType the value
         * @return this builder
         */
        public Builder secretType(SecretType secretType) {
            this.secretType = secretType;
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
         * The {@code SecretMetadataResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SecretMetadataResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(createdBy, "created_by");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(secretPath, "secret_path");
            Utils.checkRequired(secretType, "secret_type");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            return new SecretMetadataResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SecretMetadataResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SecretMetadataResponse fromJson(String json) {
        return Utils.parse(json, SecretMetadataResponse.class);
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
