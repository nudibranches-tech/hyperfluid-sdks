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

/**
 * One digest's detail, as embedded in a <code>WorkloadDetail</code> or returned standalone from
 * <code>GET /images/{digest}</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ImageScanDetail {
    @JsonProperty("counts")
    private VulnerabilityCounts counts;

    @JsonProperty("cvss_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> cvssMax = JsonField.missing();

    @JsonProperty("digest")
    private String digest;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("findings")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<Finding>> findings = JsonField.missing();

    @JsonProperty("findings_truncated")
    private Boolean findingsTruncated;

    @JsonProperty("fixable")
    private FixableCounts fixable;

    @JsonProperty("image_ref")
    private String imageRef;

    @JsonProperty("running_in")
    private List<WorkloadRef> runningIn;

    @JsonProperty("scan_state")
    private ScanState scanState;

    @JsonProperty("scanned_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> scannedAt = JsonField.missing();

    @JsonProperty("scanner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scanner = JsonField.missing();

    @JsonProperty("scanner_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scannerVersion = JsonField.missing();

    @JsonProperty("severity_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> severityMax = JsonField.missing();

    @JsonProperty("shared_from_registry_scan")
    private Boolean sharedFromRegistryScan;

    @JsonProperty("status")
    private ScanStatus status;

    @JsonProperty("trigger")
    private WorkloadScanTrigger trigger;

    @JsonProperty("vuln_db_updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> vulnDbUpdatedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ImageScanDetail() {}

    private ImageScanDetail(Builder builder) {
        this.counts = builder.counts;
        this.cvssMax = builder.cvssMax;
        this.digest = builder.digest;
        this.error = builder.error;
        this.findings = builder.findings.map(Utils::copyList);
        this.findingsTruncated = builder.findingsTruncated;
        this.fixable = builder.fixable;
        this.imageRef = builder.imageRef;
        this.runningIn = Utils.copyList(builder.runningIn);
        this.scanState = builder.scanState;
        this.scannedAt = builder.scannedAt;
        this.scanner = builder.scanner;
        this.scannerVersion = builder.scannerVersion;
        this.severityMax = builder.severityMax;
        this.sharedFromRegistryScan = builder.sharedFromRegistryScan;
        this.status = builder.status;
        this.trigger = builder.trigger;
        this.vulnDbUpdatedAt = builder.vulnDbUpdatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ImageScanDetail}.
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
        builder.cvssMax = cvssMax;
        builder.digest = digest;
        builder.error = error;
        builder.findings = findings.map(Utils::mutableList);
        builder.findingsTruncated = findingsTruncated;
        builder.fixable = fixable;
        builder.imageRef = imageRef;
        builder.runningIn = Utils.mutableList(runningIn);
        builder.scanState = scanState;
        builder.scannedAt = scannedAt;
        builder.scanner = scanner;
        builder.scannerVersion = scannerVersion;
        builder.severityMax = severityMax;
        builder.sharedFromRegistryScan = sharedFromRegistryScan;
        builder.status = status;
        builder.trigger = trigger;
        builder.vulnDbUpdatedAt = vulnDbUpdatedAt;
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
     * Highest CVSS score among the stored findings.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> cvssMax() {
        return cvssMax.asOptional();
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
     * The {@code findings} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<Finding>> findings() {
        return findings.asOptional();
    }

    /**
     * The {@code findings_truncated} property.
     *
     * @return the value, never null
     */
    public Boolean findingsTruncated() {
        return Utils.required(findingsTruncated, "findings_truncated");
    }

    /**
     * The {@code fixable} property.
     *
     * @return the value, never null
     */
    public FixableCounts fixable() {
        return Utils.required(fixable, "fixable");
    }

    /**
     * The {@code image_ref} property.
     *
     * @return the value, never null
     */
    public String imageRef() {
        return Utils.required(imageRef, "image_ref");
    }

    /**
     * The {@code running_in} property.
     *
     * @return the value, never null
     */
    public List<WorkloadRef> runningIn() {
        return Utils.required(runningIn, "running_in");
    }

    /**
     * The {@code scan_state} property.
     *
     * @return the value, never null
     */
    public ScanState scanState() {
        return Utils.required(scanState, "scan_state");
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
     * <code>trivy</code> | <code>grype</code> — the backend of the last scan (ADR-0055 §4).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scanner() {
        return scanner.asOptional();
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
     * The {@code severity_max} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> severityMax() {
        return severityMax.asOptional();
    }

    /**
     * The {@code shared_from_registry_scan} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> sharedFromRegistryScan() {
        return Optional.ofNullable(sharedFromRegistryScan);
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
    public WorkloadScanTrigger trigger() {
        return Utils.required(trigger, "trigger");
    }

    /**
     * The {@code vuln_db_updated_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> vulnDbUpdatedAt() {
        return vulnDbUpdatedAt.asOptional();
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
        ImageScanDetail that = (ImageScanDetail) o;
        return Objects.equals(counts, that.counts)
                && Objects.equals(cvssMax, that.cvssMax)
                && Objects.equals(digest, that.digest)
                && Objects.equals(error, that.error)
                && Objects.equals(findings, that.findings)
                && Objects.equals(findingsTruncated, that.findingsTruncated)
                && Objects.equals(fixable, that.fixable)
                && Objects.equals(imageRef, that.imageRef)
                && Objects.equals(runningIn, that.runningIn)
                && Objects.equals(scanState, that.scanState)
                && Objects.equals(scannedAt, that.scannedAt)
                && Objects.equals(scanner, that.scanner)
                && Objects.equals(scannerVersion, that.scannerVersion)
                && Objects.equals(severityMax, that.severityMax)
                && Objects.equals(sharedFromRegistryScan, that.sharedFromRegistryScan)
                && Objects.equals(status, that.status)
                && Objects.equals(trigger, that.trigger)
                && Objects.equals(vulnDbUpdatedAt, that.vulnDbUpdatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                counts,
                cvssMax,
                digest,
                error,
                findings,
                findingsTruncated,
                fixable,
                imageRef,
                runningIn,
                scanState,
                scannedAt,
                scanner,
                scannerVersion,
                severityMax,
                sharedFromRegistryScan,
                status,
                trigger,
                vulnDbUpdatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ImageScanDetail{"
                + "counts="
                + counts
                + ", cvssMax="
                + cvssMax
                + ", digest="
                + digest
                + ", error="
                + error
                + ", findings="
                + findings
                + ", findingsTruncated="
                + findingsTruncated
                + ", fixable="
                + fixable
                + ", imageRef="
                + imageRef
                + ", runningIn="
                + runningIn
                + ", scanState="
                + scanState
                + ", scannedAt="
                + scannedAt
                + ", scanner="
                + scanner
                + ", scannerVersion="
                + scannerVersion
                + ", severityMax="
                + severityMax
                + ", sharedFromRegistryScan="
                + sharedFromRegistryScan
                + ", status="
                + status
                + ", trigger="
                + trigger
                + ", vulnDbUpdatedAt="
                + vulnDbUpdatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ImageScanDetail}. */
    public static final class Builder {
        private VulnerabilityCounts counts;
        private JsonField<Double> cvssMax = JsonField.missing();
        private String digest;
        private JsonField<String> error = JsonField.missing();
        private JsonField<List<Finding>> findings = JsonField.missing();
        private Boolean findingsTruncated;
        private FixableCounts fixable;
        private String imageRef;
        private List<WorkloadRef> runningIn;
        private ScanState scanState;
        private JsonField<OffsetDateTime> scannedAt = JsonField.missing();
        private JsonField<String> scanner = JsonField.missing();
        private JsonField<String> scannerVersion = JsonField.missing();
        private JsonField<String> severityMax = JsonField.missing();
        private Boolean sharedFromRegistryScan;
        private ScanStatus status;
        private WorkloadScanTrigger trigger;
        private JsonField<OffsetDateTime> vulnDbUpdatedAt = JsonField.missing();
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
         * Highest CVSS score among the stored findings.
         *
         * @param cvssMax the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cvssMax(Double cvssMax) {
            this.cvssMax = JsonField.ofNullable(cvssMax);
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
         * The {@code findings} property.
         *
         * @param findings the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder findings(List<Finding> findings) {
            this.findings = JsonField.ofNullable(Utils.mutableList(findings));
            return this;
        }

        /**
         * Adds an item to {@code findings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFindingsItem(Finding item) {
            List<Finding> items = this.findings.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.findings = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code findings_truncated} property.
         *
         * @param findingsTruncated the value
         * @return this builder
         */
        public Builder findingsTruncated(Boolean findingsTruncated) {
            this.findingsTruncated = findingsTruncated;
            return this;
        }

        /**
         * The {@code fixable} property.
         *
         * @param fixable the value
         * @return this builder
         */
        public Builder fixable(FixableCounts fixable) {
            this.fixable = fixable;
            return this;
        }

        /**
         * The {@code image_ref} property.
         *
         * @param imageRef the value
         * @return this builder
         */
        public Builder imageRef(String imageRef) {
            this.imageRef = imageRef;
            return this;
        }

        /**
         * The {@code running_in} property.
         *
         * @param runningIn the value
         * @return this builder
         */
        public Builder runningIn(List<WorkloadRef> runningIn) {
            this.runningIn = Utils.mutableList(runningIn);
            return this;
        }

        /**
         * Adds an item to {@code running_in}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRunningInItem(WorkloadRef item) {
            if (this.runningIn == null) {
                this.runningIn = new ArrayList<>();
            }
            this.runningIn.add(item);
            return this;
        }

        /**
         * The {@code scan_state} property.
         *
         * @param scanState the value
         * @return this builder
         */
        public Builder scanState(ScanState scanState) {
            this.scanState = scanState;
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
         * <code>trivy</code> | <code>grype</code> — the backend of the last scan (ADR-0055 §4).
         *
         * @param scanner the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scanner(String scanner) {
            this.scanner = JsonField.ofNullable(scanner);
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
         * The {@code severity_max} property.
         *
         * @param severityMax the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder severityMax(String severityMax) {
            this.severityMax = JsonField.ofNullable(severityMax);
            return this;
        }

        /**
         * The {@code shared_from_registry_scan} property.
         *
         * @param sharedFromRegistryScan the value
         * @return this builder
         */
        public Builder sharedFromRegistryScan(Boolean sharedFromRegistryScan) {
            this.sharedFromRegistryScan = sharedFromRegistryScan;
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
        public Builder trigger(WorkloadScanTrigger trigger) {
            this.trigger = trigger;
            return this;
        }

        /**
         * The {@code vuln_db_updated_at} property.
         *
         * @param vulnDbUpdatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder vulnDbUpdatedAt(OffsetDateTime vulnDbUpdatedAt) {
            this.vulnDbUpdatedAt = JsonField.ofNullable(vulnDbUpdatedAt);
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
         * The {@code ImageScanDetail}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ImageScanDetail build() {
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(digest, "digest");
            Utils.checkRequired(findingsTruncated, "findings_truncated");
            Utils.checkRequired(fixable, "fixable");
            Utils.checkRequired(imageRef, "image_ref");
            Utils.checkRequired(runningIn, "running_in");
            Utils.checkRequired(scanState, "scan_state");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(trigger, "trigger");
            return new ImageScanDetail(this);
        }
    }

    /**
     * Parse {@code json} as {@code ImageScanDetail}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ImageScanDetail fromJson(String json) {
        return Utils.parse(json, ImageScanDetail.class);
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
