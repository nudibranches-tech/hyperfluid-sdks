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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A node of the Tree as stored. The fields of the other kinds are absent.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Node {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    private UUID createdBy;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("indexed_sha")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> indexedSha = JsonField.missing();

    @JsonProperty("kind")
    private NodeKind kind;

    @JsonProperty("main_branch")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> mainBranch = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("owner_group_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> ownerGroupId = JsonField.missing();

    @JsonProperty("parent_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> parentId = JsonField.missing();

    @JsonProperty("part_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PartKind> partKind = JsonField.missing();

    @JsonProperty("part_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> partPath = JsonField.missing();

    @JsonProperty("release_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseMode> releaseMode = JsonField.missing();

    @JsonProperty("repo_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> repoName = JsonField.missing();

    @JsonProperty("repo_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> repoPath = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("spec_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> specHash = JsonField.missing();

    @JsonProperty("spec_version")
    private Integer specVersion;

    @JsonProperty("steward_group_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> stewardGroupId = JsonField.missing();

    @JsonProperty("steward_required")
    private Boolean stewardRequired;

    @JsonProperty("template")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> template = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Node() {}

    private Node(Builder builder) {
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.indexedSha = builder.indexedSha;
        this.kind = builder.kind;
        this.mainBranch = builder.mainBranch;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.ownerGroupId = builder.ownerGroupId;
        this.parentId = builder.parentId;
        this.partKind = builder.partKind;
        this.partPath = builder.partPath;
        this.releaseMode = builder.releaseMode;
        this.repoName = builder.repoName;
        this.repoPath = builder.repoPath;
        this.slug = builder.slug;
        this.specHash = builder.specHash;
        this.specVersion = builder.specVersion;
        this.stewardGroupId = builder.stewardGroupId;
        this.stewardRequired = builder.stewardRequired;
        this.template = builder.template;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Node}.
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
        builder.harborId = harborId;
        builder.id = id;
        builder.indexedSha = indexedSha;
        builder.kind = kind;
        builder.mainBranch = mainBranch;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.ownerGroupId = ownerGroupId;
        builder.parentId = parentId;
        builder.partKind = partKind;
        builder.partPath = partPath;
        builder.releaseMode = releaseMode;
        builder.repoName = repoName;
        builder.repoPath = repoPath;
        builder.slug = slug;
        builder.specHash = specHash;
        builder.specVersion = specVersion;
        builder.stewardGroupId = stewardGroupId;
        builder.stewardRequired = stewardRequired;
        builder.template = template;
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
     * The harbor of the catalog the node belongs to (ADR-0060 D12).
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
     * Product: the commit of <code>main</code> the index was last built from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> indexedSha() {
        return indexedSha.asOptional();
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
     * The {@code main_branch} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> mainBranch() {
        return mainBranch.asOptional();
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
     * The {@code owner_group_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> ownerGroupId() {
        return ownerGroupId.asOptional();
    }

    /**
     * The {@code parent_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> parentId() {
        return parentId.asOptional();
    }

    /**
     * The {@code part_kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PartKind> partKind() {
        return partKind.asOptional();
    }

    /**
     * Part: its directory in the repository.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> partPath() {
        return partPath.asOptional();
    }

    /**
     * The {@code release_mode} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseMode> releaseMode() {
        return releaseMode.asOptional();
    }

    /**
     * Product: the repository, created with the forge.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> repoName() {
        return repoName.asOptional();
    }

    /**
     * Product: where the product sits in its repository (a monorepo has several).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> repoPath() {
        return repoPath.asOptional();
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
     * The {@code spec_hash} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> specHash() {
        return specHash.asOptional();
    }

    /**
     * Product: the version of the Spec at the head; 0 before the first merge.
     *
     * @return the value, never null
     */
    public Integer specVersion() {
        return Utils.required(specVersion, "spec_version");
    }

    /**
     * A group has none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> stewardGroupId() {
        return stewardGroupId.asOptional();
    }

    /**
     * Once a steward was set, technical and code approvals never fall back to the owner.
     *
     * @return the value, never null
     */
    public Boolean stewardRequired() {
        return Utils.required(stewardRequired, "steward_required");
    }

    /**
     * Product: the template it was created from; absent when it started from no template.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> template() {
        return template.asOptional();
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
        Node that = (Node) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(indexedSha, that.indexedSha)
                && Objects.equals(kind, that.kind)
                && Objects.equals(mainBranch, that.mainBranch)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(ownerGroupId, that.ownerGroupId)
                && Objects.equals(parentId, that.parentId)
                && Objects.equals(partKind, that.partKind)
                && Objects.equals(partPath, that.partPath)
                && Objects.equals(releaseMode, that.releaseMode)
                && Objects.equals(repoName, that.repoName)
                && Objects.equals(repoPath, that.repoPath)
                && Objects.equals(slug, that.slug)
                && Objects.equals(specHash, that.specHash)
                && Objects.equals(specVersion, that.specVersion)
                && Objects.equals(stewardGroupId, that.stewardGroupId)
                && Objects.equals(stewardRequired, that.stewardRequired)
                && Objects.equals(template, that.template)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                createdBy,
                harborId,
                id,
                indexedSha,
                kind,
                mainBranch,
                name,
                organizationId,
                ownerGroupId,
                parentId,
                partKind,
                partPath,
                releaseMode,
                repoName,
                repoPath,
                slug,
                specHash,
                specVersion,
                stewardGroupId,
                stewardRequired,
                template,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Node{"
                + "createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", indexedSha="
                + indexedSha
                + ", kind="
                + kind
                + ", mainBranch="
                + mainBranch
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", ownerGroupId="
                + ownerGroupId
                + ", parentId="
                + parentId
                + ", partKind="
                + partKind
                + ", partPath="
                + partPath
                + ", releaseMode="
                + releaseMode
                + ", repoName="
                + repoName
                + ", repoPath="
                + repoPath
                + ", slug="
                + slug
                + ", specHash="
                + specHash
                + ", specVersion="
                + specVersion
                + ", stewardGroupId="
                + stewardGroupId
                + ", stewardRequired="
                + stewardRequired
                + ", template="
                + template
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Node}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private UUID createdBy;
        private UUID harborId;
        private UUID id;
        private JsonField<String> indexedSha = JsonField.missing();
        private NodeKind kind;
        private JsonField<String> mainBranch = JsonField.missing();
        private String name;
        private UUID organizationId;
        private JsonField<UUID> ownerGroupId = JsonField.missing();
        private JsonField<UUID> parentId = JsonField.missing();
        private JsonField<PartKind> partKind = JsonField.missing();
        private JsonField<String> partPath = JsonField.missing();
        private JsonField<ReleaseMode> releaseMode = JsonField.missing();
        private JsonField<String> repoName = JsonField.missing();
        private JsonField<String> repoPath = JsonField.missing();
        private String slug;
        private JsonField<String> specHash = JsonField.missing();
        private Integer specVersion;
        private JsonField<UUID> stewardGroupId = JsonField.missing();
        private Boolean stewardRequired;
        private JsonField<String> template = JsonField.missing();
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
         * The harbor of the catalog the node belongs to (ADR-0060 D12).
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
         * Product: the commit of <code>main</code> the index was last built from.
         *
         * @param indexedSha the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder indexedSha(String indexedSha) {
            this.indexedSha = JsonField.ofNullable(indexedSha);
            return this;
        }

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
         * The {@code main_branch} property.
         *
         * @param mainBranch the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mainBranch(String mainBranch) {
            this.mainBranch = JsonField.ofNullable(mainBranch);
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
         * The {@code owner_group_id} property.
         *
         * @param ownerGroupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerGroupId(UUID ownerGroupId) {
            this.ownerGroupId = JsonField.ofNullable(ownerGroupId);
            return this;
        }

        /**
         * The {@code parent_id} property.
         *
         * @param parentId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parentId(UUID parentId) {
            this.parentId = JsonField.ofNullable(parentId);
            return this;
        }

        /**
         * The {@code part_kind} property.
         *
         * @param partKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder partKind(PartKind partKind) {
            this.partKind = JsonField.ofNullable(partKind);
            return this;
        }

        /**
         * Part: its directory in the repository.
         *
         * @param partPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder partPath(String partPath) {
            this.partPath = JsonField.ofNullable(partPath);
            return this;
        }

        /**
         * The {@code release_mode} property.
         *
         * @param releaseMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder releaseMode(ReleaseMode releaseMode) {
            this.releaseMode = JsonField.ofNullable(releaseMode);
            return this;
        }

        /**
         * Product: the repository, created with the forge.
         *
         * @param repoName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repoName(String repoName) {
            this.repoName = JsonField.ofNullable(repoName);
            return this;
        }

        /**
         * Product: where the product sits in its repository (a monorepo has several).
         *
         * @param repoPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repoPath(String repoPath) {
            this.repoPath = JsonField.ofNullable(repoPath);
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
         * The {@code spec_hash} property.
         *
         * @param specHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder specHash(String specHash) {
            this.specHash = JsonField.ofNullable(specHash);
            return this;
        }

        /**
         * Product: the version of the Spec at the head; 0 before the first merge.
         *
         * @param specVersion the value
         * @return this builder
         */
        public Builder specVersion(Integer specVersion) {
            this.specVersion = specVersion;
            return this;
        }

        /**
         * A group has none.
         *
         * @param stewardGroupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stewardGroupId(UUID stewardGroupId) {
            this.stewardGroupId = JsonField.ofNullable(stewardGroupId);
            return this;
        }

        /**
         * Once a steward was set, technical and code approvals never fall back to the owner.
         *
         * @param stewardRequired the value
         * @return this builder
         */
        public Builder stewardRequired(Boolean stewardRequired) {
            this.stewardRequired = stewardRequired;
            return this;
        }

        /**
         * Product: the template it was created from; absent when it started from no template.
         *
         * @param template the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder template(String template) {
            this.template = JsonField.ofNullable(template);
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
         * The {@code Node}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Node build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(createdBy, "created_by");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(specVersion, "spec_version");
            Utils.checkRequired(stewardRequired, "steward_required");
            Utils.checkRequired(updatedAt, "updated_at");
            return new Node(this);
        }
    }

    /**
     * Parse {@code json} as {@code Node}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Node fromJson(String json) {
        return Utils.parse(json, Node.class);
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
