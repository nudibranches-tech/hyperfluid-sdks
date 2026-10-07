// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * Response for classification statistics.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ClassificationStatsResponse {
    @JsonProperty("ai_classified_count")
    private Long aiClassifiedCount;

    @JsonProperty("classified_count")
    private Long classifiedCount;

    @JsonProperty("confidential_count")
    private Long confidentialCount;

    @JsonProperty("financial_count")
    private Long financialCount;

    @JsonProperty("internal_count")
    private Long internalCount;

    @JsonProperty("legal_count")
    private Long legalCount;

    @JsonProperty("manual_classified_count")
    private Long manualClassifiedCount;

    @JsonProperty("pci_count")
    private Long pciCount;

    @JsonProperty("phi_count")
    private Long phiCount;

    @JsonProperty("pii_count")
    private Long piiCount;

    @JsonProperty("public_count")
    private Long publicCount;

    @JsonProperty("restricted_count")
    private Long restrictedCount;

    @JsonProperty("total_tables")
    private Long totalTables;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ClassificationStatsResponse() {}

    private ClassificationStatsResponse(Builder builder) {
        this.aiClassifiedCount = builder.aiClassifiedCount;
        this.classifiedCount = builder.classifiedCount;
        this.confidentialCount = builder.confidentialCount;
        this.financialCount = builder.financialCount;
        this.internalCount = builder.internalCount;
        this.legalCount = builder.legalCount;
        this.manualClassifiedCount = builder.manualClassifiedCount;
        this.pciCount = builder.pciCount;
        this.phiCount = builder.phiCount;
        this.piiCount = builder.piiCount;
        this.publicCount = builder.publicCount;
        this.restrictedCount = builder.restrictedCount;
        this.totalTables = builder.totalTables;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ClassificationStatsResponse}.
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
        builder.aiClassifiedCount = aiClassifiedCount;
        builder.classifiedCount = classifiedCount;
        builder.confidentialCount = confidentialCount;
        builder.financialCount = financialCount;
        builder.internalCount = internalCount;
        builder.legalCount = legalCount;
        builder.manualClassifiedCount = manualClassifiedCount;
        builder.pciCount = pciCount;
        builder.phiCount = phiCount;
        builder.piiCount = piiCount;
        builder.publicCount = publicCount;
        builder.restrictedCount = restrictedCount;
        builder.totalTables = totalTables;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ai_classified_count} property.
     *
     * @return the value, never null
     */
    public Long aiClassifiedCount() {
        return Utils.required(aiClassifiedCount, "ai_classified_count");
    }

    /**
     * The {@code classified_count} property.
     *
     * @return the value, never null
     */
    public Long classifiedCount() {
        return Utils.required(classifiedCount, "classified_count");
    }

    /**
     * The {@code confidential_count} property.
     *
     * @return the value, never null
     */
    public Long confidentialCount() {
        return Utils.required(confidentialCount, "confidential_count");
    }

    /**
     * The {@code financial_count} property.
     *
     * @return the value, never null
     */
    public Long financialCount() {
        return Utils.required(financialCount, "financial_count");
    }

    /**
     * The {@code internal_count} property.
     *
     * @return the value, never null
     */
    public Long internalCount() {
        return Utils.required(internalCount, "internal_count");
    }

    /**
     * The {@code legal_count} property.
     *
     * @return the value, never null
     */
    public Long legalCount() {
        return Utils.required(legalCount, "legal_count");
    }

    /**
     * The {@code manual_classified_count} property.
     *
     * @return the value, never null
     */
    public Long manualClassifiedCount() {
        return Utils.required(manualClassifiedCount, "manual_classified_count");
    }

    /**
     * The {@code pci_count} property.
     *
     * @return the value, never null
     */
    public Long pciCount() {
        return Utils.required(pciCount, "pci_count");
    }

    /**
     * The {@code phi_count} property.
     *
     * @return the value, never null
     */
    public Long phiCount() {
        return Utils.required(phiCount, "phi_count");
    }

    /**
     * The {@code pii_count} property.
     *
     * @return the value, never null
     */
    public Long piiCount() {
        return Utils.required(piiCount, "pii_count");
    }

    /**
     * The {@code public_count} property.
     *
     * @return the value, never null
     */
    public Long publicCount() {
        return Utils.required(publicCount, "public_count");
    }

    /**
     * The {@code restricted_count} property.
     *
     * @return the value, never null
     */
    public Long restrictedCount() {
        return Utils.required(restrictedCount, "restricted_count");
    }

    /**
     * The {@code total_tables} property.
     *
     * @return the value, never null
     */
    public Long totalTables() {
        return Utils.required(totalTables, "total_tables");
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
        ClassificationStatsResponse that = (ClassificationStatsResponse) o;
        return Objects.equals(aiClassifiedCount, that.aiClassifiedCount)
                && Objects.equals(classifiedCount, that.classifiedCount)
                && Objects.equals(confidentialCount, that.confidentialCount)
                && Objects.equals(financialCount, that.financialCount)
                && Objects.equals(internalCount, that.internalCount)
                && Objects.equals(legalCount, that.legalCount)
                && Objects.equals(manualClassifiedCount, that.manualClassifiedCount)
                && Objects.equals(pciCount, that.pciCount)
                && Objects.equals(phiCount, that.phiCount)
                && Objects.equals(piiCount, that.piiCount)
                && Objects.equals(publicCount, that.publicCount)
                && Objects.equals(restrictedCount, that.restrictedCount)
                && Objects.equals(totalTables, that.totalTables)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                aiClassifiedCount,
                classifiedCount,
                confidentialCount,
                financialCount,
                internalCount,
                legalCount,
                manualClassifiedCount,
                pciCount,
                phiCount,
                piiCount,
                publicCount,
                restrictedCount,
                totalTables,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ClassificationStatsResponse{"
                + "aiClassifiedCount="
                + aiClassifiedCount
                + ", classifiedCount="
                + classifiedCount
                + ", confidentialCount="
                + confidentialCount
                + ", financialCount="
                + financialCount
                + ", internalCount="
                + internalCount
                + ", legalCount="
                + legalCount
                + ", manualClassifiedCount="
                + manualClassifiedCount
                + ", pciCount="
                + pciCount
                + ", phiCount="
                + phiCount
                + ", piiCount="
                + piiCount
                + ", publicCount="
                + publicCount
                + ", restrictedCount="
                + restrictedCount
                + ", totalTables="
                + totalTables
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ClassificationStatsResponse}. */
    public static final class Builder {
        private Long aiClassifiedCount;
        private Long classifiedCount;
        private Long confidentialCount;
        private Long financialCount;
        private Long internalCount;
        private Long legalCount;
        private Long manualClassifiedCount;
        private Long pciCount;
        private Long phiCount;
        private Long piiCount;
        private Long publicCount;
        private Long restrictedCount;
        private Long totalTables;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ai_classified_count} property.
         *
         * @param aiClassifiedCount the value
         * @return this builder
         */
        public Builder aiClassifiedCount(Long aiClassifiedCount) {
            this.aiClassifiedCount = aiClassifiedCount;
            return this;
        }

        /**
         * The {@code classified_count} property.
         *
         * @param classifiedCount the value
         * @return this builder
         */
        public Builder classifiedCount(Long classifiedCount) {
            this.classifiedCount = classifiedCount;
            return this;
        }

        /**
         * The {@code confidential_count} property.
         *
         * @param confidentialCount the value
         * @return this builder
         */
        public Builder confidentialCount(Long confidentialCount) {
            this.confidentialCount = confidentialCount;
            return this;
        }

        /**
         * The {@code financial_count} property.
         *
         * @param financialCount the value
         * @return this builder
         */
        public Builder financialCount(Long financialCount) {
            this.financialCount = financialCount;
            return this;
        }

        /**
         * The {@code internal_count} property.
         *
         * @param internalCount the value
         * @return this builder
         */
        public Builder internalCount(Long internalCount) {
            this.internalCount = internalCount;
            return this;
        }

        /**
         * The {@code legal_count} property.
         *
         * @param legalCount the value
         * @return this builder
         */
        public Builder legalCount(Long legalCount) {
            this.legalCount = legalCount;
            return this;
        }

        /**
         * The {@code manual_classified_count} property.
         *
         * @param manualClassifiedCount the value
         * @return this builder
         */
        public Builder manualClassifiedCount(Long manualClassifiedCount) {
            this.manualClassifiedCount = manualClassifiedCount;
            return this;
        }

        /**
         * The {@code pci_count} property.
         *
         * @param pciCount the value
         * @return this builder
         */
        public Builder pciCount(Long pciCount) {
            this.pciCount = pciCount;
            return this;
        }

        /**
         * The {@code phi_count} property.
         *
         * @param phiCount the value
         * @return this builder
         */
        public Builder phiCount(Long phiCount) {
            this.phiCount = phiCount;
            return this;
        }

        /**
         * The {@code pii_count} property.
         *
         * @param piiCount the value
         * @return this builder
         */
        public Builder piiCount(Long piiCount) {
            this.piiCount = piiCount;
            return this;
        }

        /**
         * The {@code public_count} property.
         *
         * @param publicCount the value
         * @return this builder
         */
        public Builder publicCount(Long publicCount) {
            this.publicCount = publicCount;
            return this;
        }

        /**
         * The {@code restricted_count} property.
         *
         * @param restrictedCount the value
         * @return this builder
         */
        public Builder restrictedCount(Long restrictedCount) {
            this.restrictedCount = restrictedCount;
            return this;
        }

        /**
         * The {@code total_tables} property.
         *
         * @param totalTables the value
         * @return this builder
         */
        public Builder totalTables(Long totalTables) {
            this.totalTables = totalTables;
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
         * The {@code ClassificationStatsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ClassificationStatsResponse build() {
            Utils.checkRequired(aiClassifiedCount, "ai_classified_count");
            Utils.checkRequired(classifiedCount, "classified_count");
            Utils.checkRequired(confidentialCount, "confidential_count");
            Utils.checkRequired(financialCount, "financial_count");
            Utils.checkRequired(internalCount, "internal_count");
            Utils.checkRequired(legalCount, "legal_count");
            Utils.checkRequired(manualClassifiedCount, "manual_classified_count");
            Utils.checkRequired(pciCount, "pci_count");
            Utils.checkRequired(phiCount, "phi_count");
            Utils.checkRequired(piiCount, "pii_count");
            Utils.checkRequired(publicCount, "public_count");
            Utils.checkRequired(restrictedCount, "restricted_count");
            Utils.checkRequired(totalTables, "total_tables");
            return new ClassificationStatsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ClassificationStatsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ClassificationStatsResponse fromJson(String json) {
        return Utils.parse(json, ClassificationStatsResponse.class);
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
