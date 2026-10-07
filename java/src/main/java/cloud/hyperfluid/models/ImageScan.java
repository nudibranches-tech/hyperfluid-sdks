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
 * A persisted image scan — one row per <code>(registry_id, digest)</code>. The <code>report</code>
 * is the full Trivy JSON; the read-views and the API surface only the summary projection ([<code>
 * ScanSummary</code>]).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ImageScan {
    @JsonProperty("counts")
    private VulnerabilityCounts counts;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("digest")
    private String digest;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("registry_id")
    private UUID registryId;

    @JsonProperty("report")
    private Object report;

    @JsonProperty("repository")
    private String repository;

    @JsonProperty("scanned_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> scannedAt = JsonField.missing();

    @JsonProperty("scanner_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scannerVersion = JsonField.missing();

    @JsonProperty("severity_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> severityMax = JsonField.missing();

    @JsonProperty("status")
    private ScanStatus status;

    @JsonProperty("trigger")
    private ScanTrigger trigger;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ImageScan() {}

    private ImageScan(Builder builder) {
        this.counts = builder.counts;
        this.createdAt = builder.createdAt;
        this.digest = builder.digest;
        this.error = builder.error;
        this.id = builder.id;
        this.registryId = builder.registryId;
        this.report = builder.report;
        this.repository = builder.repository;
        this.scannedAt = builder.scannedAt;
        this.scannerVersion = builder.scannerVersion;
        this.severityMax = builder.severityMax;
        this.status = builder.status;
        this.trigger = builder.trigger;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ImageScan}.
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
        builder.counts = counts;
        builder.createdAt = createdAt;
        builder.digest = digest;
        builder.error = error;
        builder.id = id;
        builder.registryId = registryId;
        builder.report = report;
        builder.repository = repository;
        builder.scannedAt = scannedAt;
        builder.scannerVersion = scannerVersion;
        builder.severityMax = severityMax;
        builder.status = status;
        builder.trigger = trigger;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code counts} property.
     *
     * @return the value, never null
     */
    public VulnerabilityCounts counts() {
        return Utils.required(counts, "counts");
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
     * The {@code digest} property.
     *
     * @return the value, never null
     */
    public String digest() {
        return Utils.required(digest, "digest");
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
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
     * The {@code registry_id} property.
     *
     * @return the value, never null
     */
    public UUID registryId() {
        return Utils.required(registryId, "registry_id");
    }

    /**
     * Full Trivy JSON report; <code>None</code> until published / on failure.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> report() {
        return Optional.ofNullable(report);
    }

    /**
     * The {@code repository} property.
     *
     * @return the value, never null
     */
    public String repository() {
        return Utils.required(repository, "repository");
    }

    /**
     * The {@code scanned_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> scannedAt() {
        return scannedAt.asOptional();
    }

    /**
     * The {@code scanner_version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scannerVersion() {
        return scannerVersion.asOptional();
    }

    /**
     * Most severe non-empty bucket as the canonical UPPERCASE token (<code>CRITICAL</code>/<code>
     * HIGH</code>/…); <code>None</code> when clean or not yet scanned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> severityMax() {
        return severityMax.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public ScanStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code trigger} property.
     *
     * @return the value, never null
     */
    public ScanTrigger trigger() {
        return Utils.required(trigger, "trigger");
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
        ImageScan that = (ImageScan) o;
        return Objects.equals(counts, that.counts)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(digest, that.digest)
                && Objects.equals(error, that.error)
                && Objects.equals(id, that.id)
                && Objects.equals(registryId, that.registryId)
                && Objects.equals(report, that.report)
                && Objects.equals(repository, that.repository)
                && Objects.equals(scannedAt, that.scannedAt)
                && Objects.equals(scannerVersion, that.scannerVersion)
                && Objects.equals(severityMax, that.severityMax)
                && Objects.equals(status, that.status)
                && Objects.equals(trigger, that.trigger)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                counts,
                createdAt,
                digest,
                error,
                id,
                registryId,
                report,
                repository,
                scannedAt,
                scannerVersion,
                severityMax,
                status,
                trigger,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ImageScan{"
                + "counts="
                + counts
                + ", createdAt="
                + createdAt
                + ", digest="
                + digest
                + ", error="
                + error
                + ", id="
                + id
                + ", registryId="
                + registryId
                + ", report="
                + report
                + ", repository="
                + repository
                + ", scannedAt="
                + scannedAt
                + ", scannerVersion="
                + scannerVersion
                + ", severityMax="
                + severityMax
                + ", status="
                + status
                + ", trigger="
                + trigger
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ImageScan}. */
    public static final class Builder {
        private VulnerabilityCounts counts;
        private OffsetDateTime createdAt;
        private String digest;
        private JsonField<String> error = JsonField.missing();
        private UUID id;
        private UUID registryId;
        private Object report;
        private String repository;
        private JsonField<OffsetDateTime> scannedAt = JsonField.missing();
        private JsonField<String> scannerVersion = JsonField.missing();
        private JsonField<String> severityMax = JsonField.missing();
        private ScanStatus status;
        private ScanTrigger trigger;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code counts} property.
         *
         * @param counts the value
         * @return this builder
         */
        public Builder counts(VulnerabilityCounts counts) {
            this.counts = counts;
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
         * The {@code digest} property.
         *
         * @param digest the value
         * @return this builder
         */
        public Builder digest(String digest) {
            this.digest = digest;
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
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
         * The {@code registry_id} property.
         *
         * @param registryId the value
         * @return this builder
         */
        public Builder registryId(UUID registryId) {
            this.registryId = registryId;
            return this;
        }

        /**
         * Full Trivy JSON report; <code>None</code> until published / on failure.
         *
         * @param report the value
         * @return this builder
         */
        public Builder report(Object report) {
            this.report = report;
            return this;
        }

        /**
         * The {@code repository} property.
         *
         * @param repository the value
         * @return this builder
         */
        public Builder repository(String repository) {
            this.repository = repository;
            return this;
        }

        /**
         * The {@code scanned_at} property.
         *
         * @param scannedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scannedAt(OffsetDateTime scannedAt) {
            this.scannedAt = JsonField.ofNullable(scannedAt);
            return this;
        }

        /**
         * The {@code scanner_version} property.
         *
         * @param scannerVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scannerVersion(String scannerVersion) {
            this.scannerVersion = JsonField.ofNullable(scannerVersion);
            return this;
        }

        /**
         * Most severe non-empty bucket as the canonical UPPERCASE token (<code>CRITICAL</code>/
         * <code>HIGH</code>/…); <code>None</code> when clean or not yet scanned.
         *
         * @param severityMax the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder severityMax(String severityMax) {
            this.severityMax = JsonField.ofNullable(severityMax);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(ScanStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code trigger} property.
         *
         * @param trigger the value
         * @return this builder
         */
        public Builder trigger(ScanTrigger trigger) {
            this.trigger = trigger;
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
         * The {@code ImageScan}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ImageScan build() {
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(digest, "digest");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(registryId, "registry_id");
            Utils.checkRequired(repository, "repository");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(trigger, "trigger");
            Utils.checkRequired(updatedAt, "updated_at");
            return new ImageScan(this);
        }
    }

    /**
     * Parse {@code json} as {@code ImageScan}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ImageScan fromJson(String json) {
        return Utils.parse(json, ImageScan.class);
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
