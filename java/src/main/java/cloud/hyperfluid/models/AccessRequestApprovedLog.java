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
 * One approver approved a request. <code>approvals</code> of <code>required_approvals</code> are
 * in.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestApprovedLog {
    @JsonProperty("approvals")
    private Integer approvals;

    @JsonProperty("approver_id")
    private UUID approverId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("request_id")
    private UUID requestId;

    @JsonProperty("required_approvals")
    private Integer requiredApprovals;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestApprovedLog() {}

    private AccessRequestApprovedLog(Builder builder) {
        this.approvals = builder.approvals;
        this.approverId = builder.approverId;
        this.organizationId = builder.organizationId;
        this.requestId = builder.requestId;
        this.requiredApprovals = builder.requiredApprovals;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestApprovedLog}.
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
        builder.approverId = approverId;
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
     * <code>users.id</code> of the approver.
     *
     * @return the value, never null
     */
    public UUID approverId() {
        return Utils.required(approverId, "approver_id");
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
        AccessRequestApprovedLog that = (AccessRequestApprovedLog) o;
        return Objects.equals(approvals, that.approvals)
                && Objects.equals(approverId, that.approverId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approvals,
                approverId,
                organizationId,
                requestId,
                requiredApprovals,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestApprovedLog{"
                + "approvals="
                + approvals
                + ", approverId="
                + approverId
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

    /** Builds {@link AccessRequestApprovedLog}. */
    public static final class Builder {
        private Integer approvals;
        private UUID approverId;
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
         * <code>users.id</code> of the approver.
         *
         * @param approverId the value
         * @return this builder
         */
        public Builder approverId(UUID approverId) {
            this.approverId = approverId;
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
         * The {@code AccessRequestApprovedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestApprovedLog build() {
            Utils.checkRequired(approvals, "approvals");
            Utils.checkRequired(approverId, "approver_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(requestId, "request_id");
            Utils.checkRequired(requiredApprovals, "required_approvals");
            return new AccessRequestApprovedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestApprovedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestApprovedLog fromJson(String json) {
        return Utils.parse(json, AccessRequestApprovedLog.class);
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
