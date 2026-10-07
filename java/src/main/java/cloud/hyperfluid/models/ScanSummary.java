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

/**
 * Lightweight projection for read-views (catalog/tag badges) and list endpoints — never carries the
 * full <code>report</code> blob.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScanSummary {
    @JsonProperty("counts")
    private VulnerabilityCounts counts;

    @JsonProperty("digest")
    private String digest;

    @JsonProperty("scanned_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> scannedAt = JsonField.missing();

    @JsonProperty("severity_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> severityMax = JsonField.missing();

    @JsonProperty("status")
    private ScanStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScanSummary() {}

    private ScanSummary(Builder builder) {
        this.counts = builder.counts;
        this.digest = builder.digest;
        this.scannedAt = builder.scannedAt;
        this.severityMax = builder.severityMax;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScanSummary}.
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
        builder.scannedAt = scannedAt;
        builder.severityMax = severityMax;
        builder.status = status;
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
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public ScanStatus status() {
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
        ScanSummary that = (ScanSummary) o;
        return Objects.equals(counts, that.counts)
                && Objects.equals(digest, that.digest)
                && Objects.equals(scannedAt, that.scannedAt)
                && Objects.equals(severityMax, that.severityMax)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(counts, digest, scannedAt, severityMax, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "ScanSummary{"
                + "counts="
                + counts
                + ", digest="
                + digest
                + ", scannedAt="
                + scannedAt
                + ", severityMax="
                + severityMax
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScanSummary}. */
    public static final class Builder {
        private VulnerabilityCounts counts;
        private String digest;
        private JsonField<OffsetDateTime> scannedAt = JsonField.missing();
        private JsonField<String> severityMax = JsonField.missing();
        private ScanStatus status;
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
         * The {@code ScanSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScanSummary build() {
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(digest, "digest");
            Utils.checkRequired(status, "status");
            return new ScanSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScanSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScanSummary fromJson(String json) {
        return Utils.parse(json, ScanSummary.class);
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
