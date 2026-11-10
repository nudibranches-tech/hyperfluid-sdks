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
import java.util.UUID;

/**
 * One (workload, rule) violation and what was done about it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CveEnforcement {
    @JsonProperty("actions")
    private List<CveAction> actions;

    @JsonProperty("alert_level")
    private AlertLevel alertLevel;

    @JsonProperty("applied_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> appliedAt = JsonField.missing();

    @JsonProperty("attribution")
    private String attribution;

    @JsonProperty("enforce_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> enforceAt = JsonField.missing();

    @JsonProperty("first_seen_at")
    private OffsetDateTime firstSeenAt;

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("last_evaluated_at")
    private OffsetDateTime lastEvaluatedAt;

    @JsonProperty("matched")
    private RuleMatch matched;

    @JsonProperty("mode")
    private PolicyMode mode;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("organization_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> organizationId = JsonField.missing();

    @JsonProperty("quarantine_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> quarantineName = JsonField.missing();

    @JsonProperty("released_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> releasedAt = JsonField.missing();

    @JsonProperty("rule_id")
    private String ruleId;

    @JsonProperty("rule_name")
    private String ruleName;

    @JsonProperty("status")
    private EnforcementStatus status;

    @JsonProperty("status_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> statusMessage = JsonField.missing();

    @JsonProperty("summary")
    private String summary;

    @JsonProperty("workload_kind")
    private String workloadKind;

    @JsonProperty("workload_name")
    private String workloadName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CveEnforcement() {}

    private CveEnforcement(Builder builder) {
        this.actions = Utils.copyList(builder.actions);
        this.alertLevel = builder.alertLevel;
        this.appliedAt = builder.appliedAt;
        this.attribution = builder.attribution;
        this.enforceAt = builder.enforceAt;
        this.firstSeenAt = builder.firstSeenAt;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.lastEvaluatedAt = builder.lastEvaluatedAt;
        this.matched = builder.matched;
        this.mode = builder.mode;
        this.namespace = builder.namespace;
        this.organizationId = builder.organizationId;
        this.quarantineName = builder.quarantineName;
        this.releasedAt = builder.releasedAt;
        this.ruleId = builder.ruleId;
        this.ruleName = builder.ruleName;
        this.status = builder.status;
        this.statusMessage = builder.statusMessage;
        this.summary = builder.summary;
        this.workloadKind = builder.workloadKind;
        this.workloadName = builder.workloadName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CveEnforcement}.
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
        builder.actions = Utils.mutableList(actions);
        builder.alertLevel = alertLevel;
        builder.appliedAt = appliedAt;
        builder.attribution = attribution;
        builder.enforceAt = enforceAt;
        builder.firstSeenAt = firstSeenAt;
        builder.harborId = harborId;
        builder.id = id;
        builder.lastEvaluatedAt = lastEvaluatedAt;
        builder.matched = matched;
        builder.mode = mode;
        builder.namespace = namespace;
        builder.organizationId = organizationId;
        builder.quarantineName = quarantineName;
        builder.releasedAt = releasedAt;
        builder.ruleId = ruleId;
        builder.ruleName = ruleName;
        builder.status = status;
        builder.statusMessage = statusMessage;
        builder.summary = summary;
        builder.workloadKind = workloadKind;
        builder.workloadName = workloadName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code actions} property.
     *
     * @return the value, never null
     */
    public List<CveAction> actions() {
        return Utils.required(actions, "actions");
    }

    /**
     * The {@code alert_level} property.
     *
     * @return the value, never null
     */
    public AlertLevel alertLevel() {
        return Utils.required(alertLevel, "alert_level");
    }

    /**
     * The {@code applied_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> appliedAt() {
        return appliedAt.asOptional();
    }

    /**
     * <code>organization</code> | <code>platform</code> | <code>unattributed</code>.
     *
     * @return the value, never null
     */
    public String attribution() {
        return Utils.required(attribution, "attribution");
    }

    /**
     * The {@code enforce_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> enforceAt() {
        return enforceAt.asOptional();
    }

    /**
     * The {@code first_seen_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime firstSeenAt() {
        return Utils.required(firstSeenAt, "first_seen_at");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code last_evaluated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastEvaluatedAt() {
        return Utils.required(lastEvaluatedAt, "last_evaluated_at");
    }

    /**
     * The {@code matched} property.
     *
     * @return the value, never null
     */
    public RuleMatch matched() {
        return Utils.required(matched, "matched");
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public PolicyMode mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * The {@code namespace} property.
     *
     * @return the value, never null
     */
    public String namespace() {
        return Utils.required(namespace, "namespace");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> organizationId() {
        return organizationId.asOptional();
    }

    /**
     * The {@code quarantine_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> quarantineName() {
        return quarantineName.asOptional();
    }

    /**
     * The {@code released_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> releasedAt() {
        return releasedAt.asOptional();
    }

    /**
     * The {@code rule_id} property.
     *
     * @return the value, never null
     */
    public String ruleId() {
        return Utils.required(ruleId, "rule_id");
    }

    /**
     * The {@code rule_name} property.
     *
     * @return the value, never null
     */
    public String ruleName() {
        return Utils.required(ruleName, "rule_name");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public EnforcementStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code status_message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> statusMessage() {
        return statusMessage.asOptional();
    }

    /**
     * One line: the matched CVEs and the highest score.
     *
     * @return the value, never null
     */
    public String summary() {
        return Utils.required(summary, "summary");
    }

    /**
     * The {@code workload_kind} property.
     *
     * @return the value, never null
     */
    public String workloadKind() {
        return Utils.required(workloadKind, "workload_kind");
    }

    /**
     * The {@code workload_name} property.
     *
     * @return the value, never null
     */
    public String workloadName() {
        return Utils.required(workloadName, "workload_name");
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
        CveEnforcement that = (CveEnforcement) o;
        return Objects.equals(actions, that.actions)
                && Objects.equals(alertLevel, that.alertLevel)
                && Objects.equals(appliedAt, that.appliedAt)
                && Objects.equals(attribution, that.attribution)
                && Objects.equals(enforceAt, that.enforceAt)
                && Objects.equals(firstSeenAt, that.firstSeenAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(lastEvaluatedAt, that.lastEvaluatedAt)
                && Objects.equals(matched, that.matched)
                && Objects.equals(mode, that.mode)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(quarantineName, that.quarantineName)
                && Objects.equals(releasedAt, that.releasedAt)
                && Objects.equals(ruleId, that.ruleId)
                && Objects.equals(ruleName, that.ruleName)
                && Objects.equals(status, that.status)
                && Objects.equals(statusMessage, that.statusMessage)
                && Objects.equals(summary, that.summary)
                && Objects.equals(workloadKind, that.workloadKind)
                && Objects.equals(workloadName, that.workloadName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actions,
                alertLevel,
                appliedAt,
                attribution,
                enforceAt,
                firstSeenAt,
                harborId,
                id,
                lastEvaluatedAt,
                matched,
                mode,
                namespace,
                organizationId,
                quarantineName,
                releasedAt,
                ruleId,
                ruleName,
                status,
                statusMessage,
                summary,
                workloadKind,
                workloadName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CveEnforcement{"
                + "actions="
                + actions
                + ", alertLevel="
                + alertLevel
                + ", appliedAt="
                + appliedAt
                + ", attribution="
                + attribution
                + ", enforceAt="
                + enforceAt
                + ", firstSeenAt="
                + firstSeenAt
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", lastEvaluatedAt="
                + lastEvaluatedAt
                + ", matched="
                + matched
                + ", mode="
                + mode
                + ", namespace="
                + namespace
                + ", organizationId="
                + organizationId
                + ", quarantineName="
                + quarantineName
                + ", releasedAt="
                + releasedAt
                + ", ruleId="
                + ruleId
                + ", ruleName="
                + ruleName
                + ", status="
                + status
                + ", statusMessage="
                + statusMessage
                + ", summary="
                + summary
                + ", workloadKind="
                + workloadKind
                + ", workloadName="
                + workloadName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CveEnforcement}. */
    public static final class Builder {
        private List<CveAction> actions;
        private AlertLevel alertLevel;
        private JsonField<OffsetDateTime> appliedAt = JsonField.missing();
        private String attribution;
        private JsonField<OffsetDateTime> enforceAt = JsonField.missing();
        private OffsetDateTime firstSeenAt;
        private JsonField<UUID> harborId = JsonField.missing();
        private UUID id;
        private OffsetDateTime lastEvaluatedAt;
        private RuleMatch matched;
        private PolicyMode mode;
        private String namespace;
        private JsonField<UUID> organizationId = JsonField.missing();
        private JsonField<String> quarantineName = JsonField.missing();
        private JsonField<OffsetDateTime> releasedAt = JsonField.missing();
        private String ruleId;
        private String ruleName;
        private EnforcementStatus status;
        private JsonField<String> statusMessage = JsonField.missing();
        private String summary;
        private String workloadKind;
        private String workloadName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code actions} property.
         *
         * @param actions the value
         * @return this builder
         */
        public Builder actions(List<CveAction> actions) {
            this.actions = Utils.mutableList(actions);
            return this;
        }

        /**
         * Adds an item to {@code actions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addActionsItem(CveAction item) {
            if (this.actions == null) {
                this.actions = new ArrayList<>();
            }
            this.actions.add(item);
            return this;
        }

        /**
         * The {@code alert_level} property.
         *
         * @param alertLevel the value
         * @return this builder
         */
        public Builder alertLevel(AlertLevel alertLevel) {
            this.alertLevel = alertLevel;
            return this;
        }

        /**
         * The {@code applied_at} property.
         *
         * @param appliedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appliedAt(OffsetDateTime appliedAt) {
            this.appliedAt = JsonField.ofNullable(appliedAt);
            return this;
        }

        /**
         * <code>organization</code> | <code>platform</code> | <code>unattributed</code>.
         *
         * @param attribution the value
         * @return this builder
         */
        public Builder attribution(String attribution) {
            this.attribution = attribution;
            return this;
        }

        /**
         * The {@code enforce_at} property.
         *
         * @param enforceAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder enforceAt(OffsetDateTime enforceAt) {
            this.enforceAt = JsonField.ofNullable(enforceAt);
            return this;
        }

        /**
         * The {@code first_seen_at} property.
         *
         * @param firstSeenAt the value
         * @return this builder
         */
        public Builder firstSeenAt(OffsetDateTime firstSeenAt) {
            this.firstSeenAt = firstSeenAt;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code last_evaluated_at} property.
         *
         * @param lastEvaluatedAt the value
         * @return this builder
         */
        public Builder lastEvaluatedAt(OffsetDateTime lastEvaluatedAt) {
            this.lastEvaluatedAt = lastEvaluatedAt;
            return this;
        }

        /**
         * The {@code matched} property.
         *
         * @param matched the value
         * @return this builder
         */
        public Builder matched(RuleMatch matched) {
            this.matched = matched;
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(PolicyMode mode) {
            this.mode = mode;
            return this;
        }

        /**
         * The {@code namespace} property.
         *
         * @param namespace the value
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = JsonField.ofNullable(organizationId);
            return this;
        }

        /**
         * The {@code quarantine_name} property.
         *
         * @param quarantineName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quarantineName(String quarantineName) {
            this.quarantineName = JsonField.ofNullable(quarantineName);
            return this;
        }

        /**
         * The {@code released_at} property.
         *
         * @param releasedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder releasedAt(OffsetDateTime releasedAt) {
            this.releasedAt = JsonField.ofNullable(releasedAt);
            return this;
        }

        /**
         * The {@code rule_id} property.
         *
         * @param ruleId the value
         * @return this builder
         */
        public Builder ruleId(String ruleId) {
            this.ruleId = ruleId;
            return this;
        }

        /**
         * The {@code rule_name} property.
         *
         * @param ruleName the value
         * @return this builder
         */
        public Builder ruleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(EnforcementStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code status_message} property.
         *
         * @param statusMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder statusMessage(String statusMessage) {
            this.statusMessage = JsonField.ofNullable(statusMessage);
            return this;
        }

        /**
         * One line: the matched CVEs and the highest score.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        /**
         * The {@code workload_kind} property.
         *
         * @param workloadKind the value
         * @return this builder
         */
        public Builder workloadKind(String workloadKind) {
            this.workloadKind = workloadKind;
            return this;
        }

        /**
         * The {@code workload_name} property.
         *
         * @param workloadName the value
         * @return this builder
         */
        public Builder workloadName(String workloadName) {
            this.workloadName = workloadName;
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
         * The {@code CveEnforcement}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CveEnforcement build() {
            Utils.checkRequired(actions, "actions");
            Utils.checkRequired(alertLevel, "alert_level");
            Utils.checkRequired(attribution, "attribution");
            Utils.checkRequired(firstSeenAt, "first_seen_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(lastEvaluatedAt, "last_evaluated_at");
            Utils.checkRequired(matched, "matched");
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(namespace, "namespace");
            Utils.checkRequired(ruleId, "rule_id");
            Utils.checkRequired(ruleName, "rule_name");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(summary, "summary");
            Utils.checkRequired(workloadKind, "workload_kind");
            Utils.checkRequired(workloadName, "workload_name");
            return new CveEnforcement(this);
        }
    }

    /**
     * Parse {@code json} as {@code CveEnforcement}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CveEnforcement fromJson(String json) {
        return Utils.parse(json, CveEnforcement.class);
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
