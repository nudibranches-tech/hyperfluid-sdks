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
 * One digest's cross-workload posture, the <code>top_images</code>/<code>stale</code> row shape.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ImagePosture {
    @JsonProperty("counts")
    private VulnerabilityCounts counts;

    @JsonProperty("digest")
    private String digest;

    @JsonProperty("fixable")
    private FixableCounts fixable;

    @JsonProperty("image_ref")
    private String imageRef;

    @JsonProperty("organizations")
    private List<OrgRef> organizations;

    @JsonProperty("scan_state")
    private ScanState scanState;

    @JsonProperty("scanned_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> scannedAt = JsonField.missing();

    @JsonProperty("severity_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> severityMax = JsonField.missing();

    @JsonProperty("workloads")
    private Long workloads;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ImagePosture() {}

    private ImagePosture(Builder builder) {
        this.counts = builder.counts;
        this.digest = builder.digest;
        this.fixable = builder.fixable;
        this.imageRef = builder.imageRef;
        this.organizations = Utils.copyList(builder.organizations);
        this.scanState = builder.scanState;
        this.scannedAt = builder.scannedAt;
        this.severityMax = builder.severityMax;
        this.workloads = builder.workloads;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ImagePosture}.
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
        builder.digest = digest;
        builder.fixable = fixable;
        builder.imageRef = imageRef;
        builder.organizations = Utils.mutableList(organizations);
        builder.scanState = scanState;
        builder.scannedAt = scannedAt;
        builder.severityMax = severityMax;
        builder.workloads = workloads;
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
     * The {@code digest} property.
     *
     * @return the value, never null
     */
    public String digest() {
        return Utils.required(digest, "digest");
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
     * The {@code organizations} property.
     *
     * @return the value, never null
     */
    public List<OrgRef> organizations() {
        return Utils.required(organizations, "organizations");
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
     * The {@code severity_max} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> severityMax() {
        return severityMax.asOptional();
    }

    /**
     * The {@code workloads} property.
     *
     * @return the value, never null
     */
    public Long workloads() {
        return Utils.required(workloads, "workloads");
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
        ImagePosture that = (ImagePosture) o;
        return Objects.equals(counts, that.counts)
                && Objects.equals(digest, that.digest)
                && Objects.equals(fixable, that.fixable)
                && Objects.equals(imageRef, that.imageRef)
                && Objects.equals(organizations, that.organizations)
                && Objects.equals(scanState, that.scanState)
                && Objects.equals(scannedAt, that.scannedAt)
                && Objects.equals(severityMax, that.severityMax)
                && Objects.equals(workloads, that.workloads)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                counts,
                digest,
                fixable,
                imageRef,
                organizations,
                scanState,
                scannedAt,
                severityMax,
                workloads,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ImagePosture{"
                + "counts="
                + counts
                + ", digest="
                + digest
                + ", fixable="
                + fixable
                + ", imageRef="
                + imageRef
                + ", organizations="
                + organizations
                + ", scanState="
                + scanState
                + ", scannedAt="
                + scannedAt
                + ", severityMax="
                + severityMax
                + ", workloads="
                + workloads
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ImagePosture}. */
    public static final class Builder {
        private VulnerabilityCounts counts;
        private String digest;
        private FixableCounts fixable;
        private String imageRef;
        private List<OrgRef> organizations;
        private ScanState scanState;
        private JsonField<OffsetDateTime> scannedAt = JsonField.missing();
        private JsonField<String> severityMax = JsonField.missing();
        private Long workloads;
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
         * The {@code organizations} property.
         *
         * @param organizations the value
         * @return this builder
         */
        public Builder organizations(List<OrgRef> organizations) {
            this.organizations = Utils.mutableList(organizations);
            return this;
        }

        /**
         * Adds an item to {@code organizations}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOrganizationsItem(OrgRef item) {
            if (this.organizations == null) {
                this.organizations = new ArrayList<>();
            }
            this.organizations.add(item);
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
         * The {@code workloads} property.
         *
         * @param workloads the value
         * @return this builder
         */
        public Builder workloads(Long workloads) {
            this.workloads = workloads;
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
         * The {@code ImagePosture}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ImagePosture build() {
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(digest, "digest");
            Utils.checkRequired(fixable, "fixable");
            Utils.checkRequired(imageRef, "image_ref");
            Utils.checkRequired(organizations, "organizations");
            Utils.checkRequired(scanState, "scan_state");
            Utils.checkRequired(workloads, "workloads");
            return new ImagePosture(this);
        }
    }

    /**
     * Parse {@code json} as {@code ImagePosture}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ImagePosture fromJson(String json) {
        return Utils.parse(json, ImagePosture.class);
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
