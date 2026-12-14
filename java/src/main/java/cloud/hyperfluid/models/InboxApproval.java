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
import java.util.UUID;

/**
 * The approval a row asks of the caller: one rule the catalog's rules fire on a version in review
 * (or on a release, for its Production pin), at the version of the rule and on the subject the
 * approval binds to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InboxApproval {
    @JsonProperty("approver")
    private Approver approver;

    @JsonProperty("changes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VersionChanges> changes = JsonField.missing();

    @JsonProperty("condition")
    private YggRuleCondition condition;

    @JsonProperty("items")
    private List<String> items;

    @JsonProperty("others")
    private List<GateItem> others;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("rule_id")
    private UUID ruleId;

    @JsonProperty("rule_version")
    private Integer ruleVersion;

    @JsonProperty("subject_hash")
    private String subjectHash;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InboxApproval() {}

    private InboxApproval(Builder builder) {
        this.approver = builder.approver;
        this.changes = builder.changes;
        this.condition = builder.condition;
        this.items = Utils.copyList(builder.items);
        this.others = Utils.copyList(builder.others);
        this.reason = builder.reason;
        this.ruleId = builder.ruleId;
        this.ruleVersion = builder.ruleVersion;
        this.subjectHash = builder.subjectHash;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InboxApproval}.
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
        builder.approver = approver;
        builder.changes = changes;
        builder.condition = condition;
        builder.items = Utils.mutableList(items);
        builder.others = Utils.mutableList(others);
        builder.reason = reason;
        builder.ruleId = ruleId;
        builder.ruleVersion = ruleVersion;
        builder.subjectHash = subjectHash;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code approver} property.
     *
     * @return the value, never null
     */
    public Approver approver() {
        return Utils.required(approver, "approver");
    }

    /**
     * The {@code changes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VersionChanges> changes() {
        return changes.asOptional();
    }

    /**
     * The {@code condition} property.
     *
     * @return the value, never null
     */
    public YggRuleCondition condition() {
        return Utils.required(condition, "condition");
    }

    /**
     * What the version brings that made the rule fire (the models, the resources...).
     *
     * @return the value, never null
     */
    public List<String> items() {
        return Utils.required(items, "items");
    }

    /**
     * The other approvals the same version needs, given separately, met or not. On an <code>
     * approve_version</code> row, the ones still missing only.
     *
     * @return the value, never null
     */
    public List<GateItem> others() {
        return Utils.required(others, "others");
    }

    /**
     * Why the rule asks, as the organization wrote it.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The {@code rule_id} property.
     *
     * @return the value, never null
     */
    public UUID ruleId() {
        return Utils.required(ruleId, "rule_id");
    }

    /**
     * The {@code rule_version} property.
     *
     * @return the value, never null
     */
    public Integer ruleVersion() {
        return Utils.required(ruleVersion, "rule_version");
    }

    /**
     * What the approval binds to: send it back with the approval or the refusal.
     *
     * @return the value, never null
     */
    public String subjectHash() {
        return Utils.required(subjectHash, "subject_hash");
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
        InboxApproval that = (InboxApproval) o;
        return Objects.equals(approver, that.approver)
                && Objects.equals(changes, that.changes)
                && Objects.equals(condition, that.condition)
                && Objects.equals(items, that.items)
                && Objects.equals(others, that.others)
                && Objects.equals(reason, that.reason)
                && Objects.equals(ruleId, that.ruleId)
                && Objects.equals(ruleVersion, that.ruleVersion)
                && Objects.equals(subjectHash, that.subjectHash)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approver,
                changes,
                condition,
                items,
                others,
                reason,
                ruleId,
                ruleVersion,
                subjectHash,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InboxApproval{"
                + "approver="
                + approver
                + ", changes="
                + changes
                + ", condition="
                + condition
                + ", items="
                + items
                + ", others="
                + others
                + ", reason="
                + reason
                + ", ruleId="
                + ruleId
                + ", ruleVersion="
                + ruleVersion
                + ", subjectHash="
                + subjectHash
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InboxApproval}. */
    public static final class Builder {
        private Approver approver;
        private JsonField<VersionChanges> changes = JsonField.missing();
        private YggRuleCondition condition;
        private List<String> items;
        private List<GateItem> others;
        private String reason;
        private UUID ruleId;
        private Integer ruleVersion;
        private String subjectHash;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code approver} property.
         *
         * @param approver the value
         * @return this builder
         */
        public Builder approver(Approver approver) {
            this.approver = approver;
            return this;
        }

        /**
         * The {@code changes} property.
         *
         * @param changes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder changes(VersionChanges changes) {
            this.changes = JsonField.ofNullable(changes);
            return this;
        }

        /**
         * The {@code condition} property.
         *
         * @param condition the value
         * @return this builder
         */
        public Builder condition(YggRuleCondition condition) {
            this.condition = condition;
            return this;
        }

        /**
         * What the version brings that made the rule fire (the models, the resources...).
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<String> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(String item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * The other approvals the same version needs, given separately, met or not. On an <code>
         * approve_version</code> row, the ones still missing only.
         *
         * @param others the value
         * @return this builder
         */
        public Builder others(List<GateItem> others) {
            this.others = Utils.mutableList(others);
            return this;
        }

        /**
         * Adds an item to {@code others}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOthersItem(GateItem item) {
            if (this.others == null) {
                this.others = new ArrayList<>();
            }
            this.others.add(item);
            return this;
        }

        /**
         * Why the rule asks, as the organization wrote it.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code rule_id} property.
         *
         * @param ruleId the value
         * @return this builder
         */
        public Builder ruleId(UUID ruleId) {
            this.ruleId = ruleId;
            return this;
        }

        /**
         * The {@code rule_version} property.
         *
         * @param ruleVersion the value
         * @return this builder
         */
        public Builder ruleVersion(Integer ruleVersion) {
            this.ruleVersion = ruleVersion;
            return this;
        }

        /**
         * What the approval binds to: send it back with the approval or the refusal.
         *
         * @param subjectHash the value
         * @return this builder
         */
        public Builder subjectHash(String subjectHash) {
            this.subjectHash = subjectHash;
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
         * The {@code InboxApproval}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InboxApproval build() {
            Utils.checkRequired(approver, "approver");
            Utils.checkRequired(condition, "condition");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(others, "others");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(ruleId, "rule_id");
            Utils.checkRequired(ruleVersion, "rule_version");
            Utils.checkRequired(subjectHash, "subject_hash");
            return new InboxApproval(this);
        }
    }

    /**
     * Parse {@code json} as {@code InboxApproval}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InboxApproval fromJson(String json) {
        return Utils.parse(json, InboxApproval.class);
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
