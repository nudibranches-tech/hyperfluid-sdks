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
 * A file of an organization: an uploaded batch input, or a batch's output or error file.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LlmAsyncFileView {
    @JsonProperty("api_key_id")
    private UUID apiKeyId;

    @JsonProperty("api_key_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> apiKeyName = JsonField.missing();

    @JsonProperty("bytes")
    private Long bytes;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("deleted_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> deletedAt = JsonField.missing();

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("filename")
    private String filename;

    @JsonProperty("filename_sealed")
    private Boolean filenameSealed;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("job_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> jobId = JsonField.missing();

    @JsonProperty("line_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> lineCount = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("public_id")
    private String publicId;

    @JsonProperty("purged_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> purgedAt = JsonField.missing();

    @JsonProperty("purpose")
    private LlmAsyncFilePurpose purpose;

    @JsonProperty("site")
    private String site;

    @JsonProperty("state")
    private LlmAsyncFileState state;

    @JsonProperty("uploaded_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> uploadedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LlmAsyncFileView() {}

    private LlmAsyncFileView(Builder builder) {
        this.apiKeyId = builder.apiKeyId;
        this.apiKeyName = builder.apiKeyName;
        this.bytes = builder.bytes;
        this.createdAt = builder.createdAt;
        this.deletedAt = builder.deletedAt;
        this.expiresAt = builder.expiresAt;
        this.filename = builder.filename;
        this.filenameSealed = builder.filenameSealed;
        this.id = builder.id;
        this.jobId = builder.jobId;
        this.lineCount = builder.lineCount;
        this.organizationId = builder.organizationId;
        this.publicId = builder.publicId;
        this.purgedAt = builder.purgedAt;
        this.purpose = builder.purpose;
        this.site = builder.site;
        this.state = builder.state;
        this.uploadedAt = builder.uploadedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LlmAsyncFileView}.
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
        builder.bytes = bytes;
        builder.createdAt = createdAt;
        builder.deletedAt = deletedAt;
        builder.expiresAt = expiresAt;
        builder.filename = filename;
        builder.filenameSealed = filenameSealed;
        builder.id = id;
        builder.jobId = jobId;
        builder.lineCount = lineCount;
        builder.organizationId = organizationId;
        builder.publicId = publicId;
        builder.purgedAt = purgedAt;
        builder.purpose = purpose;
        builder.site = site;
        builder.state = state;
        builder.uploadedAt = uploadedAt;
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
     * The {@code api_key_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> apiKeyName() {
        return apiKeyName.asOptional();
    }

    /**
     * Plaintext size; zero while the file is uploading.
     *
     * @return the value, never null
     */
    public Long bytes() {
        return Utils.required(bytes, "bytes");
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
     * The {@code deleted_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> deletedAt() {
        return deletedAt.asOptional();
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
     * Empty when <code>filename_sealed</code>.
     *
     * @return the value, never null
     */
    public String filename() {
        return Utils.required(filename, "filename");
    }

    /**
     * The name is sealed (a file that requires <code>hds</code>): only the gateway can open it, so
     * <code>filename</code> is empty and the console shows it as protected.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> filenameSealed() {
        return Optional.ofNullable(filenameSealed);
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
     * Output and error files: the batch that wrote them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> jobId() {
        return jobId.asOptional();
    }

    /**
     * The {@code line_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> lineCount() {
        return lineCount.asOptional();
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
     * The id the public API shows: <code>file-&lt;hex&gt;</code>.
     *
     * @return the value, never null
     */
    public String publicId() {
        return Utils.required(publicId, "public_id");
    }

    /**
     * The {@code purged_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> purgedAt() {
        return purgedAt.asOptional();
    }

    /**
     * The {@code purpose} property.
     *
     * @return the value, never null
     */
    public LlmAsyncFilePurpose purpose() {
        return Utils.required(purpose, "purpose");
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
    public LlmAsyncFileState state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code uploaded_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> uploadedAt() {
        return uploadedAt.asOptional();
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
        LlmAsyncFileView that = (LlmAsyncFileView) o;
        return Objects.equals(apiKeyId, that.apiKeyId)
                && Objects.equals(apiKeyName, that.apiKeyName)
                && Objects.equals(bytes, that.bytes)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(deletedAt, that.deletedAt)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(filename, that.filename)
                && Objects.equals(filenameSealed, that.filenameSealed)
                && Objects.equals(id, that.id)
                && Objects.equals(jobId, that.jobId)
                && Objects.equals(lineCount, that.lineCount)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(publicId, that.publicId)
                && Objects.equals(purgedAt, that.purgedAt)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(site, that.site)
                && Objects.equals(state, that.state)
                && Objects.equals(uploadedAt, that.uploadedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiKeyId,
                apiKeyName,
                bytes,
                createdAt,
                deletedAt,
                expiresAt,
                filename,
                filenameSealed,
                id,
                jobId,
                lineCount,
                organizationId,
                publicId,
                purgedAt,
                purpose,
                site,
                state,
                uploadedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LlmAsyncFileView{"
                + "apiKeyId="
                + apiKeyId
                + ", apiKeyName="
                + apiKeyName
                + ", bytes="
                + bytes
                + ", createdAt="
                + createdAt
                + ", deletedAt="
                + deletedAt
                + ", expiresAt="
                + expiresAt
                + ", filename="
                + filename
                + ", filenameSealed="
                + filenameSealed
                + ", id="
                + id
                + ", jobId="
                + jobId
                + ", lineCount="
                + lineCount
                + ", organizationId="
                + organizationId
                + ", publicId="
                + publicId
                + ", purgedAt="
                + purgedAt
                + ", purpose="
                + purpose
                + ", site="
                + site
                + ", state="
                + state
                + ", uploadedAt="
                + uploadedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LlmAsyncFileView}. */
    public static final class Builder {
        private UUID apiKeyId;
        private JsonField<String> apiKeyName = JsonField.missing();
        private Long bytes;
        private OffsetDateTime createdAt;
        private JsonField<OffsetDateTime> deletedAt = JsonField.missing();
        private OffsetDateTime expiresAt;
        private String filename;
        private Boolean filenameSealed;
        private UUID id;
        private JsonField<UUID> jobId = JsonField.missing();
        private JsonField<Integer> lineCount = JsonField.missing();
        private UUID organizationId;
        private String publicId;
        private JsonField<OffsetDateTime> purgedAt = JsonField.missing();
        private LlmAsyncFilePurpose purpose;
        private String site;
        private LlmAsyncFileState state;
        private JsonField<OffsetDateTime> uploadedAt = JsonField.missing();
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
         * The {@code api_key_name} property.
         *
         * @param apiKeyName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder apiKeyName(String apiKeyName) {
            this.apiKeyName = JsonField.ofNullable(apiKeyName);
            return this;
        }

        /**
         * Plaintext size; zero while the file is uploading.
         *
         * @param bytes the value
         * @return this builder
         */
        public Builder bytes(Long bytes) {
            this.bytes = bytes;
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
         * The {@code deleted_at} property.
         *
         * @param deletedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deletedAt(OffsetDateTime deletedAt) {
            this.deletedAt = JsonField.ofNullable(deletedAt);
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
         * Empty when <code>filename_sealed</code>.
         *
         * @param filename the value
         * @return this builder
         */
        public Builder filename(String filename) {
            this.filename = filename;
            return this;
        }

        /**
         * The name is sealed (a file that requires <code>hds</code>): only the gateway can open it,
         * so <code>filename</code> is empty and the console shows it as protected.
         *
         * @param filenameSealed the value
         * @return this builder
         */
        public Builder filenameSealed(Boolean filenameSealed) {
            this.filenameSealed = filenameSealed;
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
         * Output and error files: the batch that wrote them.
         *
         * @param jobId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder jobId(UUID jobId) {
            this.jobId = JsonField.ofNullable(jobId);
            return this;
        }

        /**
         * The {@code line_count} property.
         *
         * @param lineCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lineCount(Integer lineCount) {
            this.lineCount = JsonField.ofNullable(lineCount);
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
         * The id the public API shows: <code>file-&lt;hex&gt;</code>.
         *
         * @param publicId the value
         * @return this builder
         */
        public Builder publicId(String publicId) {
            this.publicId = publicId;
            return this;
        }

        /**
         * The {@code purged_at} property.
         *
         * @param purgedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder purgedAt(OffsetDateTime purgedAt) {
            this.purgedAt = JsonField.ofNullable(purgedAt);
            return this;
        }

        /**
         * The {@code purpose} property.
         *
         * @param purpose the value
         * @return this builder
         */
        public Builder purpose(LlmAsyncFilePurpose purpose) {
            this.purpose = purpose;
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
        public Builder state(LlmAsyncFileState state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code uploaded_at} property.
         *
         * @param uploadedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder uploadedAt(OffsetDateTime uploadedAt) {
            this.uploadedAt = JsonField.ofNullable(uploadedAt);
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
         * The {@code LlmAsyncFileView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LlmAsyncFileView build() {
            Utils.checkRequired(apiKeyId, "api_key_id");
            Utils.checkRequired(bytes, "bytes");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(filename, "filename");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(publicId, "public_id");
            Utils.checkRequired(purpose, "purpose");
            Utils.checkRequired(site, "site");
            Utils.checkRequired(state, "state");
            return new LlmAsyncFileView(this);
        }
    }

    /**
     * Parse {@code json} as {@code LlmAsyncFileView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LlmAsyncFileView fromJson(String json) {
        return Utils.parse(json, LlmAsyncFileView.class);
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
