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
 * A security decision log entry for the audit log system.
 *
 * <p>This is the data payload stored in the <code>event</code> JSONB column of the <code>audit_logs
 * </code> table.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SecurityDecisionLog {
    @JsonProperty("client_ip")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientIp = JsonField.missing();

    @JsonProperty("data_dock_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> dataDockId = JsonField.missing();

    @JsonProperty("decision")
    private SecurityDecision decision;

    @JsonProperty("decision_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> decisionReason = JsonField.missing();

    @JsonProperty("evaluated_restrictions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<RestrictionEvaluationResult>> evaluatedRestrictions =
            JsonField.missing();

    @JsonProperty("evaluated_switches")
    private Map<String, Object> evaluatedSwitches;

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
    private SecurityResourceType resourceType;

    @JsonProperty("user_agent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userAgent = JsonField.missing();

    @JsonProperty("user_context")
    private Map<String, Object> userContext;

    @JsonProperty("user_id")
    private String userId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SecurityDecisionLog() {}

    private SecurityDecisionLog(Builder builder) {
        this.clientIp = builder.clientIp;
        this.dataDockId = builder.dataDockId;
        this.decision = builder.decision;
        this.decisionReason = builder.decisionReason;
        this.evaluatedRestrictions = builder.evaluatedRestrictions.map(Utils::copyList);
        this.evaluatedSwitches = Utils.copyMap(builder.evaluatedSwitches);
        this.operation = builder.operation;
        this.queryHash = builder.queryHash;
        this.requestId = builder.requestId;
        this.resourcePath = builder.resourcePath;
        this.resourceType = builder.resourceType;
        this.userAgent = builder.userAgent;
        this.userContext = Utils.copyMap(builder.userContext);
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SecurityDecisionLog}.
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
        builder.evaluatedRestrictions = evaluatedRestrictions.map(Utils::mutableList);
        builder.evaluatedSwitches = Utils.mutableMap(evaluatedSwitches);
        builder.operation = operation;
        builder.queryHash = queryHash;
        builder.requestId = requestId;
        builder.resourcePath = resourcePath;
        builder.resourceType = resourceType;
        builder.userAgent = userAgent;
        builder.userContext = Utils.mutableMap(userContext);
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Client IP address.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientIp() {
        return clientIp.asOptional();
    }

    /**
     * Data dock being accessed.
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
    public SecurityDecision decision() {
        return Utils.required(decision, "decision");
    }

    /**
     * Human-readable reason for the decision (especially for denials).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> decisionReason() {
        return decisionReason.asOptional();
    }

    /**
     * Contextual restrictions that were evaluated.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<RestrictionEvaluationResult>> evaluatedRestrictions() {
        return evaluatedRestrictions.asOptional();
    }

    /**
     * Security switches state at decision time.
     *
     * @return the value, never null
     */
    public Map<String, Object> evaluatedSwitches() {
        return Utils.required(evaluatedSwitches, "evaluated_switches");
    }

    /**
     * Operation being performed (e.g., "SelectFromColumns", "InsertIntoTable").
     *
     * @return the value, never null
     */
    public String operation() {
        return Utils.required(operation, "operation");
    }

    /**
     * SHA256 hash of the query for grouping similar queries.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> queryHash() {
        return queryHash.asOptional();
    }

    /**
     * Correlation ID for distributed tracing.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> requestId() {
        return requestId.asOptional();
    }

    /**
     * Full path to the resource (e.g., "catalog.schema.table.column").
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
    public SecurityResourceType resourceType() {
        return Utils.required(resourceType, "resource_type");
    }

    /**
     * User agent string.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> userAgent() {
        return userAgent.asOptional();
    }

    /**
     * Snapshot of user context at decision time (attributes, clearance, etc.).
     *
     * @return the value, never null
     */
    public Map<String, Object> userContext() {
        return Utils.required(userContext, "user_context");
    }

    /**
     * User identifier (email or OAuth ID).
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
        SecurityDecisionLog that = (SecurityDecisionLog) o;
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
        return "SecurityDecisionLog{"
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

    /** Builds {@link SecurityDecisionLog}. */
    public static final class Builder {
        private JsonField<String> clientIp = JsonField.missing();
        private JsonField<UUID> dataDockId = JsonField.missing();
        private SecurityDecision decision;
        private JsonField<String> decisionReason = JsonField.missing();
        private JsonField<List<RestrictionEvaluationResult>> evaluatedRestrictions =
                JsonField.missing();
        private Map<String, Object> evaluatedSwitches;
        private String operation;
        private JsonField<String> queryHash = JsonField.missing();
        private JsonField<UUID> requestId = JsonField.missing();
        private String resourcePath;
        private SecurityResourceType resourceType;
        private JsonField<String> userAgent = JsonField.missing();
        private Map<String, Object> userContext;
        private String userId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Client IP address.
         *
         * @param clientIp the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientIp(String clientIp) {
            this.clientIp = JsonField.ofNullable(clientIp);
            return this;
        }

        /**
         * Data dock being accessed.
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
        public Builder decision(SecurityDecision decision) {
            this.decision = decision;
            return this;
        }

        /**
         * Human-readable reason for the decision (especially for denials).
         *
         * @param decisionReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decisionReason(String decisionReason) {
            this.decisionReason = JsonField.ofNullable(decisionReason);
            return this;
        }

        /**
         * Contextual restrictions that were evaluated.
         *
         * @param evaluatedRestrictions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder evaluatedRestrictions(
                List<RestrictionEvaluationResult> evaluatedRestrictions) {
            this.evaluatedRestrictions =
                    JsonField.ofNullable(Utils.mutableList(evaluatedRestrictions));
            return this;
        }

        /**
         * Adds an item to {@code evaluated_restrictions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEvaluatedRestrictionsItem(RestrictionEvaluationResult item) {
            List<RestrictionEvaluationResult> items = this.evaluatedRestrictions.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.evaluatedRestrictions = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Security switches state at decision time.
         *
         * @param evaluatedSwitches the value
         * @return this builder
         */
        public Builder evaluatedSwitches(Map<String, Object> evaluatedSwitches) {
            this.evaluatedSwitches = Utils.mutableMap(evaluatedSwitches);
            return this;
        }

        /**
         * Puts an entry in {@code evaluated_switches}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putEvaluatedSwitchesItem(String key, Object item) {
            if (this.evaluatedSwitches == null) {
                this.evaluatedSwitches = new LinkedHashMap<>();
            }
            this.evaluatedSwitches.put(key, item);
            return this;
        }

        /**
         * Operation being performed (e.g., "SelectFromColumns", "InsertIntoTable").
         *
         * @param operation the value
         * @return this builder
         */
        public Builder operation(String operation) {
            this.operation = operation;
            return this;
        }

        /**
         * SHA256 hash of the query for grouping similar queries.
         *
         * @param queryHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queryHash(String queryHash) {
            this.queryHash = JsonField.ofNullable(queryHash);
            return this;
        }

        /**
         * Correlation ID for distributed tracing.
         *
         * @param requestId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requestId(UUID requestId) {
            this.requestId = JsonField.ofNullable(requestId);
            return this;
        }

        /**
         * Full path to the resource (e.g., "catalog.schema.table.column").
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
        public Builder resourceType(SecurityResourceType resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * User agent string.
         *
         * @param userAgent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userAgent(String userAgent) {
            this.userAgent = JsonField.ofNullable(userAgent);
            return this;
        }

        /**
         * Snapshot of user context at decision time (attributes, clearance, etc.).
         *
         * @param userContext the value
         * @return this builder
         */
        public Builder userContext(Map<String, Object> userContext) {
            this.userContext = Utils.mutableMap(userContext);
            return this;
        }

        /**
         * Puts an entry in {@code user_context}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putUserContextItem(String key, Object item) {
            if (this.userContext == null) {
                this.userContext = new LinkedHashMap<>();
            }
            this.userContext.put(key, item);
            return this;
        }

        /**
         * User identifier (email or OAuth ID).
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
         * The {@code SecurityDecisionLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SecurityDecisionLog build() {
            Utils.checkRequired(decision, "decision");
            Utils.checkRequired(evaluatedSwitches, "evaluated_switches");
            Utils.checkRequired(operation, "operation");
            Utils.checkRequired(resourcePath, "resource_path");
            Utils.checkRequired(resourceType, "resource_type");
            Utils.checkRequired(userContext, "user_context");
            Utils.checkRequired(userId, "user_id");
            return new SecurityDecisionLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code SecurityDecisionLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SecurityDecisionLog fromJson(String json) {
        return Utils.parse(json, SecurityDecisionLog.class);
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
