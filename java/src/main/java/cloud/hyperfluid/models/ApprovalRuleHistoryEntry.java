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
 * One applied change of an approval rule.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ApprovalRuleHistoryEntry {
    @JsonProperty("applied_at")
    private OffsetDateTime appliedAt;

    @JsonProperty("approvals")
    private Integer approvals;

    @JsonProperty("approvers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<PersonName>> approvers = JsonField.missing();

    @JsonProperty("from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> from = JsonField.missing();

    @JsonProperty("requester")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PersonName> requester = JsonField.missing();

    @JsonProperty("rule_key")
    private ApprovalRuleKey ruleKey;

    @JsonProperty("to")
    private Integer to;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApprovalRuleHistoryEntry() {}

    private ApprovalRuleHistoryEntry(Builder builder) {
        this.appliedAt = builder.appliedAt;
        this.approvals = builder.approvals;
        this.approvers = builder.approvers.map(Utils::copyList);
        this.from = builder.from;
        this.requester = builder.requester;
        this.ruleKey = builder.ruleKey;
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApprovalRuleHistoryEntry}.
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
        builder.appliedAt = appliedAt;
        builder.approvals = approvals;
        builder.approvers = approvers.map(Utils::mutableList);
        builder.from = from;
        builder.requester = requester;
        builder.ruleKey = ruleKey;
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code applied_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime appliedAt() {
        return Utils.required(appliedAt, "applied_at");
    }

    /**
     * Approvals the change carried.
     *
     * @return the value, never null
     */
    public Integer approvals() {
        return Utils.required(approvals, "approvals");
    }

    /**
     * Who approved; same rule.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<PersonName>> approvers() {
        return approvers.asOptional();
    }

    /**
     * The count before; absent when it was not recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> from() {
        return from.asOptional();
    }

    /**
     * The {@code requester} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PersonName> requester() {
        return requester.asOptional();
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
     * The {@code to} property.
     *
     * @return the value, never null
     */
    public Integer to() {
        return Utils.required(to, "to");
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
        ApprovalRuleHistoryEntry that = (ApprovalRuleHistoryEntry) o;
        return Objects.equals(appliedAt, that.appliedAt)
                && Objects.equals(approvals, that.approvals)
                && Objects.equals(approvers, that.approvers)
                && Objects.equals(from, that.from)
                && Objects.equals(requester, that.requester)
                && Objects.equals(ruleKey, that.ruleKey)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliedAt,
                approvals,
                approvers,
                from,
                requester,
                ruleKey,
                to,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ApprovalRuleHistoryEntry{"
                + "appliedAt="
                + appliedAt
                + ", approvals="
                + approvals
                + ", approvers="
                + approvers
                + ", from="
                + from
                + ", requester="
                + requester
                + ", ruleKey="
                + ruleKey
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApprovalRuleHistoryEntry}. */
    public static final class Builder {
        private OffsetDateTime appliedAt;
        private Integer approvals;
        private JsonField<List<PersonName>> approvers = JsonField.missing();
        private JsonField<Integer> from = JsonField.missing();
        private JsonField<PersonName> requester = JsonField.missing();
        private ApprovalRuleKey ruleKey;
        private Integer to;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code applied_at} property.
         *
         * @param appliedAt the value
         * @return this builder
         */
        public Builder appliedAt(OffsetDateTime appliedAt) {
            this.appliedAt = appliedAt;
            return this;
        }

        /**
         * Approvals the change carried.
         *
         * @param approvals the value
         * @return this builder
         */
        public Builder approvals(Integer approvals) {
            this.approvals = approvals;
            return this;
        }

        /**
         * Who approved; same rule.
         *
         * @param approvers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder approvers(List<PersonName> approvers) {
            this.approvers = JsonField.ofNullable(Utils.mutableList(approvers));
            return this;
        }

        /**
         * Adds an item to {@code approvers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addApproversItem(PersonName item) {
            List<PersonName> items = this.approvers.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.approvers = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The count before; absent when it was not recorded.
         *
         * @param from the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder from(Integer from) {
            this.from = JsonField.ofNullable(from);
            return this;
        }

        /**
         * The {@code requester} property.
         *
         * @param requester the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requester(PersonName requester) {
            this.requester = JsonField.ofNullable(requester);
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
         * The {@code to} property.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(Integer to) {
            this.to = to;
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
         * The {@code ApprovalRuleHistoryEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApprovalRuleHistoryEntry build() {
            Utils.checkRequired(appliedAt, "applied_at");
            Utils.checkRequired(approvals, "approvals");
            Utils.checkRequired(ruleKey, "rule_key");
            Utils.checkRequired(to, "to");
            return new ApprovalRuleHistoryEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApprovalRuleHistoryEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApprovalRuleHistoryEntry fromJson(String json) {
        return Utils.parse(json, ApprovalRuleHistoryEntry.class);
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
