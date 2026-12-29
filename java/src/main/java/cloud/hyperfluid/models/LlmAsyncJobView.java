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
 * A batch or an async request of an organization.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LlmAsyncJobView {
    @JsonProperty("api_key_id")
    private UUID apiKeyId;

    @JsonProperty("api_key_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> apiKeyName = JsonField.missing();

    @JsonProperty("cancel_requested_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> cancelRequestedAt = JsonField.missing();

    @JsonProperty("cancelled_items")
    private Integer cancelledItems;

    @JsonProperty("completed_items")
    private Integer completedItems;

    @JsonProperty("completion_window_secs")
    private Integer completionWindowSecs;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data_tags")
    private List<String> dataTags;

    @JsonProperty("endpoint")
    private String endpoint;

    @JsonProperty("error_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> errorCode = JsonField.missing();

    @JsonProperty("error_file_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> errorFileId = JsonField.missing();

    @JsonProperty("expired_items")
    private Integer expiredItems;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("failed_items")
    private Integer failedItems;

    @JsonProperty("finalizing_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finalizingAt = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("in_progress_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> inProgressAt = JsonField.missing();

    @JsonProperty("input_file_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> inputFileId = JsonField.missing();

    @JsonProperty("input_tokens")
    private Long inputTokens;

    @JsonProperty("kind")
    private LlmAsyncJobKind kind;

    @JsonProperty("metadata")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> metadata = JsonField.missing();

    @JsonProperty("metadata_sealed")
    private Boolean metadataSealed;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("output_file_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> outputFileId = JsonField.missing();

    @JsonProperty("output_tokens")
    private Long outputTokens;

    @JsonProperty("public_id")
    private String publicId;

    @JsonProperty("purge_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> purgeAfter = JsonField.missing();

    @JsonProperty("purged_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> purgedAt = JsonField.missing();

    @JsonProperty("required_certifications")
    private List<String> requiredCertifications;

    @JsonProperty("run_window")
    private LlmAsyncRunWindow runWindow;

    @JsonProperty("site")
    private String site;

    @JsonProperty("state")
    private LlmAsyncJobState state;

    @JsonProperty("terminal_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LlmAsyncJobState> terminalState = JsonField.missing();

    @JsonProperty("total_items")
    private Integer totalItems;

    @JsonProperty("validated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validatedAt = JsonField.missing();

    @JsonProperty("validation_errors")
    private List<ValidationError> validationErrors;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LlmAsyncJobView() {}

    private LlmAsyncJobView(Builder builder) {
        this.apiKeyId = builder.apiKeyId;
        this.apiKeyName = builder.apiKeyName;
        this.cancelRequestedAt = builder.cancelRequestedAt;
        this.cancelledItems = builder.cancelledItems;
        this.completedItems = builder.completedItems;
        this.completionWindowSecs = builder.completionWindowSecs;
        this.createdAt = builder.createdAt;
        this.dataTags = Utils.copyList(builder.dataTags);
        this.endpoint = builder.endpoint;
        this.errorCode = builder.errorCode;
        this.errorFileId = builder.errorFileId;
        this.expiredItems = builder.expiredItems;
        this.expiresAt = builder.expiresAt;
        this.failedItems = builder.failedItems;
        this.finalizingAt = builder.finalizingAt;
        this.finishedAt = builder.finishedAt;
        this.id = builder.id;
        this.inProgressAt = builder.inProgressAt;
        this.inputFileId = builder.inputFileId;
        this.inputTokens = builder.inputTokens;
        this.kind = builder.kind;
        this.metadata = builder.metadata.map(Utils::copyMap);
        this.metadataSealed = builder.metadataSealed;
        this.organizationId = builder.organizationId;
        this.outputFileId = builder.outputFileId;
        this.outputTokens = builder.outputTokens;
        this.publicId = builder.publicId;
        this.purgeAfter = builder.purgeAfter;
        this.purgedAt = builder.purgedAt;
        this.requiredCertifications = Utils.copyList(builder.requiredCertifications);
        this.runWindow = builder.runWindow;
        this.site = builder.site;
        this.state = builder.state;
        this.terminalState = builder.terminalState;
        this.totalItems = builder.totalItems;
        this.validatedAt = builder.validatedAt;
        this.validationErrors = Utils.copyList(builder.validationErrors);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LlmAsyncJobView}.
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
        builder.apiKeyId = apiKeyId;
        builder.apiKeyName = apiKeyName;
        builder.cancelRequestedAt = cancelRequestedAt;
        builder.cancelledItems = cancelledItems;
        builder.completedItems = completedItems;
        builder.completionWindowSecs = completionWindowSecs;
        builder.createdAt = createdAt;
        builder.dataTags = Utils.mutableList(dataTags);
        builder.endpoint = endpoint;
        builder.errorCode = errorCode;
        builder.errorFileId = errorFileId;
        builder.expiredItems = expiredItems;
        builder.expiresAt = expiresAt;
        builder.failedItems = failedItems;
        builder.finalizingAt = finalizingAt;
        builder.finishedAt = finishedAt;
        builder.id = id;
        builder.inProgressAt = inProgressAt;
        builder.inputFileId = inputFileId;
        builder.inputTokens = inputTokens;
        builder.kind = kind;
        builder.metadata = metadata.map(Utils::mutableMap);
        builder.metadataSealed = metadataSealed;
        builder.organizationId = organizationId;
        builder.outputFileId = outputFileId;
        builder.outputTokens = outputTokens;
        builder.publicId = publicId;
        builder.purgeAfter = purgeAfter;
        builder.purgedAt = purgedAt;
        builder.requiredCertifications = Utils.mutableList(requiredCertifications);
        builder.runWindow = runWindow;
        builder.site = site;
        builder.state = state;
        builder.terminalState = terminalState;
        builder.totalItems = totalItems;
        builder.validatedAt = validatedAt;
        builder.validationErrors = Utils.mutableList(validationErrors);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code api_key_id} property.
     *
     * @return the value, never null
     */
    public UUID apiKeyId() {
        return Utils.required(apiKeyId, "api_key_id");
    }

    /**
     * The key's name; absent once the key is deleted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> apiKeyName() {
        return apiKeyName.asOptional();
    }

    /**
     * The {@code cancel_requested_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> cancelRequestedAt() {
        return cancelRequestedAt.asOptional();
    }

    /**
     * The {@code cancelled_items} property.
     *
     * @return the value, never null
     */
    public Integer cancelledItems() {
        return Utils.required(cancelledItems, "cancelled_items");
    }

    /**
     * The {@code completed_items} property.
     *
     * @return the value, never null
     */
    public Integer completedItems() {
        return Utils.required(completedItems, "completed_items");
    }

    /**
     * The {@code completion_window_secs} property.
     *
     * @return the value, never null
     */
    public Integer completionWindowSecs() {
        return Utils.required(completionWindowSecs, "completion_window_secs");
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
     * The {@code data_tags} property.
     *
     * @return the value, never null
     */
    public List<String> dataTags() {
        return Utils.required(dataTags, "data_tags");
    }

    /**
     * Registry path without the leading slash, for example <code>v1/chat/completions</code>.
     *
     * @return the value, never null
     */
    public String endpoint() {
        return Utils.required(endpoint, "endpoint");
    }

    /**
     * Job-level failure code (<code>invalid_batch_file</code>, <code>validation_failed</code>,
     * ...).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> errorCode() {
        return errorCode.asOptional();
    }

    /**
     * The {@code error_file_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> errorFileId() {
        return errorFileId.asOptional();
    }

    /**
     * The {@code expired_items} property.
     *
     * @return the value, never null
     */
    public Integer expiredItems() {
        return Utils.required(expiredItems, "expired_items");
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime expiresAt() {
        return Utils.required(expiresAt, "expires_at");
    }

    /**
     * The {@code failed_items} property.
     *
     * @return the value, never null
     */
    public Integer failedItems() {
        return Utils.required(failedItems, "failed_items");
    }

    /**
     * The {@code finalizing_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> finalizingAt() {
        return finalizingAt.asOptional();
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
     * The {@code in_progress_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> inProgressAt() {
        return inProgressAt.asOptional();
    }

    /**
     * The {@code input_file_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> inputFileId() {
        return inputFileId.asOptional();
    }

    /**
     * The {@code input_tokens} property.
     *
     * @return the value, never null
     */
    public Long inputTokens() {
        return Utils.required(inputTokens, "input_tokens");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public LlmAsyncJobKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The batch's <code>metadata</code>: at most 16 string pairs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> metadata() {
        return metadata.asOptional();
    }

    /**
     * The metadata is sealed (a job that requires <code>hds</code>): only the gateway can open it,
     * so <code>metadata</code> is absent and the console shows it as protected.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> metadataSealed() {
        return Optional.ofNullable(metadataSealed);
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
     * The {@code output_file_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> outputFileId() {
        return outputFileId.asOptional();
    }

    /**
     * The {@code output_tokens} property.
     *
     * @return the value, never null
     */
    public Long outputTokens() {
        return Utils.required(outputTokens, "output_tokens");
    }

    /**
     * The id the public API shows: <code>batch_&lt;hex&gt;</code> or <code>async_&lt;hex&gt;</code>
     * .
     *
     * @return the value, never null
     */
    public String publicId() {
        return Utils.required(publicId, "public_id");
    }

    /**
     * When the content is deleted from the payload store.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> purgeAfter() {
        return purgeAfter.asOptional();
    }

    /**
     * Set once the content is gone; the row stays as metadata until the retention ends.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> purgedAt() {
        return purgedAt.asOptional();
    }

    /**
     * The {@code required_certifications} property.
     *
     * @return the value, never null
     */
    public List<String> requiredCertifications() {
        return Utils.required(requiredCertifications, "required_certifications");
    }

    /**
     * The {@code run_window} property.
     *
     * @return the value, never null
     */
    public LlmAsyncRunWindow runWindow() {
        return Utils.required(runWindow, "run_window");
    }

    /**
     * The {@code site} property.
     *
     * @return the value, never null
     */
    public String site() {
        return Utils.required(site, "site");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public LlmAsyncJobState state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code terminal_state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LlmAsyncJobState> terminalState() {
        return terminalState.asOptional();
    }

    /**
     * The {@code total_items} property.
     *
     * @return the value, never null
     */
    public Integer totalItems() {
        return Utils.required(totalItems, "total_items");
    }

    /**
     * When a batch passed validation and was queued. Absent for an async request (never validated),
     * a batch still validating or rejected, and batches validated before the console recorded it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> validatedAt() {
        return validatedAt.asOptional();
    }

    /**
     * At most 100 file-level or line-level errors of a rejected batch; <code>line</code> is
     * 0-based.
     *
     * @return the value, never null
     */
    public List<ValidationError> validationErrors() {
        return Utils.required(validationErrors, "validation_errors");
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
        LlmAsyncJobView that = (LlmAsyncJobView) o;
        return Objects.equals(apiKeyId, that.apiKeyId)
                && Objects.equals(apiKeyName, that.apiKeyName)
                && Objects.equals(cancelRequestedAt, that.cancelRequestedAt)
                && Objects.equals(cancelledItems, that.cancelledItems)
                && Objects.equals(completedItems, that.completedItems)
                && Objects.equals(completionWindowSecs, that.completionWindowSecs)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dataTags, that.dataTags)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(errorCode, that.errorCode)
                && Objects.equals(errorFileId, that.errorFileId)
                && Objects.equals(expiredItems, that.expiredItems)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(failedItems, that.failedItems)
                && Objects.equals(finalizingAt, that.finalizingAt)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(inProgressAt, that.inProgressAt)
                && Objects.equals(inputFileId, that.inputFileId)
                && Objects.equals(inputTokens, that.inputTokens)
                && Objects.equals(kind, that.kind)
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(metadataSealed, that.metadataSealed)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outputFileId, that.outputFileId)
                && Objects.equals(outputTokens, that.outputTokens)
                && Objects.equals(publicId, that.publicId)
                && Objects.equals(purgeAfter, that.purgeAfter)
                && Objects.equals(purgedAt, that.purgedAt)
                && Objects.equals(requiredCertifications, that.requiredCertifications)
                && Objects.equals(runWindow, that.runWindow)
                && Objects.equals(site, that.site)
                && Objects.equals(state, that.state)
                && Objects.equals(terminalState, that.terminalState)
                && Objects.equals(totalItems, that.totalItems)
                && Objects.equals(validatedAt, that.validatedAt)
                && Objects.equals(validationErrors, that.validationErrors)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiKeyId,
                apiKeyName,
                cancelRequestedAt,
                cancelledItems,
                completedItems,
                completionWindowSecs,
                createdAt,
                dataTags,
                endpoint,
                errorCode,
                errorFileId,
                expiredItems,
                expiresAt,
                failedItems,
                finalizingAt,
                finishedAt,
                id,
                inProgressAt,
                inputFileId,
                inputTokens,
                kind,
                metadata,
                metadataSealed,
                organizationId,
                outputFileId,
                outputTokens,
                publicId,
                purgeAfter,
                purgedAt,
                requiredCertifications,
                runWindow,
                site,
                state,
                terminalState,
                totalItems,
                validatedAt,
                validationErrors,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LlmAsyncJobView{"
                + "apiKeyId="
                + apiKeyId
                + ", apiKeyName="
                + apiKeyName
                + ", cancelRequestedAt="
                + cancelRequestedAt
                + ", cancelledItems="
                + cancelledItems
                + ", completedItems="
                + completedItems
                + ", completionWindowSecs="
                + completionWindowSecs
                + ", createdAt="
                + createdAt
                + ", dataTags="
                + dataTags
                + ", endpoint="
                + endpoint
                + ", errorCode="
                + errorCode
                + ", errorFileId="
                + errorFileId
                + ", expiredItems="
                + expiredItems
                + ", expiresAt="
                + expiresAt
                + ", failedItems="
                + failedItems
                + ", finalizingAt="
                + finalizingAt
                + ", finishedAt="
                + finishedAt
                + ", id="
                + id
                + ", inProgressAt="
                + inProgressAt
                + ", inputFileId="
                + inputFileId
                + ", inputTokens="
                + inputTokens
                + ", kind="
                + kind
                + ", metadata="
                + metadata
                + ", metadataSealed="
                + metadataSealed
                + ", organizationId="
                + organizationId
                + ", outputFileId="
                + outputFileId
                + ", outputTokens="
                + outputTokens
                + ", publicId="
                + publicId
                + ", purgeAfter="
                + purgeAfter
                + ", purgedAt="
                + purgedAt
                + ", requiredCertifications="
                + requiredCertifications
                + ", runWindow="
                + runWindow
                + ", site="
                + site
                + ", state="
                + state
                + ", terminalState="
                + terminalState
                + ", totalItems="
                + totalItems
                + ", validatedAt="
                + validatedAt
                + ", validationErrors="
                + validationErrors
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LlmAsyncJobView}. */
    public static final class Builder {
        private UUID apiKeyId;
        private JsonField<String> apiKeyName = JsonField.missing();
        private JsonField<OffsetDateTime> cancelRequestedAt = JsonField.missing();
        private Integer cancelledItems;
        private Integer completedItems;
        private Integer completionWindowSecs;
        private OffsetDateTime createdAt;
        private List<String> dataTags;
        private String endpoint;
        private JsonField<String> errorCode = JsonField.missing();
        private JsonField<UUID> errorFileId = JsonField.missing();
        private Integer expiredItems;
        private OffsetDateTime expiresAt;
        private Integer failedItems;
        private JsonField<OffsetDateTime> finalizingAt = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID id;
        private JsonField<OffsetDateTime> inProgressAt = JsonField.missing();
        private JsonField<UUID> inputFileId = JsonField.missing();
        private Long inputTokens;
        private LlmAsyncJobKind kind;
        private JsonField<Map<String, Object>> metadata = JsonField.missing();
        private Boolean metadataSealed;
        private UUID organizationId;
        private JsonField<UUID> outputFileId = JsonField.missing();
        private Long outputTokens;
        private String publicId;
        private JsonField<OffsetDateTime> purgeAfter = JsonField.missing();
        private JsonField<OffsetDateTime> purgedAt = JsonField.missing();
        private List<String> requiredCertifications;
        private LlmAsyncRunWindow runWindow;
        private String site;
        private LlmAsyncJobState state;
        private JsonField<LlmAsyncJobState> terminalState = JsonField.missing();
        private Integer totalItems;
        private JsonField<OffsetDateTime> validatedAt = JsonField.missing();
        private List<ValidationError> validationErrors;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code api_key_id} property.
         *
         * @param apiKeyId the value
         * @return this builder
         */
        public Builder apiKeyId(UUID apiKeyId) {
            this.apiKeyId = apiKeyId;
            return this;
        }

        /**
         * The key's name; absent once the key is deleted.
         *
         * @param apiKeyName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder apiKeyName(String apiKeyName) {
            this.apiKeyName = JsonField.ofNullable(apiKeyName);
            return this;
        }

        /**
         * The {@code cancel_requested_at} property.
         *
         * @param cancelRequestedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cancelRequestedAt(OffsetDateTime cancelRequestedAt) {
            this.cancelRequestedAt = JsonField.ofNullable(cancelRequestedAt);
            return this;
        }

        /**
         * The {@code cancelled_items} property.
         *
         * @param cancelledItems the value
         * @return this builder
         */
        public Builder cancelledItems(Integer cancelledItems) {
            this.cancelledItems = cancelledItems;
            return this;
        }

        /**
         * The {@code completed_items} property.
         *
         * @param completedItems the value
         * @return this builder
         */
        public Builder completedItems(Integer completedItems) {
            this.completedItems = completedItems;
            return this;
        }

        /**
         * The {@code completion_window_secs} property.
         *
         * @param completionWindowSecs the value
         * @return this builder
         */
        public Builder completionWindowSecs(Integer completionWindowSecs) {
            this.completionWindowSecs = completionWindowSecs;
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
         * The {@code data_tags} property.
         *
         * @param dataTags the value
         * @return this builder
         */
        public Builder dataTags(List<String> dataTags) {
            this.dataTags = Utils.mutableList(dataTags);
            return this;
        }

        /**
         * Adds an item to {@code data_tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataTagsItem(String item) {
            if (this.dataTags == null) {
                this.dataTags = new ArrayList<>();
            }
            this.dataTags.add(item);
            return this;
        }

        /**
         * Registry path without the leading slash, for example <code>v1/chat/completions</code>.
         *
         * @param endpoint the value
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * Job-level failure code (<code>invalid_batch_file</code>, <code>validation_failed</code>,
         * ...).
         *
         * @param errorCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = JsonField.ofNullable(errorCode);
            return this;
        }

        /**
         * The {@code error_file_id} property.
         *
         * @param errorFileId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorFileId(UUID errorFileId) {
            this.errorFileId = JsonField.ofNullable(errorFileId);
            return this;
        }

        /**
         * The {@code expired_items} property.
         *
         * @param expiredItems the value
         * @return this builder
         */
        public Builder expiredItems(Integer expiredItems) {
            this.expiredItems = expiredItems;
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * The {@code failed_items} property.
         *
         * @param failedItems the value
         * @return this builder
         */
        public Builder failedItems(Integer failedItems) {
            this.failedItems = failedItems;
            return this;
        }

        /**
         * The {@code finalizing_at} property.
         *
         * @param finalizingAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder finalizingAt(OffsetDateTime finalizingAt) {
            this.finalizingAt = JsonField.ofNullable(finalizingAt);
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
         * The {@code in_progress_at} property.
         *
         * @param inProgressAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inProgressAt(OffsetDateTime inProgressAt) {
            this.inProgressAt = JsonField.ofNullable(inProgressAt);
            return this;
        }

        /**
         * The {@code input_file_id} property.
         *
         * @param inputFileId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inputFileId(UUID inputFileId) {
            this.inputFileId = JsonField.ofNullable(inputFileId);
            return this;
        }

        /**
         * The {@code input_tokens} property.
         *
         * @param inputTokens the value
         * @return this builder
         */
        public Builder inputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(LlmAsyncJobKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The batch's <code>metadata</code>: at most 16 string pairs.
         *
         * @param metadata the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder metadata(Map<String, Object> metadata) {
            this.metadata = JsonField.ofNullable(Utils.mutableMap(metadata));
            return this;
        }

        /**
         * Puts an entry in {@code metadata}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putMetadataItem(String key, Object item) {
            Map<String, Object> items = this.metadata.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.metadata = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The metadata is sealed (a job that requires <code>hds</code>): only the gateway can open
         * it, so <code>metadata</code> is absent and the console shows it as protected.
         *
         * @param metadataSealed the value
         * @return this builder
         */
        public Builder metadataSealed(Boolean metadataSealed) {
            this.metadataSealed = metadataSealed;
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
         * The {@code output_file_id} property.
         *
         * @param outputFileId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder outputFileId(UUID outputFileId) {
            this.outputFileId = JsonField.ofNullable(outputFileId);
            return this;
        }

        /**
         * The {@code output_tokens} property.
         *
         * @param outputTokens the value
         * @return this builder
         */
        public Builder outputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }

        /**
         * The id the public API shows: <code>batch_&lt;hex&gt;</code> or <code>async_&lt;hex&gt;
         * </code>.
         *
         * @param publicId the value
         * @return this builder
         */
        public Builder publicId(String publicId) {
            this.publicId = publicId;
            return this;
        }

        /**
         * When the content is deleted from the payload store.
         *
         * @param purgeAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder purgeAfter(OffsetDateTime purgeAfter) {
            this.purgeAfter = JsonField.ofNullable(purgeAfter);
            return this;
        }

        /**
         * Set once the content is gone; the row stays as metadata until the retention ends.
         *
         * @param purgedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder purgedAt(OffsetDateTime purgedAt) {
            this.purgedAt = JsonField.ofNullable(purgedAt);
            return this;
        }

        /**
         * The {@code required_certifications} property.
         *
         * @param requiredCertifications the value
         * @return this builder
         */
        public Builder requiredCertifications(List<String> requiredCertifications) {
            this.requiredCertifications = Utils.mutableList(requiredCertifications);
            return this;
        }

        /**
         * Adds an item to {@code required_certifications}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRequiredCertificationsItem(String item) {
            if (this.requiredCertifications == null) {
                this.requiredCertifications = new ArrayList<>();
            }
            this.requiredCertifications.add(item);
            return this;
        }

        /**
         * The {@code run_window} property.
         *
         * @param runWindow the value
         * @return this builder
         */
        public Builder runWindow(LlmAsyncRunWindow runWindow) {
            this.runWindow = runWindow;
            return this;
        }

        /**
         * The {@code site} property.
         *
         * @param site the value
         * @return this builder
         */
        public Builder site(String site) {
            this.site = site;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(LlmAsyncJobState state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code terminal_state} property.
         *
         * @param terminalState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder terminalState(LlmAsyncJobState terminalState) {
            this.terminalState = JsonField.ofNullable(terminalState);
            return this;
        }

        /**
         * The {@code total_items} property.
         *
         * @param totalItems the value
         * @return this builder
         */
        public Builder totalItems(Integer totalItems) {
            this.totalItems = totalItems;
            return this;
        }

        /**
         * When a batch passed validation and was queued. Absent for an async request (never
         * validated), a batch still validating or rejected, and batches validated before the
         * console recorded it.
         *
         * @param validatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder validatedAt(OffsetDateTime validatedAt) {
            this.validatedAt = JsonField.ofNullable(validatedAt);
            return this;
        }

        /**
         * At most 100 file-level or line-level errors of a rejected batch; <code>line</code> is
         * 0-based.
         *
         * @param validationErrors the value
         * @return this builder
         */
        public Builder validationErrors(List<ValidationError> validationErrors) {
            this.validationErrors = Utils.mutableList(validationErrors);
            return this;
        }

        /**
         * Adds an item to {@code validation_errors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addValidationErrorsItem(ValidationError item) {
            if (this.validationErrors == null) {
                this.validationErrors = new ArrayList<>();
            }
            this.validationErrors.add(item);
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
         * The {@code LlmAsyncJobView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LlmAsyncJobView build() {
            Utils.checkRequired(apiKeyId, "api_key_id");
            Utils.checkRequired(cancelledItems, "cancelled_items");
            Utils.checkRequired(completedItems, "completed_items");
            Utils.checkRequired(completionWindowSecs, "completion_window_secs");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(dataTags, "data_tags");
            Utils.checkRequired(endpoint, "endpoint");
            Utils.checkRequired(expiredItems, "expired_items");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(failedItems, "failed_items");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(inputTokens, "input_tokens");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(outputTokens, "output_tokens");
            Utils.checkRequired(publicId, "public_id");
            Utils.checkRequired(requiredCertifications, "required_certifications");
            Utils.checkRequired(runWindow, "run_window");
            Utils.checkRequired(site, "site");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(totalItems, "total_items");
            Utils.checkRequired(validationErrors, "validation_errors");
            return new LlmAsyncJobView(this);
        }
    }

    /**
     * Parse {@code json} as {@code LlmAsyncJobView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LlmAsyncJobView fromJson(String json) {
        return Utils.parse(json, LlmAsyncJobView.class);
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
