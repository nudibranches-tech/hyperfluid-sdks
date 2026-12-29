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
 * A resource carrying one of the asked tags.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TaggedResource {
    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("harbor_slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> harborSlug = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private TaggedKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("parent_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> parentId = JsonField.missing();

    @JsonProperty("scheduled")
    private Boolean scheduled;

    @JsonProperty("slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> slug = JsonField.missing();

    @JsonProperty("tags")
    private List<String> tags;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TaggedResource() {}

    private TaggedResource(Builder builder) {
        this.harborId = builder.harborId;
        this.harborSlug = builder.harborSlug;
        this.id = builder.id;
        this.kind = builder.kind;
        this.name = builder.name;
        this.parentId = builder.parentId;
        this.scheduled = builder.scheduled;
        this.slug = builder.slug;
        this.tags = Utils.copyList(builder.tags);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TaggedResource}.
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
        builder.harborId = harborId;
        builder.harborSlug = harborSlug;
        builder.id = id;
        builder.kind = kind;
        builder.name = name;
        builder.parentId = parentId;
        builder.scheduled = scheduled;
        builder.slug = slug;
        builder.tags = Utils.mutableList(tags);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>null</code> for a kind that belongs to no environment (secrets).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * The environment's slug, to build the resource's link without a second request.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> harborSlug() {
        return harborSlug.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public TaggedKind kind() {
        return Utils.required(kind, "kind");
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
     * The parent resource: the managed PostgreSQL of a user, the VM of a VM user, the data dock of
     * a saved query.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> parentId() {
        return parentId.asOptional();
    }

    /**
     * A saved query with a schedule, which opens on its scheduled-query page; <code>false</code>
     * for every other resource.
     *
     * @return the value, never null
     */
    public Boolean scheduled() {
        return Utils.required(scheduled, "scheduled");
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> slug() {
        return slug.asOptional();
    }

    /**
     * Every tag of the resource, in its stored order.
     *
     * @return the value, never null
     */
    public List<String> tags() {
        return Utils.required(tags, "tags");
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
        TaggedResource that = (TaggedResource) o;
        return Objects.equals(harborId, that.harborId)
                && Objects.equals(harborSlug, that.harborSlug)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(parentId, that.parentId)
                && Objects.equals(scheduled, that.scheduled)
                && Objects.equals(slug, that.slug)
                && Objects.equals(tags, that.tags)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                harborId,
                harborSlug,
                id,
                kind,
                name,
                parentId,
                scheduled,
                slug,
                tags,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TaggedResource{"
                + "harborId="
                + harborId
                + ", harborSlug="
                + harborSlug
                + ", id="
                + id
                + ", kind="
                + kind
                + ", name="
                + name
                + ", parentId="
                + parentId
                + ", scheduled="
                + scheduled
                + ", slug="
                + slug
                + ", tags="
                + tags
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TaggedResource}. */
    public static final class Builder {
        private JsonField<UUID> harborId = JsonField.missing();
        private JsonField<String> harborSlug = JsonField.missing();
        private String id;
        private TaggedKind kind;
        private String name;
        private JsonField<String> parentId = JsonField.missing();
        private Boolean scheduled;
        private JsonField<String> slug = JsonField.missing();
        private List<String> tags;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>null</code> for a kind that belongs to no environment (secrets).
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * The environment's slug, to build the resource's link without a second request.
         *
         * @param harborSlug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborSlug(String harborSlug) {
            this.harborSlug = JsonField.ofNullable(harborSlug);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(TaggedKind kind) {
            this.kind = kind;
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
         * The parent resource: the managed PostgreSQL of a user, the VM of a VM user, the data dock
         * of a saved query.
         *
         * @param parentId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parentId(String parentId) {
            this.parentId = JsonField.ofNullable(parentId);
            return this;
        }

        /**
         * A saved query with a schedule, which opens on its scheduled-query page; <code>false
         * </code> for every other resource.
         *
         * @param scheduled the value
         * @return this builder
         */
        public Builder scheduled(Boolean scheduled) {
            this.scheduled = scheduled;
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = JsonField.ofNullable(slug);
            return this;
        }

        /**
         * Every tag of the resource, in its stored order.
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
         * The {@code TaggedResource}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TaggedResource build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(scheduled, "scheduled");
            Utils.checkRequired(tags, "tags");
            return new TaggedResource(this);
        }
    }

    /**
     * Parse {@code json} as {@code TaggedResource}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TaggedResource fromJson(String json) {
        return Utils.parse(json, TaggedResource.class);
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
