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
public final class HfKeyValueCacheResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("credentials_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> credentialsSecretName = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> host = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("image")
    private String image;

    @JsonProperty("maxmemory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maxmemory = JsonField.missing();

    @JsonProperty("maxmemory_policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maxmemoryPolicy = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HfKeyValueCacheResponse() {}

    private HfKeyValueCacheResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.credentialsSecretName = builder.credentialsSecretName;
        this.description = builder.description;
        this.harborId = builder.harborId;
        this.host = builder.host;
        this.id = builder.id;
        this.image = builder.image;
        this.maxmemory = builder.maxmemory;
        this.maxmemoryPolicy = builder.maxmemoryPolicy;
        this.message = builder.message;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.phase = builder.phase;
        this.port = builder.port;
        this.slug = builder.slug;
        this.tags = Utils.copyList(builder.tags);
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HfKeyValueCacheResponse}.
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
        builder.credentialsSecretName = credentialsSecretName;
        builder.description = description;
        builder.harborId = harborId;
        builder.host = host;
        builder.id = id;
        builder.image = image;
        builder.maxmemory = maxmemory;
        builder.maxmemoryPolicy = maxmemoryPolicy;
        builder.message = message;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.phase = phase;
        builder.port = port;
        builder.slug = slug;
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
     * The {@code credentials_secret_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> credentialsSecretName() {
        return credentialsSecretName.asOptional();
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
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code host} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> host() {
        return host.asOptional();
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
     * The {@code image} property.
     *
     * @return the value, never null
     */
    public String image() {
        return Utils.required(image, "image");
    }

    /**
     * The {@code maxmemory} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maxmemory() {
        return maxmemory.asOptional();
    }

    /**
     * The {@code maxmemory_policy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maxmemoryPolicy() {
        return maxmemoryPolicy.asOptional();
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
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
     * The {@code port} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> port() {
        return port.asOptional();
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
        HfKeyValueCacheResponse that = (HfKeyValueCacheResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(credentialsSecretName, that.credentialsSecretName)
                && Objects.equals(description, that.description)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(host, that.host)
                && Objects.equals(id, that.id)
                && Objects.equals(image, that.image)
                && Objects.equals(maxmemory, that.maxmemory)
                && Objects.equals(maxmemoryPolicy, that.maxmemoryPolicy)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(phase, that.phase)
                && Objects.equals(port, that.port)
                && Objects.equals(slug, that.slug)
                && Objects.equals(tags, that.tags)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                credentialsSecretName,
                description,
                harborId,
                host,
                id,
                image,
                maxmemory,
                maxmemoryPolicy,
                message,
                name,
                organizationId,
                phase,
                port,
                slug,
                tags,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HfKeyValueCacheResponse{"
                + "createdAt="
                + createdAt
                + ", credentialsSecretName="
                + credentialsSecretName
                + ", description="
                + description
                + ", harborId="
                + harborId
                + ", host="
                + host
                + ", id="
                + id
                + ", image="
                + image
                + ", maxmemory="
                + maxmemory
                + ", maxmemoryPolicy="
                + maxmemoryPolicy
                + ", message="
                + message
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", phase="
                + phase
                + ", port="
                + port
                + ", slug="
                + slug
                + ", tags="
                + tags
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HfKeyValueCacheResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<String> credentialsSecretName = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private UUID harborId;
        private JsonField<String> host = JsonField.missing();
        private UUID id;
        private String image;
        private JsonField<String> maxmemory = JsonField.missing();
        private JsonField<String> maxmemoryPolicy = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String name;
        private UUID organizationId;
        private JsonField<String> phase = JsonField.missing();
        private JsonField<Integer> port = JsonField.missing();
        private String slug;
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
         * The {@code credentials_secret_name} property.
         *
         * @param credentialsSecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder credentialsSecretName(String credentialsSecretName) {
            this.credentialsSecretName = JsonField.ofNullable(credentialsSecretName);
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
         * The {@code host} property.
         *
         * @param host the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder host(String host) {
            this.host = JsonField.ofNullable(host);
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
         * The {@code image} property.
         *
         * @param image the value
         * @return this builder
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * The {@code maxmemory} property.
         *
         * @param maxmemory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxmemory(String maxmemory) {
            this.maxmemory = JsonField.ofNullable(maxmemory);
            return this;
        }

        /**
         * The {@code maxmemory_policy} property.
         *
         * @param maxmemoryPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxmemoryPolicy(String maxmemoryPolicy) {
            this.maxmemoryPolicy = JsonField.ofNullable(maxmemoryPolicy);
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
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
         * The {@code port} property.
         *
         * @param port the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = JsonField.ofNullable(port);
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
         * The {@code HfKeyValueCacheResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HfKeyValueCacheResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(image, "image");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            return new HfKeyValueCacheResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HfKeyValueCacheResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HfKeyValueCacheResponse fromJson(String json) {
        return Utils.parse(json, HfKeyValueCacheResponse.class);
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
