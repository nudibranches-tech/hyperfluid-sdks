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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReleaseSummary {
    @JsonProperty("commit_sha")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitSha = JsonField.missing();

    @JsonProperty("content_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> contentHash = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    private UUID createdBy;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("number")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> number = JsonField.missing();

    @JsonProperty("patch")
    private Integer patch;

    @JsonProperty("spec_version")
    private Integer specVersion;

    @JsonProperty("stage")
    private ReleaseStage stage;

    @JsonProperty("status")
    private ReleaseStatus status;

    @JsonProperty("superseded_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> supersededBy = JsonField.missing();

    @JsonProperty("tag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tag = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReleaseSummary() {}

    private ReleaseSummary(Builder builder) {
        this.commitSha = builder.commitSha;
        this.contentHash = builder.contentHash;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.id = builder.id;
        this.number = builder.number;
        this.patch = builder.patch;
        this.specVersion = builder.specVersion;
        this.stage = builder.stage;
        this.status = builder.status;
        this.supersededBy = builder.supersededBy;
        this.tag = builder.tag;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReleaseSummary}.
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
        builder.commitSha = commitSha;
        builder.contentHash = contentHash;
        builder.createdAt = createdAt;
        builder.createdBy = createdBy;
        builder.id = id;
        builder.number = number;
        builder.patch = patch;
        builder.specVersion = specVersion;
        builder.stage = stage;
        builder.status = status;
        builder.supersededBy = supersededBy;
        builder.tag = tag;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The commit of <code>main</code> it is made of.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> commitSha() {
        return commitSha.asOptional();
    }

    /**
     * The {@code content_hash} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> contentHash() {
        return contentHash.asOptional();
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * <code>N</code>, cut when the release is made.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> number() {
        return number.asOptional();
    }

    /**
     * <code>N.k</code>: a patch on release N (S4); 0 for a release.
     *
     * @return the value, never null
     */
    public Integer patch() {
        return Utils.required(patch, "patch");
    }

    /**
     * The {@code spec_version} property.
     *
     * @return the value, never null
     */
    public Integer specVersion() {
        return Utils.required(specVersion, "spec_version");
    }

    /**
     * The {@code stage} property.
     *
     * @return the value, never null
     */
    public ReleaseStage stage() {
        return Utils.required(stage, "stage");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public ReleaseStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The release that replaced it before it reached Production.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> supersededBy() {
        return supersededBy.asOptional();
    }

    /**
     * The forge tag on that commit, <code>&lt;slug&gt;/r&lt;N&gt;</code>, once it is built.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tag() {
        return tag.asOptional();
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
        ReleaseSummary that = (ReleaseSummary) o;
        return Objects.equals(commitSha, that.commitSha)
                && Objects.equals(contentHash, that.contentHash)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(id, that.id)
                && Objects.equals(number, that.number)
                && Objects.equals(patch, that.patch)
                && Objects.equals(specVersion, that.specVersion)
                && Objects.equals(stage, that.stage)
                && Objects.equals(status, that.status)
                && Objects.equals(supersededBy, that.supersededBy)
                && Objects.equals(tag, that.tag)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                commitSha,
                contentHash,
                createdAt,
                createdBy,
                id,
                number,
                patch,
                specVersion,
                stage,
                status,
                supersededBy,
                tag,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ReleaseSummary{"
                + "commitSha="
                + commitSha
                + ", contentHash="
                + contentHash
                + ", createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", id="
                + id
                + ", number="
                + number
                + ", patch="
                + patch
                + ", specVersion="
                + specVersion
                + ", stage="
                + stage
                + ", status="
                + status
                + ", supersededBy="
                + supersededBy
                + ", tag="
                + tag
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReleaseSummary}. */
    public static final class Builder {
        private JsonField<String> commitSha = JsonField.missing();
        private JsonField<String> contentHash = JsonField.missing();
        private OffsetDateTime createdAt;
        private UUID createdBy;
        private UUID id;
        private JsonField<Integer> number = JsonField.missing();
        private Integer patch;
        private Integer specVersion;
        private ReleaseStage stage;
        private ReleaseStatus status;
        private JsonField<UUID> supersededBy = JsonField.missing();
        private JsonField<String> tag = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The commit of <code>main</code> it is made of.
         *
         * @param commitSha the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = JsonField.ofNullable(commitSha);
            return this;
        }

        /**
         * The {@code content_hash} property.
         *
         * @param contentHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contentHash(String contentHash) {
            this.contentHash = JsonField.ofNullable(contentHash);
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
         * <code>N</code>, cut when the release is made.
         *
         * @param number the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder number(Integer number) {
            this.number = JsonField.ofNullable(number);
            return this;
        }

        /**
         * <code>N.k</code>: a patch on release N (S4); 0 for a release.
         *
         * @param patch the value
         * @return this builder
         */
        public Builder patch(Integer patch) {
            this.patch = patch;
            return this;
        }

        /**
         * The {@code spec_version} property.
         *
         * @param specVersion the value
         * @return this builder
         */
        public Builder specVersion(Integer specVersion) {
            this.specVersion = specVersion;
            return this;
        }

        /**
         * The {@code stage} property.
         *
         * @param stage the value
         * @return this builder
         */
        public Builder stage(ReleaseStage stage) {
            this.stage = stage;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(ReleaseStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The release that replaced it before it reached Production.
         *
         * @param supersededBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder supersededBy(UUID supersededBy) {
            this.supersededBy = JsonField.ofNullable(supersededBy);
            return this;
        }

        /**
         * The forge tag on that commit, <code>&lt;slug&gt;/r&lt;N&gt;</code>, once it is built.
         *
         * @param tag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = JsonField.ofNullable(tag);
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
         * The {@code ReleaseSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReleaseSummary build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(createdBy, "created_by");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(patch, "patch");
            Utils.checkRequired(specVersion, "spec_version");
            Utils.checkRequired(stage, "stage");
            Utils.checkRequired(status, "status");
            return new ReleaseSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReleaseSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ReleaseSummary fromJson(String json) {
        return Utils.parse(json, ReleaseSummary.class);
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
