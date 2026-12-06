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
public final class RuleSummary {
    @JsonProperty("other_eligible")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> otherEligible = JsonField.missing();

    @JsonProperty("platform_floor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> platformFloor = JsonField.missing();

    @JsonProperty("required_now")
    private Integer requiredNow;

    @JsonProperty("rule_key")
    private ApprovalRuleKey ruleKey;

    @JsonProperty("sensitive_reasons")
    private List<RiskTag> sensitiveReasons;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RuleSummary() {}

    private RuleSummary(Builder builder) {
        this.otherEligible = builder.otherEligible;
        this.platformFloor = builder.platformFloor;
        this.requiredNow = builder.requiredNow;
        this.ruleKey = builder.ruleKey;
        this.sensitiveReasons = Utils.copyList(builder.sensitiveReasons);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RuleSummary}.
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
        builder.otherEligible = otherEligible;
        builder.platformFloor = platformFloor;
        builder.requiredNow = requiredNow;
        builder.ruleKey = ruleKey;
        builder.sensitiveReasons = Utils.mutableList(sensitiveReasons);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Members other than the viewer, and than the requester, who could also decide: 0, 1, 2, or 3
     * for "3 or more". Absent for a requester who cannot read the environment.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> otherEligible() {
        return otherEligible.asOptional();
    }

    /**
     * The platform's floor for the rule, when it has one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> platformFloor() {
        return platformFloor.asOptional();
    }

    /**
     * Approvers needed today: the stricter of the count taken when the request was opened and the
     * organization's rule now.
     *
     * @return the value, never null
     */
    public Integer requiredNow() {
        return Utils.required(requiredNow, "required_now");
    }

    /**
     * The {@code rule_key} property.
     *
     * @return the value, never null
     */
    public ApprovalRuleKey ruleKey() {
        return Utils.required(ruleKey, "rule_key");
    }

    /**
     * Why the request counts as sensitive.
     *
     * @return the value, never null
     */
    public List<RiskTag> sensitiveReasons() {
        return Utils.required(sensitiveReasons, "sensitive_reasons");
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
        RuleSummary that = (RuleSummary) o;
        return Objects.equals(otherEligible, that.otherEligible)
                && Objects.equals(platformFloor, that.platformFloor)
                && Objects.equals(requiredNow, that.requiredNow)
                && Objects.equals(ruleKey, that.ruleKey)
                && Objects.equals(sensitiveReasons, that.sensitiveReasons)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                otherEligible,
                platformFloor,
                requiredNow,
                ruleKey,
                sensitiveReasons,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RuleSummary{"
                + "otherEligible="
                + otherEligible
                + ", platformFloor="
                + platformFloor
                + ", requiredNow="
                + requiredNow
                + ", ruleKey="
                + ruleKey
                + ", sensitiveReasons="
                + sensitiveReasons
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RuleSummary}. */
    public static final class Builder {
        private JsonField<Integer> otherEligible = JsonField.missing();
        private JsonField<Integer> platformFloor = JsonField.missing();
        private Integer requiredNow;
        private ApprovalRuleKey ruleKey;
        private List<RiskTag> sensitiveReasons;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Members other than the viewer, and than the requester, who could also decide: 0, 1, 2, or
         * 3 for "3 or more". Absent for a requester who cannot read the environment.
         *
         * @param otherEligible the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder otherEligible(Integer otherEligible) {
            this.otherEligible = JsonField.ofNullable(otherEligible);
            return this;
        }

        /**
         * The platform's floor for the rule, when it has one.
         *
         * @param platformFloor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platformFloor(Integer platformFloor) {
            this.platformFloor = JsonField.ofNullable(platformFloor);
            return this;
        }

        /**
         * Approvers needed today: the stricter of the count taken when the request was opened and
         * the organization's rule now.
         *
         * @param requiredNow the value
         * @return this builder
         */
        public Builder requiredNow(Integer requiredNow) {
            this.requiredNow = requiredNow;
            return this;
        }

        /**
         * The {@code rule_key} property.
         *
         * @param ruleKey the value
         * @return this builder
         */
        public Builder ruleKey(ApprovalRuleKey ruleKey) {
            this.ruleKey = ruleKey;
            return this;
        }

        /**
         * Why the request counts as sensitive.
         *
         * @param sensitiveReasons the value
         * @return this builder
         */
        public Builder sensitiveReasons(List<RiskTag> sensitiveReasons) {
            this.sensitiveReasons = Utils.mutableList(sensitiveReasons);
            return this;
        }

        /**
         * Adds an item to {@code sensitive_reasons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSensitiveReasonsItem(RiskTag item) {
            if (this.sensitiveReasons == null) {
                this.sensitiveReasons = new ArrayList<>();
            }
            this.sensitiveReasons.add(item);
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
         * The {@code RuleSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RuleSummary build() {
            Utils.checkRequired(requiredNow, "required_now");
            Utils.checkRequired(ruleKey, "rule_key");
            Utils.checkRequired(sensitiveReasons, "sensitive_reasons");
            return new RuleSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code RuleSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RuleSummary fromJson(String json) {
        return Utils.parse(json, RuleSummary.class);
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
