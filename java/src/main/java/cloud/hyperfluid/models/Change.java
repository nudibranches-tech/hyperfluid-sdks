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

/**
 * A Change: a branch of the product's repository, <code>openspec/changes/&lt;slug&gt;/</code> for
 * its Spec side.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Change {
    @JsonProperty("author_id")
    private UUID authorId;

    @JsonProperty("base_sha")
    private String baseSha;

    @JsonProperty("branch")
    private String branch;

    @JsonProperty("closed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> closedAt = JsonField.missing();

    @JsonProperty("closed_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> closedBy = JsonField.missing();

    @JsonProperty("contributors")
    private List<UUID> contributors;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("head_sha")
    private String headSha;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kind")
    private ChangeKind kind;

    @JsonProperty("merged_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> mergedAt = JsonField.missing();

    @JsonProperty("merged_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> mergedBy = JsonField.missing();

    @JsonProperty("merged_sha")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> mergedSha = JsonField.missing();

    @JsonProperty("merged_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> mergedVersion = JsonField.missing();

    @JsonProperty("number")
    private Integer number;

    @JsonProperty("pr_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prUrl = JsonField.missing();

    @JsonProperty("product_id")
    private UUID productId;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("status")
    private ChangeStatus status;

    @JsonProperty("submitted_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> submittedAt = JsonField.missing();

    @JsonProperty("submitted_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> submittedBy = JsonField.missing();

    @JsonProperty("title")
    private String title;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("why")
    private String why;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Change() {}

    private Change(Builder builder) {
        this.authorId = builder.authorId;
        this.baseSha = builder.baseSha;
        this.branch = builder.branch;
        this.closedAt = builder.closedAt;
        this.closedBy = builder.closedBy;
        this.contributors = Utils.copyList(builder.contributors);
        this.createdAt = builder.createdAt;
        this.headSha = builder.headSha;
        this.id = builder.id;
        this.kind = builder.kind;
        this.mergedAt = builder.mergedAt;
        this.mergedBy = builder.mergedBy;
        this.mergedSha = builder.mergedSha;
        this.mergedVersion = builder.mergedVersion;
        this.number = builder.number;
        this.prUrl = builder.prUrl;
        this.productId = builder.productId;
        this.slug = builder.slug;
        this.status = builder.status;
        this.submittedAt = builder.submittedAt;
        this.submittedBy = builder.submittedBy;
        this.title = builder.title;
        this.updatedAt = builder.updatedAt;
        this.why = builder.why;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Change}.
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
        builder.authorId = authorId;
        builder.baseSha = baseSha;
        builder.branch = branch;
        builder.closedAt = closedAt;
        builder.closedBy = closedBy;
        builder.contributors = Utils.mutableList(contributors);
        builder.createdAt = createdAt;
        builder.headSha = headSha;
        builder.id = id;
        builder.kind = kind;
        builder.mergedAt = mergedAt;
        builder.mergedBy = mergedBy;
        builder.mergedSha = mergedSha;
        builder.mergedVersion = mergedVersion;
        builder.number = number;
        builder.prUrl = prUrl;
        builder.productId = productId;
        builder.slug = slug;
        builder.status = status;
        builder.submittedAt = submittedAt;
        builder.submittedBy = submittedBy;
        builder.title = title;
        builder.updatedAt = updatedAt;
        builder.why = why;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code author_id} property.
     *
     * @return the value, never null
     */
    public UUID authorId() {
        return Utils.required(authorId, "author_id");
    }

    /**
     * The commit of <code>main</code> the branch started from, or was last brought up to date with.
     *
     * @return the value, never null
     */
    public String baseSha() {
        return Utils.required(baseSha, "base_sha");
    }

    /**
     * The {@code branch} property.
     *
     * @return the value, never null
     */
    public String branch() {
        return Utils.required(branch, "branch");
    }

    /**
     * The {@code closed_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> closedAt() {
        return closedAt.asOptional();
    }

    /**
     * The {@code closed_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> closedBy() {
        return closedBy.asOptional();
    }

    /**
     * The author and everyone who wrote to the branch or edited its Plan.
     *
     * @return the value, never null
     */
    public List<UUID> contributors() {
        return Utils.required(contributors, "contributors");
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
     * The {@code head_sha} property.
     *
     * @return the value, never null
     */
    public String headSha() {
        return Utils.required(headSha, "head_sha");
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
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ChangeKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code merged_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> mergedAt() {
        return mergedAt.asOptional();
    }

    /**
     * The {@code merged_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> mergedBy() {
        return mergedBy.asOptional();
    }

    /**
     * The commit that became <code>main</code> when the Change merged.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> mergedSha() {
        return mergedSha.asOptional();
    }

    /**
     * The {@code merged_version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> mergedVersion() {
        return mergedVersion.asOptional();
    }

    /**
     * The {@code number} property.
     *
     * @return the value, never null
     */
    public Integer number() {
        return Utils.required(number, "number");
    }

    /**
     * The forge's page for the Change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prUrl() {
        return prUrl.asOptional();
    }

    /**
     * The {@code product_id} property.
     *
     * @return the value, never null
     */
    public UUID productId() {
        return Utils.required(productId, "product_id");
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
    public ChangeStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code submitted_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> submittedAt() {
        return submittedAt.asOptional();
    }

    /**
     * Who submitted it for review, and when; cleared when it is withdrawn.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> submittedBy() {
        return submittedBy.asOptional();
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
     * The {@code why} property.
     *
     * @return the value, never null
     */
    public String why() {
        return Utils.required(why, "why");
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
        Change that = (Change) o;
        return Objects.equals(authorId, that.authorId)
                && Objects.equals(baseSha, that.baseSha)
                && Objects.equals(branch, that.branch)
                && Objects.equals(closedAt, that.closedAt)
                && Objects.equals(closedBy, that.closedBy)
                && Objects.equals(contributors, that.contributors)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(headSha, that.headSha)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(mergedAt, that.mergedAt)
                && Objects.equals(mergedBy, that.mergedBy)
                && Objects.equals(mergedSha, that.mergedSha)
                && Objects.equals(mergedVersion, that.mergedVersion)
                && Objects.equals(number, that.number)
                && Objects.equals(prUrl, that.prUrl)
                && Objects.equals(productId, that.productId)
                && Objects.equals(slug, that.slug)
                && Objects.equals(status, that.status)
                && Objects.equals(submittedAt, that.submittedAt)
                && Objects.equals(submittedBy, that.submittedBy)
                && Objects.equals(title, that.title)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(why, that.why)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                authorId,
                baseSha,
                branch,
                closedAt,
                closedBy,
                contributors,
                createdAt,
                headSha,
                id,
                kind,
                mergedAt,
                mergedBy,
                mergedSha,
                mergedVersion,
                number,
                prUrl,
                productId,
                slug,
                status,
                submittedAt,
                submittedBy,
                title,
                updatedAt,
                why,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Change{"
                + "authorId="
                + authorId
                + ", baseSha="
                + baseSha
                + ", branch="
                + branch
                + ", closedAt="
                + closedAt
                + ", closedBy="
                + closedBy
                + ", contributors="
                + contributors
                + ", createdAt="
                + createdAt
                + ", headSha="
                + headSha
                + ", id="
                + id
                + ", kind="
                + kind
                + ", mergedAt="
                + mergedAt
                + ", mergedBy="
                + mergedBy
                + ", mergedSha="
                + mergedSha
                + ", mergedVersion="
                + mergedVersion
                + ", number="
                + number
                + ", prUrl="
                + prUrl
                + ", productId="
                + productId
                + ", slug="
                + slug
                + ", status="
                + status
                + ", submittedAt="
                + submittedAt
                + ", submittedBy="
                + submittedBy
                + ", title="
                + title
                + ", updatedAt="
                + updatedAt
                + ", why="
                + why
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Change}. */
    public static final class Builder {
        private UUID authorId;
        private String baseSha;
        private String branch;
        private JsonField<OffsetDateTime> closedAt = JsonField.missing();
        private JsonField<UUID> closedBy = JsonField.missing();
        private List<UUID> contributors;
        private OffsetDateTime createdAt;
        private String headSha;
        private UUID id;
        private ChangeKind kind;
        private JsonField<OffsetDateTime> mergedAt = JsonField.missing();
        private JsonField<UUID> mergedBy = JsonField.missing();
        private JsonField<String> mergedSha = JsonField.missing();
        private JsonField<Integer> mergedVersion = JsonField.missing();
        private Integer number;
        private JsonField<String> prUrl = JsonField.missing();
        private UUID productId;
        private String slug;
        private ChangeStatus status;
        private JsonField<OffsetDateTime> submittedAt = JsonField.missing();
        private JsonField<UUID> submittedBy = JsonField.missing();
        private String title;
        private OffsetDateTime updatedAt;
        private String why;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code author_id} property.
         *
         * @param authorId the value
         * @return this builder
         */
        public Builder authorId(UUID authorId) {
            this.authorId = authorId;
            return this;
        }

        /**
         * The commit of <code>main</code> the branch started from, or was last brought up to date
         * with.
         *
         * @param baseSha the value
         * @return this builder
         */
        public Builder baseSha(String baseSha) {
            this.baseSha = baseSha;
            return this;
        }

        /**
         * The {@code branch} property.
         *
         * @param branch the value
         * @return this builder
         */
        public Builder branch(String branch) {
            this.branch = branch;
            return this;
        }

        /**
         * The {@code closed_at} property.
         *
         * @param closedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder closedAt(OffsetDateTime closedAt) {
            this.closedAt = JsonField.ofNullable(closedAt);
            return this;
        }

        /**
         * The {@code closed_by} property.
         *
         * @param closedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder closedBy(UUID closedBy) {
            this.closedBy = JsonField.ofNullable(closedBy);
            return this;
        }

        /**
         * The author and everyone who wrote to the branch or edited its Plan.
         *
         * @param contributors the value
         * @return this builder
         */
        public Builder contributors(List<UUID> contributors) {
            this.contributors = Utils.mutableList(contributors);
            return this;
        }

        /**
         * Adds an item to {@code contributors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addContributorsItem(UUID item) {
            if (this.contributors == null) {
                this.contributors = new ArrayList<>();
            }
            this.contributors.add(item);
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
         * The {@code head_sha} property.
         *
         * @param headSha the value
         * @return this builder
         */
        public Builder headSha(String headSha) {
            this.headSha = headSha;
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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ChangeKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code merged_at} property.
         *
         * @param mergedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mergedAt(OffsetDateTime mergedAt) {
            this.mergedAt = JsonField.ofNullable(mergedAt);
            return this;
        }

        /**
         * The {@code merged_by} property.
         *
         * @param mergedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mergedBy(UUID mergedBy) {
            this.mergedBy = JsonField.ofNullable(mergedBy);
            return this;
        }

        /**
         * The commit that became <code>main</code> when the Change merged.
         *
         * @param mergedSha the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mergedSha(String mergedSha) {
            this.mergedSha = JsonField.ofNullable(mergedSha);
            return this;
        }

        /**
         * The {@code merged_version} property.
         *
         * @param mergedVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mergedVersion(Integer mergedVersion) {
            this.mergedVersion = JsonField.ofNullable(mergedVersion);
            return this;
        }

        /**
         * The {@code number} property.
         *
         * @param number the value
         * @return this builder
         */
        public Builder number(Integer number) {
            this.number = number;
            return this;
        }

        /**
         * The forge's page for the Change.
         *
         * @param prUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prUrl(String prUrl) {
            this.prUrl = JsonField.ofNullable(prUrl);
            return this;
        }

        /**
         * The {@code product_id} property.
         *
         * @param productId the value
         * @return this builder
         */
        public Builder productId(UUID productId) {
            this.productId = productId;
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
        public Builder status(ChangeStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code submitted_at} property.
         *
         * @param submittedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder submittedAt(OffsetDateTime submittedAt) {
            this.submittedAt = JsonField.ofNullable(submittedAt);
            return this;
        }

        /**
         * Who submitted it for review, and when; cleared when it is withdrawn.
         *
         * @param submittedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder submittedBy(UUID submittedBy) {
            this.submittedBy = JsonField.ofNullable(submittedBy);
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code why} property.
         *
         * @param why the value
         * @return this builder
         */
        public Builder why(String why) {
            this.why = why;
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
         * The {@code Change}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Change build() {
            Utils.checkRequired(authorId, "author_id");
            Utils.checkRequired(baseSha, "base_sha");
            Utils.checkRequired(branch, "branch");
            Utils.checkRequired(contributors, "contributors");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(headSha, "head_sha");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(number, "number");
            Utils.checkRequired(productId, "product_id");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(why, "why");
            return new Change(this);
        }
    }

    /**
     * Parse {@code json} as {@code Change}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Change fromJson(String json) {
        return Utils.parse(json, Change.class);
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
