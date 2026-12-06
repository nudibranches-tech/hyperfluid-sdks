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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A member opened a request.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestCreatedLog {
    @JsonProperty("channel")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> channel = JsonField.missing();

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("parent_request_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> parentRequestId = JsonField.missing();

    @JsonProperty("request_id")
    private UUID requestId;

    @JsonProperty("requester_id")
    private UUID requesterId;

    @JsonProperty("required_approvals")
    private Integer requiredApprovals;

    @JsonProperty("rule_key")
    private String ruleKey;

    @JsonProperty("summary")
    private String summary;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestCreatedLog() {}

    private AccessRequestCreatedLog(Builder builder) {
        this.channel = builder.channel;
        this.kind = builder.kind;
        this.organizationId = builder.organizationId;
        this.parentRequestId = builder.parentRequestId;
        this.requestId = builder.requestId;
        this.requesterId = builder.requesterId;
        this.requiredApprovals = builder.requiredApprovals;
        this.ruleKey = builder.ruleKey;
        this.summary = builder.summary;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestCreatedLog}.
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
        builder.channel = channel;
        builder.kind = kind;
        builder.organizationId = organizationId;
        builder.parentRequestId = parentRequestId;
        builder.requestId = requestId;
        builder.requesterId = requesterId;
        builder.requiredApprovals = requiredApprovals;
        builder.ruleKey = ruleKey;
        builder.summary = summary;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How it reached the API: <code>console</code>, <code>cli</code> or <code>link</code>. Absent
     * on an event written before the channel was recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> channel() {
        return channel.asOptional();
    }

    /**
     * <code>permission</code>, <code>approval_rule_change</code>, ...
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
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
     * The request this one extends (a renewal); absent for a first ask.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> parentRequestId() {
        return parentRequestId.asOptional();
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
     * <code>users.id</code> of the requester.
     *
     * @return the value, never null
     */
    public UUID requesterId() {
        return Utils.required(requesterId, "requester_id");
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
     * The approval rule the request resolved at creation.
     *
     * @return the value, never null
     */
    public String ruleKey() {
        return Utils.required(ruleKey, "rule_key");
    }

    /**
     * A one-line description of what is asked, built from the payload.
     *
     * @return the value, never null
     */
    public String summary() {
        return Utils.required(summary, "summary");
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
        AccessRequestCreatedLog that = (AccessRequestCreatedLog) o;
        return Objects.equals(channel, that.channel)
                && Objects.equals(kind, that.kind)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(parentRequestId, that.parentRequestId)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(requesterId, that.requesterId)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(ruleKey, that.ruleKey)
                && Objects.equals(summary, that.summary)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                channel,
                kind,
                organizationId,
                parentRequestId,
                requestId,
                requesterId,
                requiredApprovals,
                ruleKey,
                summary,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestCreatedLog{"
                + "channel="
                + channel
                + ", kind="
                + kind
                + ", organizationId="
                + organizationId
                + ", parentRequestId="
                + parentRequestId
                + ", requestId="
                + requestId
                + ", requesterId="
                + requesterId
                + ", requiredApprovals="
                + requiredApprovals
                + ", ruleKey="
                + ruleKey
                + ", summary="
                + summary
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestCreatedLog}. */
    public static final class Builder {
        private JsonField<String> channel = JsonField.missing();
        private String kind;
        private UUID organizationId;
        private JsonField<UUID> parentRequestId = JsonField.missing();
        private UUID requestId;
        private UUID requesterId;
        private Integer requiredApprovals;
        private String ruleKey;
        private String summary;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How it reached the API: <code>console</code>, <code>cli</code> or <code>link</code>.
         * Absent on an event written before the channel was recorded.
         *
         * @param channel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder channel(String channel) {
            this.channel = JsonField.ofNullable(channel);
            return this;
        }

        /**
         * <code>permission</code>, <code>approval_rule_change</code>, ...
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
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
         * The request this one extends (a renewal); absent for a first ask.
         *
         * @param parentRequestId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parentRequestId(UUID parentRequestId) {
            this.parentRequestId = JsonField.ofNullable(parentRequestId);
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
         * <code>users.id</code> of the requester.
         *
         * @param requesterId the value
         * @return this builder
         */
        public Builder requesterId(UUID requesterId) {
            this.requesterId = requesterId;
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
         * The approval rule the request resolved at creation.
         *
         * @param ruleKey the value
         * @return this builder
         */
        public Builder ruleKey(String ruleKey) {
            this.ruleKey = ruleKey;
            return this;
        }

        /**
         * A one-line description of what is asked, built from the payload.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = summary;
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
         * The {@code AccessRequestCreatedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestCreatedLog build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(requestId, "request_id");
            Utils.checkRequired(requesterId, "requester_id");
            Utils.checkRequired(requiredApprovals, "required_approvals");
            Utils.checkRequired(ruleKey, "rule_key");
            Utils.checkRequired(summary, "summary");
            return new AccessRequestCreatedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestCreatedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestCreatedLog fromJson(String json) {
        return Utils.parse(json, AccessRequestCreatedLog.class);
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
