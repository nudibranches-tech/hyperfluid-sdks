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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Response for AI classification result.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiClassificationResultResponse {
    @JsonProperty("compliance_tags")
    private List<String> complianceTags;

    @JsonProperty("confidence")
    private Float confidence;

    @JsonProperty("reasoning")
    private String reasoning;

    @JsonProperty("sensitivity")
    private SensitivityLevel sensitivity;

    @JsonProperty("table_fqdn")
    private String tableFqdn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiClassificationResultResponse() {}

    private AiClassificationResultResponse(Builder builder) {
        this.complianceTags = Utils.copyList(builder.complianceTags);
        this.confidence = builder.confidence;
        this.reasoning = builder.reasoning;
        this.sensitivity = builder.sensitivity;
        this.tableFqdn = builder.tableFqdn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiClassificationResultResponse}.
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
        builder.complianceTags = Utils.mutableList(complianceTags);
        builder.confidence = confidence;
        builder.reasoning = reasoning;
        builder.sensitivity = sensitivity;
        builder.tableFqdn = tableFqdn;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code compliance_tags} property.
     *
     * @return the value, never null
     */
    public List<String> complianceTags() {
        return Utils.required(complianceTags, "compliance_tags");
    }

    /**
     * The {@code confidence} property.
     *
     * @return the value, never null
     */
    public Float confidence() {
        return Utils.required(confidence, "confidence");
    }

    /**
     * The {@code reasoning} property.
     *
     * @return the value, never null
     */
    public String reasoning() {
        return Utils.required(reasoning, "reasoning");
    }

    /**
     * The {@code sensitivity} property.
     *
     * @return the value, never null
     */
    public SensitivityLevel sensitivity() {
        return Utils.required(sensitivity, "sensitivity");
    }

    /**
     * The {@code table_fqdn} property.
     *
     * @return the value, never null
     */
    public String tableFqdn() {
        return Utils.required(tableFqdn, "table_fqdn");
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
        AiClassificationResultResponse that = (AiClassificationResultResponse) o;
        return Objects.equals(complianceTags, that.complianceTags)
                && Objects.equals(confidence, that.confidence)
                && Objects.equals(reasoning, that.reasoning)
                && Objects.equals(sensitivity, that.sensitivity)
                && Objects.equals(tableFqdn, that.tableFqdn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                complianceTags,
                confidence,
                reasoning,
                sensitivity,
                tableFqdn,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiClassificationResultResponse{"
                + "complianceTags="
                + complianceTags
                + ", confidence="
                + confidence
                + ", reasoning="
                + reasoning
                + ", sensitivity="
                + sensitivity
                + ", tableFqdn="
                + tableFqdn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiClassificationResultResponse}. */
    public static final class Builder {
        private List<String> complianceTags;
        private Float confidence;
        private String reasoning;
        private SensitivityLevel sensitivity;
        private String tableFqdn;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code compliance_tags} property.
         *
         * @param complianceTags the value
         * @return this builder
         */
        public Builder complianceTags(List<String> complianceTags) {
            this.complianceTags = Utils.mutableList(complianceTags);
            return this;
        }

        /**
         * Adds an item to {@code compliance_tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addComplianceTagsItem(String item) {
            if (this.complianceTags == null) {
                this.complianceTags = new ArrayList<>();
            }
            this.complianceTags.add(item);
            return this;
        }

        /**
         * The {@code confidence} property.
         *
         * @param confidence the value
         * @return this builder
         */
        public Builder confidence(Float confidence) {
            this.confidence = confidence;
            return this;
        }

        /**
         * The {@code reasoning} property.
         *
         * @param reasoning the value
         * @return this builder
         */
        public Builder reasoning(String reasoning) {
            this.reasoning = reasoning;
            return this;
        }

        /**
         * The {@code sensitivity} property.
         *
         * @param sensitivity the value
         * @return this builder
         */
        public Builder sensitivity(SensitivityLevel sensitivity) {
            this.sensitivity = sensitivity;
            return this;
        }

        /**
         * The {@code table_fqdn} property.
         *
         * @param tableFqdn the value
         * @return this builder
         */
        public Builder tableFqdn(String tableFqdn) {
            this.tableFqdn = tableFqdn;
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
         * The {@code AiClassificationResultResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiClassificationResultResponse build() {
            Utils.checkRequired(complianceTags, "compliance_tags");
            Utils.checkRequired(confidence, "confidence");
            Utils.checkRequired(reasoning, "reasoning");
            Utils.checkRequired(sensitivity, "sensitivity");
            Utils.checkRequired(tableFqdn, "table_fqdn");
            return new AiClassificationResultResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiClassificationResultResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiClassificationResultResponse fromJson(String json) {
        return Utils.parse(json, AiClassificationResultResponse.class);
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
