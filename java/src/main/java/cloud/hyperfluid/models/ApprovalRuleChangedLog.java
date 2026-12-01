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
import java.util.UUID;

/**
 * An organization's approver count for one rule key changed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ApprovalRuleChangedLog {
    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("previous_required_approvals")
    private Integer previousRequiredApprovals;

    @JsonProperty("request_id")
    private UUID requestId;

    @JsonProperty("required_approvals")
    private Integer requiredApprovals;

    @JsonProperty("rule_key")
    private String ruleKey;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApprovalRuleChangedLog() {}

    private ApprovalRuleChangedLog(Builder builder) {
        this.organizationId = builder.organizationId;
        this.previousRequiredApprovals = builder.previousRequiredApprovals;
        this.requestId = builder.requestId;
        this.requiredApprovals = builder.requiredApprovals;
        this.ruleKey = builder.ruleKey;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApprovalRuleChangedLog}.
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
        builder.organizationId = organizationId;
        builder.previousRequiredApprovals = previousRequiredApprovals;
        builder.requestId = requestId;
        builder.requiredApprovals = requiredApprovals;
        builder.ruleKey = ruleKey;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code previous_required_approvals} property.
     *
     * @return the value, never null
     */
    public Integer previousRequiredApprovals() {
        return Utils.required(previousRequiredApprovals, "previous_required_approvals");
    }

    /**
     * The <code>approval_rule_change</code> request that carried the change.
     *
     * @return the value, never null
     */
    public UUID requestId() {
        return Utils.required(requestId, "request_id");
    }

    /**
     * The {@code required_approvals} property.
     *
     * @return the value, never null
     */
    public Integer requiredApprovals() {
        return Utils.required(requiredApprovals, "required_approvals");
    }

    /**
     * The {@code rule_key} property.
     *
     * @return the value, never null
     */
    public String ruleKey() {
        return Utils.required(ruleKey, "rule_key");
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
        ApprovalRuleChangedLog that = (ApprovalRuleChangedLog) o;
        return Objects.equals(organizationId, that.organizationId)
                && Objects.equals(previousRequiredApprovals, that.previousRequiredApprovals)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(ruleKey, that.ruleKey)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                organizationId,
                previousRequiredApprovals,
                requestId,
                requiredApprovals,
                ruleKey,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ApprovalRuleChangedLog{"
                + "organizationId="
                + organizationId
                + ", previousRequiredApprovals="
                + previousRequiredApprovals
                + ", requestId="
                + requestId
                + ", requiredApprovals="
                + requiredApprovals
                + ", ruleKey="
                + ruleKey
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApprovalRuleChangedLog}. */
    public static final class Builder {
        private UUID organizationId;
        private Integer previousRequiredApprovals;
        private UUID requestId;
        private Integer requiredApprovals;
        private String ruleKey;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code previous_required_approvals} property.
         *
         * @param previousRequiredApprovals the value
         * @return this builder
         */
        public Builder previousRequiredApprovals(Integer previousRequiredApprovals) {
            this.previousRequiredApprovals = previousRequiredApprovals;
            return this;
        }

        /**
         * The <code>approval_rule_change</code> request that carried the change.
         *
         * @param requestId the value
         * @return this builder
         */
        public Builder requestId(UUID requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * The {@code required_approvals} property.
         *
         * @param requiredApprovals the value
         * @return this builder
         */
        public Builder requiredApprovals(Integer requiredApprovals) {
            this.requiredApprovals = requiredApprovals;
            return this;
        }

        /**
         * The {@code rule_key} property.
         *
         * @param ruleKey the value
         * @return this builder
         */
        public Builder ruleKey(String ruleKey) {
            this.ruleKey = ruleKey;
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
         * The {@code ApprovalRuleChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApprovalRuleChangedLog build() {
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(previousRequiredApprovals, "previous_required_approvals");
            Utils.checkRequired(requestId, "request_id");
            Utils.checkRequired(requiredApprovals, "required_approvals");
            Utils.checkRequired(ruleKey, "rule_key");
            return new ApprovalRuleChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApprovalRuleChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApprovalRuleChangedLog fromJson(String json) {
        return Utils.parse(json, ApprovalRuleChangedLog.class);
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
