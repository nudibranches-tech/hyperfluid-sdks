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
 * Audit payload for one IDE file operation on a dev workstation, recorded while the organization is
 * in audit mode (ADR-0058 U-1).
 *
 * <p>METADATA ONLY, like [<code>WorkstationTerminalCommandLog</code>]: there is no field for file
 * content, a search query or a match line, so no defect in a capture site can put a secret into the
 * record. A search is identified by the sha256 of its query, which lets a reviewer match two
 * searches without reading either.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkstationFileAccessLog {
    @JsonProperty("bytes")
    private Long bytes;

    @JsonProperty("matches")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> matches = JsonField.missing();

    @JsonProperty("op")
    private WorkstationFileOp op;

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("q_sha256")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> qSha256 = JsonField.missing();

    @JsonProperty("repo")
    private String repo;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("sha256")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sha256 = JsonField.missing();

    @JsonProperty("to_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> toPath = JsonField.missing();

    @JsonProperty("to_repo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> toRepo = JsonField.missing();

    @JsonProperty("workstation_id")
    private UUID workstationId;

    @JsonProperty("workstation_name")
    private String workstationName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkstationFileAccessLog() {}

    private WorkstationFileAccessLog(Builder builder) {
        this.bytes = builder.bytes;
        this.matches = builder.matches;
        this.op = builder.op;
        this.path = builder.path;
        this.qSha256 = builder.qSha256;
        this.repo = builder.repo;
        this.resourceId = builder.resourceId;
        this.sha256 = builder.sha256;
        this.toPath = builder.toPath;
        this.toRepo = builder.toRepo;
        this.workstationId = builder.workstationId;
        this.workstationName = builder.workstationName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkstationFileAccessLog}.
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
        builder.bytes = bytes;
        builder.matches = matches;
        builder.op = op;
        builder.path = path;
        builder.qSha256 = qSha256;
        builder.repo = repo;
        builder.resourceId = resourceId;
        builder.sha256 = sha256;
        builder.toPath = toPath;
        builder.toRepo = toRepo;
        builder.workstationId = workstationId;
        builder.workstationName = workstationName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Bytes that moved: the file read, the body written or uploaded, the archive downloaded, the
     * preview text a search returned. 0 when none moved (a delete, a move).
     *
     * @return the value, never null
     */
    public Long bytes() {
        return Utils.required(bytes, "bytes");
    }

    /**
     * <code>search</code> only: how many matches were returned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> matches() {
        return matches.asOptional();
    }

    /**
     * The {@code op} property.
     *
     * @return the value, never null
     */
    public WorkstationFileOp op() {
        return Utils.required(op, "op");
    }

    /**
     * Repo-relative path acted on (the source of a move). Absent for a search, which names no path.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * <code>search</code> only: sha256 of the query text.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> qSha256() {
        return qSha256.asOptional();
    }

    /**
     * The clone dir the path is relative to.
     *
     * @return the value, never null
     */
    public String repo() {
        return Utils.required(repo, "repo");
    }

    /**
     * See [<code>WorkstationAgentRequestLog::resource_id</code>].
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * sha256 of those bytes, when they are known.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sha256() {
        return sha256.asOptional();
    }

    /**
     * <code>move</code> only: where the entry went.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> toPath() {
        return toPath.asOptional();
    }

    /**
     * <code>move</code> only: the clone dir the entry went to.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> toRepo() {
        return toRepo.asOptional();
    }

    /**
     * The {@code workstation_id} property.
     *
     * @return the value, never null
     */
    public UUID workstationId() {
        return Utils.required(workstationId, "workstation_id");
    }

    /**
     * The {@code workstation_name} property.
     *
     * @return the value, never null
     */
    public String workstationName() {
        return Utils.required(workstationName, "workstation_name");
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
        WorkstationFileAccessLog that = (WorkstationFileAccessLog) o;
        return Objects.equals(bytes, that.bytes)
                && Objects.equals(matches, that.matches)
                && Objects.equals(op, that.op)
                && Objects.equals(path, that.path)
                && Objects.equals(qSha256, that.qSha256)
                && Objects.equals(repo, that.repo)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(sha256, that.sha256)
                && Objects.equals(toPath, that.toPath)
                && Objects.equals(toRepo, that.toRepo)
                && Objects.equals(workstationId, that.workstationId)
                && Objects.equals(workstationName, that.workstationName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bytes,
                matches,
                op,
                path,
                qSha256,
                repo,
                resourceId,
                sha256,
                toPath,
                toRepo,
                workstationId,
                workstationName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkstationFileAccessLog{"
                + "bytes="
                + bytes
                + ", matches="
                + matches
                + ", op="
                + op
                + ", path="
                + path
                + ", qSha256="
                + qSha256
                + ", repo="
                + repo
                + ", resourceId="
                + resourceId
                + ", sha256="
                + sha256
                + ", toPath="
                + toPath
                + ", toRepo="
                + toRepo
                + ", workstationId="
                + workstationId
                + ", workstationName="
                + workstationName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkstationFileAccessLog}. */
    public static final class Builder {
        private Long bytes;
        private JsonField<Integer> matches = JsonField.missing();
        private WorkstationFileOp op;
        private JsonField<String> path = JsonField.missing();
        private JsonField<String> qSha256 = JsonField.missing();
        private String repo;
        private String resourceId;
        private JsonField<String> sha256 = JsonField.missing();
        private JsonField<String> toPath = JsonField.missing();
        private JsonField<String> toRepo = JsonField.missing();
        private UUID workstationId;
        private String workstationName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Bytes that moved: the file read, the body written or uploaded, the archive downloaded,
         * the preview text a search returned. 0 when none moved (a delete, a move).
         *
         * @param bytes the value
         * @return this builder
         */
        public Builder bytes(Long bytes) {
            this.bytes = bytes;
            return this;
        }

        /**
         * <code>search</code> only: how many matches were returned.
         *
         * @param matches the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder matches(Integer matches) {
            this.matches = JsonField.ofNullable(matches);
            return this;
        }

        /**
         * The {@code op} property.
         *
         * @param op the value
         * @return this builder
         */
        public Builder op(WorkstationFileOp op) {
            this.op = op;
            return this;
        }

        /**
         * Repo-relative path acted on (the source of a move). Absent for a search, which names no
         * path.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * <code>search</code> only: sha256 of the query text.
         *
         * @param qSha256 the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder qSha256(String qSha256) {
            this.qSha256 = JsonField.ofNullable(qSha256);
            return this;
        }

        /**
         * The clone dir the path is relative to.
         *
         * @param repo the value
         * @return this builder
         */
        public Builder repo(String repo) {
            this.repo = repo;
            return this;
        }

        /**
         * See [<code>WorkstationAgentRequestLog::resource_id</code>].
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * sha256 of those bytes, when they are known.
         *
         * @param sha256 the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sha256(String sha256) {
            this.sha256 = JsonField.ofNullable(sha256);
            return this;
        }

        /**
         * <code>move</code> only: where the entry went.
         *
         * @param toPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder toPath(String toPath) {
            this.toPath = JsonField.ofNullable(toPath);
            return this;
        }

        /**
         * <code>move</code> only: the clone dir the entry went to.
         *
         * @param toRepo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder toRepo(String toRepo) {
            this.toRepo = JsonField.ofNullable(toRepo);
            return this;
        }

        /**
         * The {@code workstation_id} property.
         *
         * @param workstationId the value
         * @return this builder
         */
        public Builder workstationId(UUID workstationId) {
            this.workstationId = workstationId;
            return this;
        }

        /**
         * The {@code workstation_name} property.
         *
         * @param workstationName the value
         * @return this builder
         */
        public Builder workstationName(String workstationName) {
            this.workstationName = workstationName;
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
         * The {@code WorkstationFileAccessLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkstationFileAccessLog build() {
            Utils.checkRequired(bytes, "bytes");
            Utils.checkRequired(op, "op");
            Utils.checkRequired(repo, "repo");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(workstationId, "workstation_id");
            Utils.checkRequired(workstationName, "workstation_name");
            return new WorkstationFileAccessLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkstationFileAccessLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkstationFileAccessLog fromJson(String json) {
        return Utils.parse(json, WorkstationFileAccessLog.class);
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
