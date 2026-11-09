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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CveRule {
    @JsonProperty("actions")
    private List<CveAction> actions;

    @JsonProperty("alert_level")
    private AlertLevel alertLevel;

    @JsonProperty("conditions")
    private RuleConditions conditions;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("grace_minutes")
    private Integer graceMinutes;

    @JsonProperty("id")
    private String id;

    @JsonProperty("mode")
    private PolicyMode mode;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> organizationId = JsonField.missing();

    @JsonProperty("origin")
    private RuleOrigin origin;

    @JsonProperty("workload_kinds")
    private List<String> workloadKinds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CveRule() {}

    private CveRule(Builder builder) {
        this.actions = Utils.copyList(builder.actions);
        this.alertLevel = builder.alertLevel;
        this.conditions = builder.conditions;
        this.description = builder.description;
        this.enabled = builder.enabled;
        this.graceMinutes = builder.graceMinutes;
        this.id = builder.id;
        this.mode = builder.mode;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.origin = builder.origin;
        this.workloadKinds = Utils.copyList(builder.workloadKinds);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CveRule}.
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
        builder.conditions = conditions;
        builder.description = description;
        builder.enabled = enabled;
        builder.graceMinutes = graceMinutes;
        builder.id = id;
        builder.mode = mode;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.origin = origin;
        builder.workloadKinds = Utils.mutableList(workloadKinds);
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
     * The {@code conditions} property.
     *
     * @return the value, never null
     */
    public RuleConditions conditions() {
        return Utils.required(conditions, "conditions");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * Minutes between first detection and enforcement. Alerts are never delayed.
     *
     * @return the value, never null
     */
    public Integer graceMinutes() {
        return Utils.required(graceMinutes, "grace_minutes");
    }

    /**
     * <code>preset:&lt;preset&gt;:&lt;slug&gt;</code> for a preset rule, a UUID otherwise.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
     * The {@code origin} property.
     *
     * @return the value, never null
     */
    public RuleOrigin origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * Workload kinds the rule applies to (empty = every kind).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> workloadKinds() {
        return Optional.ofNullable(workloadKinds);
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
        CveRule that = (CveRule) o;
        return Objects.equals(actions, that.actions)
                && Objects.equals(alertLevel, that.alertLevel)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(description, that.description)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(graceMinutes, that.graceMinutes)
                && Objects.equals(id, that.id)
                && Objects.equals(mode, that.mode)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(origin, that.origin)
                && Objects.equals(workloadKinds, that.workloadKinds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actions,
                alertLevel,
                conditions,
                description,
                enabled,
                graceMinutes,
                id,
                mode,
                name,
                organizationId,
                origin,
                workloadKinds,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CveRule{"
                + "actions="
                + actions
                + ", alertLevel="
                + alertLevel
                + ", conditions="
                + conditions
                + ", description="
                + description
                + ", enabled="
                + enabled
                + ", graceMinutes="
                + graceMinutes
                + ", id="
                + id
                + ", mode="
                + mode
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", origin="
                + origin
                + ", workloadKinds="
                + workloadKinds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CveRule}. */
    public static final class Builder {
        private List<CveAction> actions;
        private AlertLevel alertLevel;
        private RuleConditions conditions;
        private JsonField<String> description = JsonField.missing();
        private Boolean enabled;
        private Integer graceMinutes;
        private String id;
        private PolicyMode mode;
        private String name;
        private JsonField<UUID> organizationId = JsonField.missing();
        private RuleOrigin origin;
        private List<String> workloadKinds;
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
         * The {@code conditions} property.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(RuleConditions conditions) {
            this.conditions = conditions;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * Minutes between first detection and enforcement. Alerts are never delayed.
         *
         * @param graceMinutes the value
         * @return this builder
         */
        public Builder graceMinutes(Integer graceMinutes) {
            this.graceMinutes = graceMinutes;
            return this;
        }

        /**
         * <code>preset:&lt;preset&gt;:&lt;slug&gt;</code> for a preset rule, a UUID otherwise.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code origin} property.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(RuleOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * Workload kinds the rule applies to (empty = every kind).
         *
         * @param workloadKinds the value
         * @return this builder
         */
        public Builder workloadKinds(List<String> workloadKinds) {
            this.workloadKinds = Utils.mutableList(workloadKinds);
            return this;
        }

        /**
         * Adds an item to {@code workload_kinds}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWorkloadKindsItem(String item) {
            if (this.workloadKinds == null) {
                this.workloadKinds = new ArrayList<>();
            }
            this.workloadKinds.add(item);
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
         * The {@code CveRule}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CveRule build() {
            Utils.checkRequired(actions, "actions");
            Utils.checkRequired(alertLevel, "alert_level");
            Utils.checkRequired(conditions, "conditions");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(graceMinutes, "grace_minutes");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(origin, "origin");
            return new CveRule(this);
        }
    }

    /**
     * Parse {@code json} as {@code CveRule}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CveRule fromJson(String json) {
        return Utils.parse(json, CveRule.class);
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
