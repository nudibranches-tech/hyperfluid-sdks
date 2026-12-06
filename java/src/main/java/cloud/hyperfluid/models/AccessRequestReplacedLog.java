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
 * The requester replaced an open request with a new one (ADR-0077 cycle 2, B10). The old request is
 * closed <code>cancelled</code>; nothing approved on it carries over. Reasons are free text and are
 * not copied here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestReplacedLog {
    @JsonProperty("approvals_discarded")
    private Integer approvalsDiscarded;

    @JsonProperty("new_summary")
    private String newSummary;

    @JsonProperty("old_summary")
    private String oldSummary;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("replaced_by")
    private UUID replacedBy;

    @JsonProperty("request_id")
    private UUID requestId;

    @JsonProperty("requester_id")
    private UUID requesterId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestReplacedLog() {}

    private AccessRequestReplacedLog(Builder builder) {
        this.approvalsDiscarded = builder.approvalsDiscarded;
        this.newSummary = builder.newSummary;
        this.oldSummary = builder.oldSummary;
        this.organizationId = builder.organizationId;
        this.replacedBy = builder.replacedBy;
        this.requestId = builder.requestId;
        this.requesterId = builder.requesterId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestReplacedLog}.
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
        builder.approvalsDiscarded = approvalsDiscarded;
        builder.newSummary = newSummary;
        builder.oldSummary = oldSummary;
        builder.organizationId = organizationId;
        builder.replacedBy = replacedBy;
        builder.requestId = requestId;
        builder.requesterId = requesterId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Approvals the old request had when it was closed.
     *
     * @return the value, never null
     */
    public Integer approvalsDiscarded() {
        return Utils.required(approvalsDiscarded, "approvals_discarded");
    }

    /**
     * What the new request asks, in one line.
     *
     * @return the value, never null
     */
    public String newSummary() {
        return Utils.required(newSummary, "new_summary");
    }

    /**
     * What the old request asked, in one line.
     *
     * @return the value, never null
     */
    public String oldSummary() {
        return Utils.required(oldSummary, "old_summary");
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
     * The request that took its place.
     *
     * @return the value, never null
     */
    public UUID replacedBy() {
        return Utils.required(replacedBy, "replaced_by");
    }

    /**
     * The request that was closed.
     *
     * @return the value, never null
     */
    public UUID requestId() {
        return Utils.required(requestId, "request_id");
    }

    /**
     * The {@code requester_id} property.
     *
     * @return the value, never null
     */
    public UUID requesterId() {
        return Utils.required(requesterId, "requester_id");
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
        AccessRequestReplacedLog that = (AccessRequestReplacedLog) o;
        return Objects.equals(approvalsDiscarded, that.approvalsDiscarded)
                && Objects.equals(newSummary, that.newSummary)
                && Objects.equals(oldSummary, that.oldSummary)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(replacedBy, that.replacedBy)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(requesterId, that.requesterId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approvalsDiscarded,
                newSummary,
                oldSummary,
                organizationId,
                replacedBy,
                requestId,
                requesterId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestReplacedLog{"
                + "approvalsDiscarded="
                + approvalsDiscarded
                + ", newSummary="
                + newSummary
                + ", oldSummary="
                + oldSummary
                + ", organizationId="
                + organizationId
                + ", replacedBy="
                + replacedBy
                + ", requestId="
                + requestId
                + ", requesterId="
                + requesterId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestReplacedLog}. */
    public static final class Builder {
        private Integer approvalsDiscarded;
        private String newSummary;
        private String oldSummary;
        private UUID organizationId;
        private UUID replacedBy;
        private UUID requestId;
        private UUID requesterId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Approvals the old request had when it was closed.
         *
         * @param approvalsDiscarded the value
         * @return this builder
         */
        public Builder approvalsDiscarded(Integer approvalsDiscarded) {
            this.approvalsDiscarded = approvalsDiscarded;
            return this;
        }

        /**
         * What the new request asks, in one line.
         *
         * @param newSummary the value
         * @return this builder
         */
        public Builder newSummary(String newSummary) {
            this.newSummary = newSummary;
            return this;
        }

        /**
         * What the old request asked, in one line.
         *
         * @param oldSummary the value
         * @return this builder
         */
        public Builder oldSummary(String oldSummary) {
            this.oldSummary = oldSummary;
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
         * The request that took its place.
         *
         * @param replacedBy the value
         * @return this builder
         */
        public Builder replacedBy(UUID replacedBy) {
            this.replacedBy = replacedBy;
            return this;
        }

        /**
         * The request that was closed.
         *
         * @param requestId the value
         * @return this builder
         */
        public Builder requestId(UUID requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * The {@code requester_id} property.
         *
         * @param requesterId the value
         * @return this builder
         */
        public Builder requesterId(UUID requesterId) {
            this.requesterId = requesterId;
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
         * The {@code AccessRequestReplacedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestReplacedLog build() {
            Utils.checkRequired(approvalsDiscarded, "approvals_discarded");
            Utils.checkRequired(newSummary, "new_summary");
            Utils.checkRequired(oldSummary, "old_summary");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(replacedBy, "replaced_by");
            Utils.checkRequired(requestId, "request_id");
            Utils.checkRequired(requesterId, "requester_id");
            return new AccessRequestReplacedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestReplacedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestReplacedLog fromJson(String json) {
        return Utils.parse(json, AccessRequestReplacedLog.class);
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
