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
import java.util.UUID;

/**
 * An approver approved a request for less than was asked (ADR-0077 cycle 2, D-C2-3). The value now
 * applied is the narrower one; the approvals given for the wider ask stopped counting and moved to
 * the record of invalidated approvals, and the narrowing approver's is the first for the narrower
 * value. The approver's comment is free text and is not copied here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestNarrowedLog {
    @JsonProperty("approvals")
    private Integer approvals;

    @JsonProperty("asked_summary")
    private String askedSummary;

    @JsonProperty("cleared_approval_ids")
    private List<UUID> clearedApprovalIds;

    @JsonProperty("narrowed_by")
    private UUID narrowedBy;

    @JsonProperty("narrowed_summary")
    private String narrowedSummary;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("request_id")
    private UUID requestId;

    @JsonProperty("required_approvals")
    private Integer requiredApprovals;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestNarrowedLog() {}

    private AccessRequestNarrowedLog(Builder builder) {
        this.approvals = builder.approvals;
        this.askedSummary = builder.askedSummary;
        this.clearedApprovalIds = Utils.copyList(builder.clearedApprovalIds);
        this.narrowedBy = builder.narrowedBy;
        this.narrowedSummary = builder.narrowedSummary;
        this.organizationId = builder.organizationId;
        this.requestId = builder.requestId;
        this.requiredApprovals = builder.requiredApprovals;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestNarrowedLog}.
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
        builder.approvals = approvals;
        builder.askedSummary = askedSummary;
        builder.clearedApprovalIds = Utils.mutableList(clearedApprovalIds);
        builder.narrowedBy = narrowedBy;
        builder.narrowedSummary = narrowedSummary;
        builder.organizationId = organizationId;
        builder.requestId = requestId;
        builder.requiredApprovals = requiredApprovals;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code approvals} property.
     *
     * @return the value, never null
     */
    public Integer approvals() {
        return Utils.required(approvals, "approvals");
    }

    /**
     * What was asked, in one line.
     *
     * @return the value, never null
     */
    public String askedSummary() {
        return Utils.required(askedSummary, "asked_summary");
    }

    /**
     * Ids of the approvals that stopped counting.
     *
     * @return the value, never null
     */
    public List<UUID> clearedApprovalIds() {
        return Utils.required(clearedApprovalIds, "cleared_approval_ids");
    }

    /**
     * <code>users.id</code> of the approver who narrowed it.
     *
     * @return the value, never null
     */
    public UUID narrowedBy() {
        return Utils.required(narrowedBy, "narrowed_by");
    }

    /**
     * What is applied now, in one line.
     *
     * @return the value, never null
     */
    public String narrowedSummary() {
        return Utils.required(narrowedSummary, "narrowed_summary");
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
     * The {@code request_id} property.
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
        AccessRequestNarrowedLog that = (AccessRequestNarrowedLog) o;
        return Objects.equals(approvals, that.approvals)
                && Objects.equals(askedSummary, that.askedSummary)
                && Objects.equals(clearedApprovalIds, that.clearedApprovalIds)
                && Objects.equals(narrowedBy, that.narrowedBy)
                && Objects.equals(narrowedSummary, that.narrowedSummary)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approvals,
                askedSummary,
                clearedApprovalIds,
                narrowedBy,
                narrowedSummary,
                organizationId,
                requestId,
                requiredApprovals,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestNarrowedLog{"
                + "approvals="
                + approvals
                + ", askedSummary="
                + askedSummary
                + ", clearedApprovalIds="
                + clearedApprovalIds
                + ", narrowedBy="
                + narrowedBy
                + ", narrowedSummary="
                + narrowedSummary
                + ", organizationId="
                + organizationId
                + ", requestId="
                + requestId
                + ", requiredApprovals="
                + requiredApprovals
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestNarrowedLog}. */
    public static final class Builder {
        private Integer approvals;
        private String askedSummary;
        private List<UUID> clearedApprovalIds;
        private UUID narrowedBy;
        private String narrowedSummary;
        private UUID organizationId;
        private UUID requestId;
        private Integer requiredApprovals;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code approvals} property.
         *
         * @param approvals the value
         * @return this builder
         */
        public Builder approvals(Integer approvals) {
            this.approvals = approvals;
            return this;
        }

        /**
         * What was asked, in one line.
         *
         * @param askedSummary the value
         * @return this builder
         */
        public Builder askedSummary(String askedSummary) {
            this.askedSummary = askedSummary;
            return this;
        }

        /**
         * Ids of the approvals that stopped counting.
         *
         * @param clearedApprovalIds the value
         * @return this builder
         */
        public Builder clearedApprovalIds(List<UUID> clearedApprovalIds) {
            this.clearedApprovalIds = Utils.mutableList(clearedApprovalIds);
            return this;
        }

        /**
         * Adds an item to {@code cleared_approval_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addClearedApprovalIdsItem(UUID item) {
            if (this.clearedApprovalIds == null) {
                this.clearedApprovalIds = new ArrayList<>();
            }
            this.clearedApprovalIds.add(item);
            return this;
        }

        /**
         * <code>users.id</code> of the approver who narrowed it.
         *
         * @param narrowedBy the value
         * @return this builder
         */
        public Builder narrowedBy(UUID narrowedBy) {
            this.narrowedBy = narrowedBy;
            return this;
        }

        /**
         * What is applied now, in one line.
         *
         * @param narrowedSummary the value
         * @return this builder
         */
        public Builder narrowedSummary(String narrowedSummary) {
            this.narrowedSummary = narrowedSummary;
            return this;
        }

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
         * The {@code request_id} property.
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
         * The {@code AccessRequestNarrowedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestNarrowedLog build() {
            Utils.checkRequired(approvals, "approvals");
            Utils.checkRequired(askedSummary, "asked_summary");
            Utils.checkRequired(clearedApprovalIds, "cleared_approval_ids");
            Utils.checkRequired(narrowedBy, "narrowed_by");
            Utils.checkRequired(narrowedSummary, "narrowed_summary");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(requestId, "request_id");
            Utils.checkRequired(requiredApprovals, "required_approvals");
            return new AccessRequestNarrowedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestNarrowedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestNarrowedLog fromJson(String json) {
        return Utils.parse(json, AccessRequestNarrowedLog.class);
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
