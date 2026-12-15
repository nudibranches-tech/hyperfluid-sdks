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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Creates a group or a product; a part is declared in the repository, not created here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateNodeRequest {
    @JsonProperty("kind")
    private NodeKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("new_owner_team")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NewOwnerTeam> newOwnerTeam = JsonField.missing();

    @JsonProperty("owner_group_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> ownerGroupId = JsonField.missing();

    @JsonProperty("parent_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> parentId = JsonField.missing();

    @JsonProperty("seed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NodeSeed> seed = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("start_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SeedFrom> startFrom = JsonField.missing();

    @JsonProperty("steward_group_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> stewardGroupId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateNodeRequest() {}

    private CreateNodeRequest(Builder builder) {
        this.kind = builder.kind;
        this.name = builder.name;
        this.newOwnerTeam = builder.newOwnerTeam;
        this.ownerGroupId = builder.ownerGroupId;
        this.parentId = builder.parentId;
        this.seed = builder.seed;
        this.slug = builder.slug;
        this.startFrom = builder.startFrom;
        this.stewardGroupId = builder.stewardGroupId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateNodeRequest}.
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
        builder.kind = kind;
        builder.name = name;
        builder.newOwnerTeam = newOwnerTeam;
        builder.ownerGroupId = ownerGroupId;
        builder.parentId = parentId;
        builder.seed = seed;
        builder.slug = slug;
        builder.startFrom = startFrom;
        builder.stewardGroupId = stewardGroupId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public NodeKind kind() {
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
     * The {@code new_owner_team} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NewOwnerTeam> newOwnerTeam() {
        return newOwnerTeam.asOptional();
    }

    /**
     * The team that owns it, one of the caller's. Exactly one of this and <code>new_owner_team
     * </code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> ownerGroupId() {
        return ownerGroupId.asOptional();
    }

    /**
     * The group to put it in; absent for the root.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> parentId() {
        return parentId.asOptional();
    }

    /**
     * The {@code seed} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NodeSeed> seed() {
        return seed.asOptional();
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
     * The {@code start_from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SeedFrom> startFrom() {
        return startFrom.asOptional();
    }

    /**
     * A product's steward; a group has none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> stewardGroupId() {
        return stewardGroupId.asOptional();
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
        CreateNodeRequest that = (CreateNodeRequest) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(newOwnerTeam, that.newOwnerTeam)
                && Objects.equals(ownerGroupId, that.ownerGroupId)
                && Objects.equals(parentId, that.parentId)
                && Objects.equals(seed, that.seed)
                && Objects.equals(slug, that.slug)
                && Objects.equals(startFrom, that.startFrom)
                && Objects.equals(stewardGroupId, that.stewardGroupId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                kind,
                name,
                newOwnerTeam,
                ownerGroupId,
                parentId,
                seed,
                slug,
                startFrom,
                stewardGroupId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateNodeRequest{"
                + "kind="
                + kind
                + ", name="
                + name
                + ", newOwnerTeam="
                + newOwnerTeam
                + ", ownerGroupId="
                + ownerGroupId
                + ", parentId="
                + parentId
                + ", seed="
                + seed
                + ", slug="
                + slug
                + ", startFrom="
                + startFrom
                + ", stewardGroupId="
                + stewardGroupId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateNodeRequest}. */
    public static final class Builder {
        private NodeKind kind;
        private String name;
        private JsonField<NewOwnerTeam> newOwnerTeam = JsonField.missing();
        private JsonField<UUID> ownerGroupId = JsonField.missing();
        private JsonField<UUID> parentId = JsonField.missing();
        private JsonField<NodeSeed> seed = JsonField.missing();
        private String slug;
        private JsonField<SeedFrom> startFrom = JsonField.missing();
        private JsonField<UUID> stewardGroupId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(NodeKind kind) {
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
         * The {@code new_owner_team} property.
         *
         * @param newOwnerTeam the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder newOwnerTeam(NewOwnerTeam newOwnerTeam) {
            this.newOwnerTeam = JsonField.ofNullable(newOwnerTeam);
            return this;
        }

        /**
         * The team that owns it, one of the caller's. Exactly one of this and <code>new_owner_team
         * </code>.
         *
         * @param ownerGroupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerGroupId(UUID ownerGroupId) {
            this.ownerGroupId = JsonField.ofNullable(ownerGroupId);
            return this;
        }

        /**
         * The group to put it in; absent for the root.
         *
         * @param parentId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parentId(UUID parentId) {
            this.parentId = JsonField.ofNullable(parentId);
            return this;
        }

        /**
         * The {@code seed} property.
         *
         * @param seed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder seed(NodeSeed seed) {
            this.seed = JsonField.ofNullable(seed);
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
         * The {@code start_from} property.
         *
         * @param startFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startFrom(SeedFrom startFrom) {
            this.startFrom = JsonField.ofNullable(startFrom);
            return this;
        }

        /**
         * A product's steward; a group has none.
         *
         * @param stewardGroupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stewardGroupId(UUID stewardGroupId) {
            this.stewardGroupId = JsonField.ofNullable(stewardGroupId);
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
         * The {@code CreateNodeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateNodeRequest build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(slug, "slug");
            return new CreateNodeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateNodeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateNodeRequest fromJson(String json) {
        return Utils.parse(json, CreateNodeRequest.class);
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
