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
 * A Build as stored and shown.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BuildView {
    @JsonProperty("capture")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CaptureSummary> capture = JsonField.missing();

    @JsonProperty("change_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> changeId = JsonField.missing();

    @JsonProperty("commit_sha")
    private String commitSha;

    @JsonProperty("covered_shas")
    private List<String> coveredShas;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("digests")
    private Map<String, String> digests;

    @JsonProperty("failed_part")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> failedPart = JsonField.missing();

    @JsonProperty("failed_step")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BuildStep> failedStep = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("log_tail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> logTail = JsonField.missing();

    @JsonProperty("log_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> logUrl = JsonField.missing();

    @JsonProperty("product_id")
    private UUID productId;

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startedAt = JsonField.missing();

    @JsonProperty("status")
    private BuildStatus status;

    @JsonProperty("tests")
    private List<BuildTest> tests;

    @JsonProperty("waiting")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BuildWaiting> waiting = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BuildView() {}

    private BuildView(Builder builder) {
        this.capture = builder.capture;
        this.changeId = builder.changeId;
        this.commitSha = builder.commitSha;
        this.coveredShas = Utils.copyList(builder.coveredShas);
        this.createdAt = builder.createdAt;
        this.digests = Utils.copyMap(builder.digests);
        this.failedPart = builder.failedPart;
        this.failedStep = builder.failedStep;
        this.finishedAt = builder.finishedAt;
        this.id = builder.id;
        this.logTail = builder.logTail;
        this.logUrl = builder.logUrl;
        this.productId = builder.productId;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.tests = Utils.copyList(builder.tests);
        this.waiting = builder.waiting;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BuildView}.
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
        builder.capture = capture;
        builder.changeId = changeId;
        builder.commitSha = commitSha;
        builder.coveredShas = Utils.mutableList(coveredShas);
        builder.createdAt = createdAt;
        builder.digests = Utils.mutableMap(digests);
        builder.failedPart = failedPart;
        builder.failedStep = failedStep;
        builder.finishedAt = finishedAt;
        builder.id = id;
        builder.logTail = logTail;
        builder.logUrl = logUrl;
        builder.productId = productId;
        builder.startedAt = startedAt;
        builder.status = status;
        builder.tests = Utils.mutableList(tests);
        builder.waiting = waiting;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code capture} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CaptureSummary> capture() {
        return capture.asOptional();
    }

    /**
     * The {@code change_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> changeId() {
        return changeId.asOptional();
    }

    /**
     * The commit built.
     *
     * @return the value, never null
     */
    public String commitSha() {
        return Utils.required(commitSha, "commit_sha");
    }

    /**
     * Later heads that differ only under <code>openspec/**</code>, which this Build stands for.
     *
     * @return the value, never null
     */
    public List<String> coveredShas() {
        return Utils.required(coveredShas, "covered_shas");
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
     * The image of each Part, by digest.
     *
     * @return the value, never null
     */
    public Map<String, String> digests() {
        return Utils.required(digests, "digests");
    }

    /**
     * The Part the Build failed at, when the failure is one Part's (<code>failed_step</code> is
     * then stored as <code>image:&lt;part&gt;</code> / <code>tests:&lt;part&gt;</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> failedPart() {
        return failedPart.asOptional();
    }

    /**
     * The {@code failed_step} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BuildStep> failedStep() {
        return failedStep.asOptional();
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The end of the log, shown in plain words when the Build failed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> logTail() {
        return logTail.asOptional();
    }

    /**
     * The {@code log_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> logUrl() {
        return logUrl.asOptional();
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
     * The {@code started_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> startedAt() {
        return startedAt.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public BuildStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code tests} property.
     *
     * @return the value, never null
     */
    public List<BuildTest> tests() {
        return Utils.required(tests, "tests");
    }

    /**
     * The {@code waiting} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BuildWaiting> waiting() {
        return waiting.asOptional();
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
        BuildView that = (BuildView) o;
        return Objects.equals(capture, that.capture)
                && Objects.equals(changeId, that.changeId)
                && Objects.equals(commitSha, that.commitSha)
                && Objects.equals(coveredShas, that.coveredShas)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(digests, that.digests)
                && Objects.equals(failedPart, that.failedPart)
                && Objects.equals(failedStep, that.failedStep)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(logTail, that.logTail)
                && Objects.equals(logUrl, that.logUrl)
                && Objects.equals(productId, that.productId)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(tests, that.tests)
                && Objects.equals(waiting, that.waiting)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                capture,
                changeId,
                commitSha,
                coveredShas,
                createdAt,
                digests,
                failedPart,
                failedStep,
                finishedAt,
                id,
                logTail,
                logUrl,
                productId,
                startedAt,
                status,
                tests,
                waiting,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BuildView{"
                + "capture="
                + capture
                + ", changeId="
                + changeId
                + ", commitSha="
                + commitSha
                + ", coveredShas="
                + coveredShas
                + ", createdAt="
                + createdAt
                + ", digests="
                + digests
                + ", failedPart="
                + failedPart
                + ", failedStep="
                + failedStep
                + ", finishedAt="
                + finishedAt
                + ", id="
                + id
                + ", logTail="
                + logTail
                + ", logUrl="
                + logUrl
                + ", productId="
                + productId
                + ", startedAt="
                + startedAt
                + ", status="
                + status
                + ", tests="
                + tests
                + ", waiting="
                + waiting
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BuildView}. */
    public static final class Builder {
        private JsonField<CaptureSummary> capture = JsonField.missing();
        private JsonField<UUID> changeId = JsonField.missing();
        private String commitSha;
        private List<String> coveredShas;
        private OffsetDateTime createdAt;
        private Map<String, String> digests;
        private JsonField<String> failedPart = JsonField.missing();
        private JsonField<BuildStep> failedStep = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID id;
        private JsonField<String> logTail = JsonField.missing();
        private JsonField<String> logUrl = JsonField.missing();
        private UUID productId;
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private BuildStatus status;
        private List<BuildTest> tests;
        private JsonField<BuildWaiting> waiting = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code capture} property.
         *
         * @param capture the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder capture(CaptureSummary capture) {
            this.capture = JsonField.ofNullable(capture);
            return this;
        }

        /**
         * The {@code change_id} property.
         *
         * @param changeId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = JsonField.ofNullable(changeId);
            return this;
        }

        /**
         * The commit built.
         *
         * @param commitSha the value
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = commitSha;
            return this;
        }

        /**
         * Later heads that differ only under <code>openspec/**</code>, which this Build stands for.
         *
         * @param coveredShas the value
         * @return this builder
         */
        public Builder coveredShas(List<String> coveredShas) {
            this.coveredShas = Utils.mutableList(coveredShas);
            return this;
        }

        /**
         * Adds an item to {@code covered_shas}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCoveredShasItem(String item) {
            if (this.coveredShas == null) {
                this.coveredShas = new ArrayList<>();
            }
            this.coveredShas.add(item);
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
         * The image of each Part, by digest.
         *
         * @param digests the value
         * @return this builder
         */
        public Builder digests(Map<String, String> digests) {
            this.digests = Utils.mutableMap(digests);
            return this;
        }

        /**
         * Puts an entry in {@code digests}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDigestsItem(String key, String item) {
            if (this.digests == null) {
                this.digests = new LinkedHashMap<>();
            }
            this.digests.put(key, item);
            return this;
        }

        /**
         * The Part the Build failed at, when the failure is one Part's (<code>failed_step</code> is
         * then stored as <code>image:&lt;part&gt;</code> / <code>tests:&lt;part&gt;</code>).
         *
         * @param failedPart the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder failedPart(String failedPart) {
            this.failedPart = JsonField.ofNullable(failedPart);
            return this;
        }

        /**
         * The {@code failed_step} property.
         *
         * @param failedStep the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder failedStep(BuildStep failedStep) {
            this.failedStep = JsonField.ofNullable(failedStep);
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
         * The end of the log, shown in plain words when the Build failed.
         *
         * @param logTail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder logTail(String logTail) {
            this.logTail = JsonField.ofNullable(logTail);
            return this;
        }

        /**
         * The {@code log_url} property.
         *
         * @param logUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder logUrl(String logUrl) {
            this.logUrl = JsonField.ofNullable(logUrl);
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
         * The {@code started_at} property.
         *
         * @param startedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startedAt(OffsetDateTime startedAt) {
            this.startedAt = JsonField.ofNullable(startedAt);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(BuildStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code tests} property.
         *
         * @param tests the value
         * @return this builder
         */
        public Builder tests(List<BuildTest> tests) {
            this.tests = Utils.mutableList(tests);
            return this;
        }

        /**
         * Adds an item to {@code tests}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTestsItem(BuildTest item) {
            if (this.tests == null) {
                this.tests = new ArrayList<>();
            }
            this.tests.add(item);
            return this;
        }

        /**
         * The {@code waiting} property.
         *
         * @param waiting the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder waiting(BuildWaiting waiting) {
            this.waiting = JsonField.ofNullable(waiting);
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
         * The {@code BuildView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BuildView build() {
            Utils.checkRequired(commitSha, "commit_sha");
            Utils.checkRequired(coveredShas, "covered_shas");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(digests, "digests");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(productId, "product_id");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(tests, "tests");
            return new BuildView(this);
        }
    }

    /**
     * Parse {@code json} as {@code BuildView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BuildView fromJson(String json) {
        return Utils.parse(json, BuildView.class);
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
