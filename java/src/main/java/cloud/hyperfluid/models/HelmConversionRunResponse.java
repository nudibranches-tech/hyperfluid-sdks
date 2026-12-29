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
 * A run, as the console reports it. Ids, enums, timestamps, counts and what the platform reported;
 * the ledger and the validation errors are the two pieces of text that came from the pod.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HelmConversionRunResponse {
    @JsonProperty("branch")
    private String branch;

    @JsonProperty("bundle_accepted")
    private Boolean bundleAccepted;

    @JsonProperty("chart_path")
    private String chartPath;

    @JsonProperty("crd_skew")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> crdSkew = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("deadline_at")
    private OffsetDateTime deadlineAt;

    @JsonProperty("deliver")
    private Boolean deliver;

    @JsonProperty("delivery")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<HelmConversionDeliveryResponse> delivery = JsonField.missing();

    @JsonProperty("engine")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<HelmConversionEngine> engine = JsonField.missing();

    @JsonProperty("failure_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<HelmConversionRunFailureReason> failureReason = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("ledger")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<HelmConversionLedgerResponse> ledger = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("model_resolved")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> modelResolved = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("output_dir")
    private String outputDir;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("ref")
    private String ref;

    @JsonProperty("render")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<HelmConversionRenderResponse> render = JsonField.missing();

    @JsonProperty("repository_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> repositoryId = JsonField.missing();

    @JsonProperty("requested_by")
    private UUID requestedBy;

    @JsonProperty("source_commit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourceCommit = JsonField.missing();

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startedAt = JsonField.missing();

    @JsonProperty("status")
    private HelmConversionRunState status;

    @JsonProperty("usage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<HelmConversionUsageResponse> usage = JsonField.missing();

    @JsonProperty("validation_errors")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<HelmConversionValidationErrors> validationErrors = JsonField.missing();

    @JsonProperty("values_file")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> valuesFile = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionRunResponse() {}

    private HelmConversionRunResponse(Builder builder) {
        this.branch = builder.branch;
        this.bundleAccepted = builder.bundleAccepted;
        this.chartPath = builder.chartPath;
        this.crdSkew = builder.crdSkew;
        this.createdAt = builder.createdAt;
        this.deadlineAt = builder.deadlineAt;
        this.deliver = builder.deliver;
        this.delivery = builder.delivery;
        this.engine = builder.engine;
        this.failureReason = builder.failureReason;
        this.finishedAt = builder.finishedAt;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.ledger = builder.ledger;
        this.model = builder.model;
        this.modelResolved = builder.modelResolved;
        this.organizationId = builder.organizationId;
        this.outputDir = builder.outputDir;
        this.phase = builder.phase;
        this.ref = builder.ref;
        this.render = builder.render;
        this.repositoryId = builder.repositoryId;
        this.requestedBy = builder.requestedBy;
        this.sourceCommit = builder.sourceCommit;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.usage = builder.usage;
        this.validationErrors = builder.validationErrors;
        this.valuesFile = builder.valuesFile;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionRunResponse}.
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
        builder.branch = branch;
        builder.bundleAccepted = bundleAccepted;
        builder.chartPath = chartPath;
        builder.crdSkew = crdSkew;
        builder.createdAt = createdAt;
        builder.deadlineAt = deadlineAt;
        builder.deliver = deliver;
        builder.delivery = delivery;
        builder.engine = engine;
        builder.failureReason = failureReason;
        builder.finishedAt = finishedAt;
        builder.harborId = harborId;
        builder.id = id;
        builder.ledger = ledger;
        builder.model = model;
        builder.modelResolved = modelResolved;
        builder.organizationId = organizationId;
        builder.outputDir = outputDir;
        builder.phase = phase;
        builder.ref = ref;
        builder.render = render;
        builder.repositoryId = repositoryId;
        builder.requestedBy = requestedBy;
        builder.sourceCommit = sourceCommit;
        builder.startedAt = startedAt;
        builder.status = status;
        builder.usage = usage;
        builder.validationErrors = validationErrors;
        builder.valuesFile = valuesFile;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code bundle_accepted} property.
     *
     * @return the value, never null
     */
    public Boolean bundleAccepted() {
        return Utils.required(bundleAccepted, "bundle_accepted");
    }

    /**
     * The {@code chart_path} property.
     *
     * @return the value, never null
     */
    public String chartPath() {
        return Utils.required(chartPath, "chart_path");
    }

    /**
     * The bundle was converted against another version of the platform's resource definitions than
     * this console's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> crdSkew() {
        return crdSkew.asOptional();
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
     * The {@code deadline_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime deadlineAt() {
        return Utils.required(deadlineAt, "deadline_at");
    }

    /**
     * The {@code deliver} property.
     *
     * @return the value, never null
     */
    public Boolean deliver() {
        return Utils.required(deliver, "deliver");
    }

    /**
     * The {@code delivery} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<HelmConversionDeliveryResponse> delivery() {
        return delivery.asOptional();
    }

    /**
     * The {@code engine} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<HelmConversionEngine> engine() {
        return engine.asOptional();
    }

    /**
     * The {@code failure_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<HelmConversionRunFailureReason> failureReason() {
        return failureReason.asOptional();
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
     * The {@code ledger} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<HelmConversionLedgerResponse> ledger() {
        return ledger.asOptional();
    }

    /**
     * The model the environment chose, if it did.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The concrete model the platform resolved.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> modelResolved() {
        return modelResolved.asOptional();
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
     * The {@code output_dir} property.
     *
     * @return the value, never null
     */
    public String outputDir() {
        return Utils.required(outputDir, "output_dir");
    }

    /**
     * The platform's last reported phase.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phase() {
        return phase.asOptional();
    }

    /**
     * The {@code ref} property.
     *
     * @return the value, never null
     */
    public String ref() {
        return Utils.required(ref, "ref");
    }

    /**
     * The {@code render} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<HelmConversionRenderResponse> render() {
        return render.asOptional();
    }

    /**
     * Absent once the registration was deleted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> repositoryId() {
        return repositoryId.asOptional();
    }

    /**
     * The {@code requested_by} property.
     *
     * @return the value, never null
     */
    public UUID requestedBy() {
        return Utils.required(requestedBy, "requested_by");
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
    public HelmConversionRunState status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code usage} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<HelmConversionUsageResponse> usage() {
        return usage.asOptional();
    }

    /**
     * The {@code validation_errors} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<HelmConversionValidationErrors> validationErrors() {
        return validationErrors.asOptional();
    }

    /**
     * The {@code values_file} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> valuesFile() {
        return valuesFile.asOptional();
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
        HelmConversionRunResponse that = (HelmConversionRunResponse) o;
        return Objects.equals(branch, that.branch)
                && Objects.equals(bundleAccepted, that.bundleAccepted)
                && Objects.equals(chartPath, that.chartPath)
                && Objects.equals(crdSkew, that.crdSkew)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(deadlineAt, that.deadlineAt)
                && Objects.equals(deliver, that.deliver)
                && Objects.equals(delivery, that.delivery)
                && Objects.equals(engine, that.engine)
                && Objects.equals(failureReason, that.failureReason)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(ledger, that.ledger)
                && Objects.equals(model, that.model)
                && Objects.equals(modelResolved, that.modelResolved)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outputDir, that.outputDir)
                && Objects.equals(phase, that.phase)
                && Objects.equals(ref, that.ref)
                && Objects.equals(render, that.render)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(requestedBy, that.requestedBy)
                && Objects.equals(sourceCommit, that.sourceCommit)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(usage, that.usage)
                && Objects.equals(validationErrors, that.validationErrors)
                && Objects.equals(valuesFile, that.valuesFile)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                branch,
                bundleAccepted,
                chartPath,
                crdSkew,
                createdAt,
                deadlineAt,
                deliver,
                delivery,
                engine,
                failureReason,
                finishedAt,
                harborId,
                id,
                ledger,
                model,
                modelResolved,
                organizationId,
                outputDir,
                phase,
                ref,
                render,
                repositoryId,
                requestedBy,
                sourceCommit,
                startedAt,
                status,
                usage,
                validationErrors,
                valuesFile,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionRunResponse{"
                + "branch="
                + branch
                + ", bundleAccepted="
                + bundleAccepted
                + ", chartPath="
                + chartPath
                + ", crdSkew="
                + crdSkew
                + ", createdAt="
                + createdAt
                + ", deadlineAt="
                + deadlineAt
                + ", deliver="
                + deliver
                + ", delivery="
                + delivery
                + ", engine="
                + engine
                + ", failureReason="
                + failureReason
                + ", finishedAt="
                + finishedAt
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", ledger="
                + ledger
                + ", model="
                + model
                + ", modelResolved="
                + modelResolved
                + ", organizationId="
                + organizationId
                + ", outputDir="
                + outputDir
                + ", phase="
                + phase
                + ", ref="
                + ref
                + ", render="
                + render
                + ", repositoryId="
                + repositoryId
                + ", requestedBy="
                + requestedBy
                + ", sourceCommit="
                + sourceCommit
                + ", startedAt="
                + startedAt
                + ", status="
                + status
                + ", usage="
                + usage
                + ", validationErrors="
                + validationErrors
                + ", valuesFile="
                + valuesFile
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionRunResponse}. */
    public static final class Builder {
        private String branch;
        private Boolean bundleAccepted;
        private String chartPath;
        private JsonField<Boolean> crdSkew = JsonField.missing();
        private OffsetDateTime createdAt;
        private OffsetDateTime deadlineAt;
        private Boolean deliver;
        private JsonField<HelmConversionDeliveryResponse> delivery = JsonField.missing();
        private JsonField<HelmConversionEngine> engine = JsonField.missing();
        private JsonField<HelmConversionRunFailureReason> failureReason = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private JsonField<HelmConversionLedgerResponse> ledger = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<String> modelResolved = JsonField.missing();
        private UUID organizationId;
        private String outputDir;
        private JsonField<String> phase = JsonField.missing();
        private String ref;
        private JsonField<HelmConversionRenderResponse> render = JsonField.missing();
        private JsonField<UUID> repositoryId = JsonField.missing();
        private UUID requestedBy;
        private JsonField<String> sourceCommit = JsonField.missing();
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private HelmConversionRunState status;
        private JsonField<HelmConversionUsageResponse> usage = JsonField.missing();
        private JsonField<HelmConversionValidationErrors> validationErrors = JsonField.missing();
        private JsonField<String> valuesFile = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code bundle_accepted} property.
         *
         * @param bundleAccepted the value
         * @return this builder
         */
        public Builder bundleAccepted(Boolean bundleAccepted) {
            this.bundleAccepted = bundleAccepted;
            return this;
        }

        /**
         * The {@code chart_path} property.
         *
         * @param chartPath the value
         * @return this builder
         */
        public Builder chartPath(String chartPath) {
            this.chartPath = chartPath;
            return this;
        }

        /**
         * The bundle was converted against another version of the platform's resource definitions
         * than this console's.
         *
         * @param crdSkew the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder crdSkew(Boolean crdSkew) {
            this.crdSkew = JsonField.ofNullable(crdSkew);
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
         * The {@code deadline_at} property.
         *
         * @param deadlineAt the value
         * @return this builder
         */
        public Builder deadlineAt(OffsetDateTime deadlineAt) {
            this.deadlineAt = deadlineAt;
            return this;
        }

        /**
         * The {@code deliver} property.
         *
         * @param deliver the value
         * @return this builder
         */
        public Builder deliver(Boolean deliver) {
            this.deliver = deliver;
            return this;
        }

        /**
         * The {@code delivery} property.
         *
         * @param delivery the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder delivery(HelmConversionDeliveryResponse delivery) {
            this.delivery = JsonField.ofNullable(delivery);
            return this;
        }

        /**
         * The {@code engine} property.
         *
         * @param engine the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder engine(HelmConversionEngine engine) {
            this.engine = JsonField.ofNullable(engine);
            return this;
        }

        /**
         * The {@code failure_reason} property.
         *
         * @param failureReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder failureReason(HelmConversionRunFailureReason failureReason) {
            this.failureReason = JsonField.ofNullable(failureReason);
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
         * The {@code ledger} property.
         *
         * @param ledger the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ledger(HelmConversionLedgerResponse ledger) {
            this.ledger = JsonField.ofNullable(ledger);
            return this;
        }

        /**
         * The model the environment chose, if it did.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The concrete model the platform resolved.
         *
         * @param modelResolved the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder modelResolved(String modelResolved) {
            this.modelResolved = JsonField.ofNullable(modelResolved);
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
         * The {@code output_dir} property.
         *
         * @param outputDir the value
         * @return this builder
         */
        public Builder outputDir(String outputDir) {
            this.outputDir = outputDir;
            return this;
        }

        /**
         * The platform's last reported phase.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * The {@code ref} property.
         *
         * @param ref the value
         * @return this builder
         */
        public Builder ref(String ref) {
            this.ref = ref;
            return this;
        }

        /**
         * The {@code render} property.
         *
         * @param render the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder render(HelmConversionRenderResponse render) {
            this.render = JsonField.ofNullable(render);
            return this;
        }

        /**
         * Absent once the registration was deleted.
         *
         * @param repositoryId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repositoryId(UUID repositoryId) {
            this.repositoryId = JsonField.ofNullable(repositoryId);
            return this;
        }

        /**
         * The {@code requested_by} property.
         *
         * @param requestedBy the value
         * @return this builder
         */
        public Builder requestedBy(UUID requestedBy) {
            this.requestedBy = requestedBy;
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
        public Builder status(HelmConversionRunState status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code usage} property.
         *
         * @param usage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder usage(HelmConversionUsageResponse usage) {
            this.usage = JsonField.ofNullable(usage);
            return this;
        }

        /**
         * The {@code validation_errors} property.
         *
         * @param validationErrors the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder validationErrors(HelmConversionValidationErrors validationErrors) {
            this.validationErrors = JsonField.ofNullable(validationErrors);
            return this;
        }

        /**
         * The {@code values_file} property.
         *
         * @param valuesFile the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder valuesFile(String valuesFile) {
            this.valuesFile = JsonField.ofNullable(valuesFile);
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
         * The {@code HelmConversionRunResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionRunResponse build() {
            Utils.checkRequired(branch, "branch");
            Utils.checkRequired(bundleAccepted, "bundle_accepted");
            Utils.checkRequired(chartPath, "chart_path");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(deadlineAt, "deadline_at");
            Utils.checkRequired(deliver, "deliver");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(outputDir, "output_dir");
            Utils.checkRequired(ref, "ref");
            Utils.checkRequired(requestedBy, "requested_by");
            Utils.checkRequired(status, "status");
            return new HelmConversionRunResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionRunResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionRunResponse fromJson(String json) {
        return Utils.parse(json, HelmConversionRunResponse.class);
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
