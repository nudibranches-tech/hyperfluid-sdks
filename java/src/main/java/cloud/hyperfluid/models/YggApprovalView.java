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
import java.util.UUID;

/**
 * A rule approval given on a Change (slice S7): the rule at its version, on the version's subject.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class YggApprovalView {
    @JsonProperty("approved_at")
    private OffsetDateTime approvedAt;

    @JsonProperty("approver_id")
    private UUID approverId;

    @JsonProperty("approver_name")
    private String approverName;

    @JsonProperty("counts")
    private Boolean counts;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("rule_id")
    private UUID ruleId;

    @JsonProperty("rule_version")
    private Integer ruleVersion;

    @JsonProperty("subject_hash")
    private String subjectHash;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private YggApprovalView() {}

    private YggApprovalView(Builder builder) {
        this.approvedAt = builder.approvedAt;
        this.approverId = builder.approverId;
        this.approverName = builder.approverName;
        this.counts = builder.counts;
        this.reason = builder.reason;
        this.ruleId = builder.ruleId;
        this.ruleVersion = builder.ruleVersion;
        this.subjectHash = builder.subjectHash;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code YggApprovalView}.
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
        builder.approvedAt = approvedAt;
        builder.approverId = approverId;
        builder.approverName = approverName;
        builder.counts = counts;
        builder.reason = reason;
        builder.ruleId = ruleId;
        builder.ruleVersion = ruleVersion;
        builder.subjectHash = subjectHash;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code approved_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime approvedAt() {
        return Utils.required(approvedAt, "approved_at");
    }

    /**
     * The {@code approver_id} property.
     *
     * @return the value, never null
     */
    public UUID approverId() {
        return Utils.required(approverId, "approver_id");
    }

    /**
     * The {@code approver_name} property.
     *
     * @return the value, never null
     */
    public String approverName() {
        return Utils.required(approverName, "approver_name");
    }

    /**
     * The rule is still at that version, the subject is the version's current one, and the approver
     * is still who the rule names; otherwise the approval is void.
     *
     * @return the value, never null
     */
    public Boolean counts() {
        return Utils.required(counts, "counts");
    }

    /**
     * Why the rule asks, while the Change still needs it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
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
     * The {@code subject_hash} property.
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
        YggApprovalView that = (YggApprovalView) o;
        return Objects.equals(approvedAt, that.approvedAt)
                && Objects.equals(approverId, that.approverId)
                && Objects.equals(approverName, that.approverName)
                && Objects.equals(counts, that.counts)
                && Objects.equals(reason, that.reason)
                && Objects.equals(ruleId, that.ruleId)
                && Objects.equals(ruleVersion, that.ruleVersion)
                && Objects.equals(subjectHash, that.subjectHash)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approvedAt,
                approverId,
                approverName,
                counts,
                reason,
                ruleId,
                ruleVersion,
                subjectHash,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "YggApprovalView{"
                + "approvedAt="
                + approvedAt
                + ", approverId="
                + approverId
                + ", approverName="
                + approverName
                + ", counts="
                + counts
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

    /** Builds {@link YggApprovalView}. */
    public static final class Builder {
        private OffsetDateTime approvedAt;
        private UUID approverId;
        private String approverName;
        private Boolean counts;
        private JsonField<String> reason = JsonField.missing();
        private UUID ruleId;
        private Integer ruleVersion;
        private String subjectHash;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code approved_at} property.
         *
         * @param approvedAt the value
         * @return this builder
         */
        public Builder approvedAt(OffsetDateTime approvedAt) {
            this.approvedAt = approvedAt;
            return this;
        }

        /**
         * The {@code approver_id} property.
         *
         * @param approverId the value
         * @return this builder
         */
        public Builder approverId(UUID approverId) {
            this.approverId = approverId;
            return this;
        }

        /**
         * The {@code approver_name} property.
         *
         * @param approverName the value
         * @return this builder
         */
        public Builder approverName(String approverName) {
            this.approverName = approverName;
            return this;
        }

        /**
         * The rule is still at that version, the subject is the version's current one, and the
         * approver is still who the rule names; otherwise the approval is void.
         *
         * @param counts the value
         * @return this builder
         */
        public Builder counts(Boolean counts) {
            this.counts = counts;
            return this;
        }

        /**
         * Why the rule asks, while the Change still needs it.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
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
         * The {@code subject_hash} property.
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
         * The {@code YggApprovalView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public YggApprovalView build() {
            Utils.checkRequired(approvedAt, "approved_at");
            Utils.checkRequired(approverId, "approver_id");
            Utils.checkRequired(approverName, "approver_name");
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(ruleId, "rule_id");
            Utils.checkRequired(ruleVersion, "rule_version");
            Utils.checkRequired(subjectHash, "subject_hash");
            return new YggApprovalView(this);
        }
    }

    /**
     * Parse {@code json} as {@code YggApprovalView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static YggApprovalView fromJson(String json) {
        return Utils.parse(json, YggApprovalView.class);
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
