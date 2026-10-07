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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SecurityDecisionLogResponse {
    @JsonProperty("client_ip")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientIp = JsonField.missing();

    @JsonProperty("data_dock_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> dataDockId = JsonField.missing();

    @JsonProperty("decision")
    private String decision;

    @JsonProperty("decision_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> decisionReason = JsonField.missing();

    @JsonProperty("evaluated_restrictions")
    private Object evaluatedRestrictions;

    @JsonProperty("evaluated_switches")
    private Object evaluatedSwitches;

    @JsonProperty("operation")
    private String operation;

    @JsonProperty("query_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> queryHash = JsonField.missing();

    @JsonProperty("request_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> requestId = JsonField.missing();

    @JsonProperty("resource_path")
    private String resourcePath;

    @JsonProperty("resource_type")
    private String resourceType;

    @JsonProperty("user_agent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userAgent = JsonField.missing();

    @JsonProperty("user_context")
    private Object userContext;

    @JsonProperty("user_id")
    private String userId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SecurityDecisionLogResponse() {}

    private SecurityDecisionLogResponse(Builder builder) {
        this.clientIp = builder.clientIp;
        this.dataDockId = builder.dataDockId;
        this.decision = builder.decision;
        this.decisionReason = builder.decisionReason;
        this.evaluatedRestrictions = builder.evaluatedRestrictions;
        this.evaluatedSwitches = builder.evaluatedSwitches;
        this.operation = builder.operation;
        this.queryHash = builder.queryHash;
        this.requestId = builder.requestId;
        this.resourcePath = builder.resourcePath;
        this.resourceType = builder.resourceType;
        this.userAgent = builder.userAgent;
        this.userContext = builder.userContext;
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SecurityDecisionLogResponse}.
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
        builder.clientIp = clientIp;
        builder.dataDockId = dataDockId;
        builder.decision = decision;
        builder.decisionReason = decisionReason;
        builder.evaluatedRestrictions = evaluatedRestrictions;
        builder.evaluatedSwitches = evaluatedSwitches;
        builder.operation = operation;
        builder.queryHash = queryHash;
        builder.requestId = requestId;
        builder.resourcePath = resourcePath;
        builder.resourceType = resourceType;
        builder.userAgent = userAgent;
        builder.userContext = userContext;
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code client_ip} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientIp() {
        return clientIp.asOptional();
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> dataDockId() {
        return dataDockId.asOptional();
    }

    /**
     * The {@code decision} property.
     *
     * @return the value, never null
     */
    public String decision() {
        return Utils.required(decision, "decision");
    }

    /**
     * The {@code decision_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> decisionReason() {
        return decisionReason.asOptional();
    }

    /**
     * The {@code evaluated_restrictions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> evaluatedRestrictions() {
        return Optional.ofNullable(evaluatedRestrictions);
    }

    /**
     * The {@code evaluated_switches} property.
     *
     * @return the value, never null
     */
    public Object evaluatedSwitches() {
        return Utils.required(evaluatedSwitches, "evaluated_switches");
    }

    /**
     * The {@code operation} property.
     *
     * @return the value, never null
     */
    public String operation() {
        return Utils.required(operation, "operation");
    }

    /**
     * The {@code query_hash} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> queryHash() {
        return queryHash.asOptional();
    }

    /**
     * The {@code request_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> requestId() {
        return requestId.asOptional();
    }

    /**
     * The {@code resource_path} property.
     *
     * @return the value, never null
     */
    public String resourcePath() {
        return Utils.required(resourcePath, "resource_path");
    }

    /**
     * The {@code resource_type} property.
     *
     * @return the value, never null
     */
    public String resourceType() {
        return Utils.required(resourceType, "resource_type");
    }

    /**
     * The {@code user_agent} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> userAgent() {
        return userAgent.asOptional();
    }

    /**
     * The {@code user_context} property.
     *
     * @return the value, never null
     */
    public Object userContext() {
        return Utils.required(userContext, "user_context");
    }

    /**
     * The {@code user_id} property.
     *
     * @return the value, never null
     */
    public String userId() {
        return Utils.required(userId, "user_id");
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
        SecurityDecisionLogResponse that = (SecurityDecisionLogResponse) o;
        return Objects.equals(clientIp, that.clientIp)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(decision, that.decision)
                && Objects.equals(decisionReason, that.decisionReason)
                && Objects.equals(evaluatedRestrictions, that.evaluatedRestrictions)
                && Objects.equals(evaluatedSwitches, that.evaluatedSwitches)
                && Objects.equals(operation, that.operation)
                && Objects.equals(queryHash, that.queryHash)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(resourcePath, that.resourcePath)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(userAgent, that.userAgent)
                && Objects.equals(userContext, that.userContext)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientIp,
                dataDockId,
                decision,
                decisionReason,
                evaluatedRestrictions,
                evaluatedSwitches,
                operation,
                queryHash,
                requestId,
                resourcePath,
                resourceType,
                userAgent,
                userContext,
                userId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SecurityDecisionLogResponse{"
                + "clientIp="
                + clientIp
                + ", dataDockId="
                + dataDockId
                + ", decision="
                + decision
                + ", decisionReason="
                + decisionReason
                + ", evaluatedRestrictions="
                + evaluatedRestrictions
                + ", evaluatedSwitches="
                + evaluatedSwitches
                + ", operation="
                + operation
                + ", queryHash="
                + queryHash
                + ", requestId="
                + requestId
                + ", resourcePath="
                + resourcePath
                + ", resourceType="
                + resourceType
                + ", userAgent="
                + userAgent
                + ", userContext="
                + userContext
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SecurityDecisionLogResponse}. */
    public static final class Builder {
        private JsonField<String> clientIp = JsonField.missing();
        private JsonField<UUID> dataDockId = JsonField.missing();
        private String decision;
        private JsonField<String> decisionReason = JsonField.missing();
        private Object evaluatedRestrictions;
        private Object evaluatedSwitches;
        private String operation;
        private JsonField<String> queryHash = JsonField.missing();
        private JsonField<UUID> requestId = JsonField.missing();
        private String resourcePath;
        private String resourceType;
        private JsonField<String> userAgent = JsonField.missing();
        private Object userContext;
        private String userId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code client_ip} property.
         *
         * @param clientIp the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientIp(String clientIp) {
            this.clientIp = JsonField.ofNullable(clientIp);
            return this;
        }

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = JsonField.ofNullable(dataDockId);
            return this;
        }

        /**
         * The {@code decision} property.
         *
         * @param decision the value
         * @return this builder
         */
        public Builder decision(String decision) {
            this.decision = decision;
            return this;
        }

        /**
         * The {@code decision_reason} property.
         *
         * @param decisionReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decisionReason(String decisionReason) {
            this.decisionReason = JsonField.ofNullable(decisionReason);
            return this;
        }

        /**
         * The {@code evaluated_restrictions} property.
         *
         * @param evaluatedRestrictions the value
         * @return this builder
         */
        public Builder evaluatedRestrictions(Object evaluatedRestrictions) {
            this.evaluatedRestrictions = evaluatedRestrictions;
            return this;
        }

        /**
         * The {@code evaluated_switches} property.
         *
         * @param evaluatedSwitches the value
         * @return this builder
         */
        public Builder evaluatedSwitches(Object evaluatedSwitches) {
            this.evaluatedSwitches = evaluatedSwitches;
            return this;
        }

        /**
         * The {@code operation} property.
         *
         * @param operation the value
         * @return this builder
         */
        public Builder operation(String operation) {
            this.operation = operation;
            return this;
        }

        /**
         * The {@code query_hash} property.
         *
         * @param queryHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queryHash(String queryHash) {
            this.queryHash = JsonField.ofNullable(queryHash);
            return this;
        }

        /**
         * The {@code request_id} property.
         *
         * @param requestId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requestId(UUID requestId) {
            this.requestId = JsonField.ofNullable(requestId);
            return this;
        }

        /**
         * The {@code resource_path} property.
         *
         * @param resourcePath the value
         * @return this builder
         */
        public Builder resourcePath(String resourcePath) {
            this.resourcePath = resourcePath;
            return this;
        }

        /**
         * The {@code resource_type} property.
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * The {@code user_agent} property.
         *
         * @param userAgent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userAgent(String userAgent) {
            this.userAgent = JsonField.ofNullable(userAgent);
            return this;
        }

        /**
         * The {@code user_context} property.
         *
         * @param userContext the value
         * @return this builder
         */
        public Builder userContext(Object userContext) {
            this.userContext = userContext;
            return this;
        }

        /**
         * The {@code user_id} property.
         *
         * @param userId the value
         * @return this builder
         */
        public Builder userId(String userId) {
            this.userId = userId;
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
         * The {@code SecurityDecisionLogResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SecurityDecisionLogResponse build() {
            Utils.checkRequired(decision, "decision");
            Utils.checkRequired(evaluatedSwitches, "evaluated_switches");
            Utils.checkRequired(operation, "operation");
            Utils.checkRequired(resourcePath, "resource_path");
            Utils.checkRequired(resourceType, "resource_type");
            Utils.checkRequired(userContext, "user_context");
            Utils.checkRequired(userId, "user_id");
            return new SecurityDecisionLogResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SecurityDecisionLogResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SecurityDecisionLogResponse fromJson(String json) {
        return Utils.parse(json, SecurityDecisionLogResponse.class);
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
