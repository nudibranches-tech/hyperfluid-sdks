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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RuleMatch {
    @JsonProperty("cvss_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> cvssMax = JsonField.missing();

    @JsonProperty("match_count")
    private Integer matchCount;

    @JsonProperty("sample")
    private List<MatchedFinding> sample;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RuleMatch() {}

    private RuleMatch(Builder builder) {
        this.cvssMax = builder.cvssMax;
        this.matchCount = builder.matchCount;
        this.sample = Utils.copyList(builder.sample);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RuleMatch}.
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
        builder.cvssMax = cvssMax;
        builder.matchCount = matchCount;
        builder.sample = Utils.mutableList(sample);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cvss_max} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> cvssMax() {
        return cvssMax.asOptional();
    }

    /**
     * The {@code match_count} property.
     *
     * @return the value, never null
     */
    public Integer matchCount() {
        return Utils.required(matchCount, "match_count");
    }

    /**
     * The most severe matched findings, highest CVSS first.
     *
     * @return the value, never null
     */
    public List<MatchedFinding> sample() {
        return Utils.required(sample, "sample");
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
        RuleMatch that = (RuleMatch) o;
        return Objects.equals(cvssMax, that.cvssMax)
                && Objects.equals(matchCount, that.matchCount)
                && Objects.equals(sample, that.sample)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cvssMax, matchCount, sample, additionalProperties);
    }

    @Override
    public String toString() {
        return "RuleMatch{"
                + "cvssMax="
                + cvssMax
                + ", matchCount="
                + matchCount
                + ", sample="
                + sample
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RuleMatch}. */
    public static final class Builder {
        private JsonField<Double> cvssMax = JsonField.missing();
        private Integer matchCount;
        private List<MatchedFinding> sample;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cvss_max} property.
         *
         * @param cvssMax the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cvssMax(Double cvssMax) {
            this.cvssMax = JsonField.ofNullable(cvssMax);
            return this;
        }

        /**
         * The {@code match_count} property.
         *
         * @param matchCount the value
         * @return this builder
         */
        public Builder matchCount(Integer matchCount) {
            this.matchCount = matchCount;
            return this;
        }

        /**
         * The most severe matched findings, highest CVSS first.
         *
         * @param sample the value
         * @return this builder
         */
        public Builder sample(List<MatchedFinding> sample) {
            this.sample = Utils.mutableList(sample);
            return this;
        }

        /**
         * Adds an item to {@code sample}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSampleItem(MatchedFinding item) {
            if (this.sample == null) {
                this.sample = new ArrayList<>();
            }
            this.sample.add(item);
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
         * The {@code RuleMatch}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RuleMatch build() {
            Utils.checkRequired(matchCount, "match_count");
            Utils.checkRequired(sample, "sample");
            return new RuleMatch(this);
        }
    }

    /**
     * Parse {@code json} as {@code RuleMatch}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RuleMatch fromJson(String json) {
        return Utils.parse(json, RuleMatch.class);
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
