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
 * The run, as the JSON export describes it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamExportedRun {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("git_ref")
    private String gitRef;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("lineage")
    private RedTeamLineage lineage;

    @JsonProperty("profile")
    private RedTeamProfile profile;

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("repository_url")
    private String repositoryUrl;

    @JsonProperty("skill_commit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> skillCommit = JsonField.missing();

    @JsonProperty("source_commit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourceCommit = JsonField.missing();

    @JsonProperty("status")
    private RedTeamRunState status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamExportedRun() {}

    private RedTeamExportedRun(Builder builder) {
        this.createdAt = builder.createdAt;
        this.finishedAt = builder.finishedAt;
        this.gitRef = builder.gitRef;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.lineage = builder.lineage;
        this.profile = builder.profile;
        this.repositoryId = builder.repositoryId;
        this.repositoryUrl = builder.repositoryUrl;
        this.skillCommit = builder.skillCommit;
        this.sourceCommit = builder.sourceCommit;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamExportedRun}.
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
        builder.finishedAt = finishedAt;
        builder.gitRef = gitRef;
        builder.harborId = harborId;
        builder.id = id;
        builder.lineage = lineage;
        builder.profile = profile;
        builder.repositoryId = repositoryId;
        builder.repositoryUrl = repositoryUrl;
        builder.skillCommit = skillCommit;
        builder.sourceCommit = sourceCommit;
        builder.status = status;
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
     * The {@code finished_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> finishedAt() {
        return finishedAt.asOptional();
    }

    /**
     * The ref the run audited: the requester's, else the tracked one.
     *
     * @return the value, never null
     */
    public String gitRef() {
        return Utils.required(gitRef, "git_ref");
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
     * The {@code lineage} property.
     *
     * @return the value, never null
     */
    public RedTeamLineage lineage() {
        return Utils.required(lineage, "lineage");
    }

    /**
     * The {@code profile} property.
     *
     * @return the value, never null
     */
    public RedTeamProfile profile() {
        return Utils.required(profile, "profile");
    }

    /**
     * The {@code repository_id} property.
     *
     * @return the value, never null
     */
    public UUID repositoryId() {
        return Utils.required(repositoryId, "repository_id");
    }

    /**
     * The {@code repository_url} property.
     *
     * @return the value, never null
     */
    public String repositoryUrl() {
        return Utils.required(repositoryUrl, "repository_url");
    }

    /**
     * The {@code skill_commit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> skillCommit() {
        return skillCommit.asOptional();
    }

    /**
     * The {@code source_commit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sourceCommit() {
        return sourceCommit.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public RedTeamRunState status() {
        return Utils.required(status, "status");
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
        RedTeamExportedRun that = (RedTeamExportedRun) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(gitRef, that.gitRef)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(lineage, that.lineage)
                && Objects.equals(profile, that.profile)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(repositoryUrl, that.repositoryUrl)
                && Objects.equals(skillCommit, that.skillCommit)
                && Objects.equals(sourceCommit, that.sourceCommit)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                finishedAt,
                gitRef,
                harborId,
                id,
                lineage,
                profile,
                repositoryId,
                repositoryUrl,
                skillCommit,
                sourceCommit,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamExportedRun{"
                + "createdAt="
                + createdAt
                + ", finishedAt="
                + finishedAt
                + ", gitRef="
                + gitRef
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", lineage="
                + lineage
                + ", profile="
                + profile
                + ", repositoryId="
                + repositoryId
                + ", repositoryUrl="
                + repositoryUrl
                + ", skillCommit="
                + skillCommit
                + ", sourceCommit="
                + sourceCommit
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamExportedRun}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private String gitRef;
        private UUID harborId;
        private UUID id;
        private RedTeamLineage lineage;
        private RedTeamProfile profile;
        private UUID repositoryId;
        private String repositoryUrl;
        private JsonField<String> skillCommit = JsonField.missing();
        private JsonField<String> sourceCommit = JsonField.missing();
        private RedTeamRunState status;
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
         * The {@code finished_at} property.
         *
         * @param finishedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder finishedAt(OffsetDateTime finishedAt) {
            this.finishedAt = JsonField.ofNullable(finishedAt);
            return this;
        }

        /**
         * The ref the run audited: the requester's, else the tracked one.
         *
         * @param gitRef the value
         * @return this builder
         */
        public Builder gitRef(String gitRef) {
            this.gitRef = gitRef;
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
         * The {@code lineage} property.
         *
         * @param lineage the value
         * @return this builder
         */
        public Builder lineage(RedTeamLineage lineage) {
            this.lineage = lineage;
            return this;
        }

        /**
         * The {@code profile} property.
         *
         * @param profile the value
         * @return this builder
         */
        public Builder profile(RedTeamProfile profile) {
            this.profile = profile;
            return this;
        }

        /**
         * The {@code repository_id} property.
         *
         * @param repositoryId the value
         * @return this builder
         */
        public Builder repositoryId(UUID repositoryId) {
            this.repositoryId = repositoryId;
            return this;
        }

        /**
         * The {@code repository_url} property.
         *
         * @param repositoryUrl the value
         * @return this builder
         */
        public Builder repositoryUrl(String repositoryUrl) {
            this.repositoryUrl = repositoryUrl;
            return this;
        }

        /**
         * The {@code skill_commit} property.
         *
         * @param skillCommit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder skillCommit(String skillCommit) {
            this.skillCommit = JsonField.ofNullable(skillCommit);
            return this;
        }

        /**
         * The {@code source_commit} property.
         *
         * @param sourceCommit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceCommit(String sourceCommit) {
            this.sourceCommit = JsonField.ofNullable(sourceCommit);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(RedTeamRunState status) {
            this.status = status;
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
         * The {@code RedTeamExportedRun}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamExportedRun build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(gitRef, "git_ref");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(lineage, "lineage");
            Utils.checkRequired(profile, "profile");
            Utils.checkRequired(repositoryId, "repository_id");
            Utils.checkRequired(repositoryUrl, "repository_url");
            Utils.checkRequired(status, "status");
            return new RedTeamExportedRun(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamExportedRun}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamExportedRun fromJson(String json) {
        return Utils.parse(json, RedTeamExportedRun.class);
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
