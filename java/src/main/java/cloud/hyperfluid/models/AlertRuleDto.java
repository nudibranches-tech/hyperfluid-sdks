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
 * A rule plus its live evaluation, so the UI never has to reconstruct pending/firing from raw
 * timestamps itself.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AlertRuleDto {
    @JsonProperty("channel_ids")
    private List<UUID> channelIds;

    @JsonProperty("comparator")
    private Comparator comparator;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("critical_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> criticalValue = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("for_seconds")
    private Integer forSeconds;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("last_error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastError = JsonField.missing();

    @JsonProperty("last_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> lastValue = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("panel_id")
    private String panelId;

    @JsonProperty("resource_kind")
    private ResourceKind resourceKind;

    @JsonProperty("resource_name")
    private String resourceName;

    @JsonProperty("resource_ref")
    private String resourceRef;

    @JsonProperty("state")
    private String state;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("warning_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> warningValue = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AlertRuleDto() {}

    private AlertRuleDto(Builder builder) {
        this.channelIds = Utils.copyList(builder.channelIds);
        this.comparator = builder.comparator;
        this.createdAt = builder.createdAt;
        this.criticalValue = builder.criticalValue;
        this.enabled = builder.enabled;
        this.forSeconds = builder.forSeconds;
        this.id = builder.id;
        this.lastError = builder.lastError;
        this.lastValue = builder.lastValue;
        this.organizationId = builder.organizationId;
        this.panelId = builder.panelId;
        this.resourceKind = builder.resourceKind;
        this.resourceName = builder.resourceName;
        this.resourceRef = builder.resourceRef;
        this.state = builder.state;
        this.updatedAt = builder.updatedAt;
        this.warningValue = builder.warningValue;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AlertRuleDto}.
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
        builder.channelIds = Utils.mutableList(channelIds);
        builder.comparator = comparator;
        builder.createdAt = createdAt;
        builder.criticalValue = criticalValue;
        builder.enabled = enabled;
        builder.forSeconds = forSeconds;
        builder.id = id;
        builder.lastError = lastError;
        builder.lastValue = lastValue;
        builder.organizationId = organizationId;
        builder.panelId = panelId;
        builder.resourceKind = resourceKind;
        builder.resourceName = resourceName;
        builder.resourceRef = resourceRef;
        builder.state = state;
        builder.updatedAt = updatedAt;
        builder.warningValue = warningValue;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Notification channels this rule delivers to. Empty: the rule follows its signal's routing
     * (the bindings, else every enabled channel).
     *
     * @return the value, never null
     */
    public List<UUID> channelIds() {
        return Utils.required(channelIds, "channel_ids");
    }

    /**
     * The {@code comparator} property.
     *
     * @return the value, never null
     */
    public Comparator comparator() {
        return Utils.required(comparator, "comparator");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code critical_value} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> criticalValue() {
        return criticalValue.asOptional();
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
     * The {@code for_seconds} property.
     *
     * @return the value, never null
     */
    public Integer forSeconds() {
        return Utils.required(forSeconds, "for_seconds");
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
     * The {@code last_error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastError() {
        return lastError.asOptional();
    }

    /**
     * The {@code last_value} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> lastValue() {
        return lastValue.asOptional();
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
     * The {@code panel_id} property.
     *
     * @return the value, never null
     */
    public String panelId() {
        return Utils.required(panelId, "panel_id");
    }

    /**
     * The {@code resource_kind} property.
     *
     * @return the value, never null
     */
    public ResourceKind resourceKind() {
        return Utils.required(resourceKind, "resource_kind");
    }

    /**
     * The {@code resource_name} property.
     *
     * @return the value, never null
     */
    public String resourceName() {
        return Utils.required(resourceName, "resource_name");
    }

    /**
     * The {@code resource_ref} property.
     *
     * @return the value, never null
     */
    public String resourceRef() {
        return Utils.required(resourceRef, "resource_ref");
    }

    /**
     * "firing" | "pending" | "ok" | "unknown", derived here so every caller (console UI, CLI)
     * renders the same thing without duplicating the rule.
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * The {@code warning_value} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> warningValue() {
        return warningValue.asOptional();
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
        AlertRuleDto that = (AlertRuleDto) o;
        return Objects.equals(channelIds, that.channelIds)
                && Objects.equals(comparator, that.comparator)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(criticalValue, that.criticalValue)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(forSeconds, that.forSeconds)
                && Objects.equals(id, that.id)
                && Objects.equals(lastError, that.lastError)
                && Objects.equals(lastValue, that.lastValue)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(panelId, that.panelId)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(resourceName, that.resourceName)
                && Objects.equals(resourceRef, that.resourceRef)
                && Objects.equals(state, that.state)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(warningValue, that.warningValue)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                channelIds,
                comparator,
                createdAt,
                criticalValue,
                enabled,
                forSeconds,
                id,
                lastError,
                lastValue,
                organizationId,
                panelId,
                resourceKind,
                resourceName,
                resourceRef,
                state,
                updatedAt,
                warningValue,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AlertRuleDto{"
                + "channelIds="
                + channelIds
                + ", comparator="
                + comparator
                + ", createdAt="
                + createdAt
                + ", criticalValue="
                + criticalValue
                + ", enabled="
                + enabled
                + ", forSeconds="
                + forSeconds
                + ", id="
                + id
                + ", lastError="
                + lastError
                + ", lastValue="
                + lastValue
                + ", organizationId="
                + organizationId
                + ", panelId="
                + panelId
                + ", resourceKind="
                + resourceKind
                + ", resourceName="
                + resourceName
                + ", resourceRef="
                + resourceRef
                + ", state="
                + state
                + ", updatedAt="
                + updatedAt
                + ", warningValue="
                + warningValue
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AlertRuleDto}. */
    public static final class Builder {
        private List<UUID> channelIds;
        private Comparator comparator;
        private OffsetDateTime createdAt;
        private JsonField<Double> criticalValue = JsonField.missing();
        private Boolean enabled;
        private Integer forSeconds;
        private UUID id;
        private JsonField<String> lastError = JsonField.missing();
        private JsonField<Double> lastValue = JsonField.missing();
        private UUID organizationId;
        private String panelId;
        private ResourceKind resourceKind;
        private String resourceName;
        private String resourceRef;
        private String state;
        private OffsetDateTime updatedAt;
        private JsonField<Double> warningValue = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Notification channels this rule delivers to. Empty: the rule follows its signal's routing
         * (the bindings, else every enabled channel).
         *
         * @param channelIds the value
         * @return this builder
         */
        public Builder channelIds(List<UUID> channelIds) {
            this.channelIds = Utils.mutableList(channelIds);
            return this;
        }

        /**
         * Adds an item to {@code channel_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChannelIdsItem(UUID item) {
            if (this.channelIds == null) {
                this.channelIds = new ArrayList<>();
            }
            this.channelIds.add(item);
            return this;
        }

        /**
         * The {@code comparator} property.
         *
         * @param comparator the value
         * @return this builder
         */
        public Builder comparator(Comparator comparator) {
            this.comparator = comparator;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code critical_value} property.
         *
         * @param criticalValue the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder criticalValue(Double criticalValue) {
            this.criticalValue = JsonField.ofNullable(criticalValue);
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
         * The {@code for_seconds} property.
         *
         * @param forSeconds the value
         * @return this builder
         */
        public Builder forSeconds(Integer forSeconds) {
            this.forSeconds = forSeconds;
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
         * The {@code last_error} property.
         *
         * @param lastError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastError(String lastError) {
            this.lastError = JsonField.ofNullable(lastError);
            return this;
        }

        /**
         * The {@code last_value} property.
         *
         * @param lastValue the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastValue(Double lastValue) {
            this.lastValue = JsonField.ofNullable(lastValue);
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
         * The {@code panel_id} property.
         *
         * @param panelId the value
         * @return this builder
         */
        public Builder panelId(String panelId) {
            this.panelId = panelId;
            return this;
        }

        /**
         * The {@code resource_kind} property.
         *
         * @param resourceKind the value
         * @return this builder
         */
        public Builder resourceKind(ResourceKind resourceKind) {
            this.resourceKind = resourceKind;
            return this;
        }

        /**
         * The {@code resource_name} property.
         *
         * @param resourceName the value
         * @return this builder
         */
        public Builder resourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }

        /**
         * The {@code resource_ref} property.
         *
         * @param resourceRef the value
         * @return this builder
         */
        public Builder resourceRef(String resourceRef) {
            this.resourceRef = resourceRef;
            return this;
        }

        /**
         * "firing" | "pending" | "ok" | "unknown", derived here so every caller (console UI, CLI)
         * renders the same thing without duplicating the rule.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * The {@code warning_value} property.
         *
         * @param warningValue the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder warningValue(Double warningValue) {
            this.warningValue = JsonField.ofNullable(warningValue);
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
         * The {@code AlertRuleDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AlertRuleDto build() {
            Utils.checkRequired(channelIds, "channel_ids");
            Utils.checkRequired(comparator, "comparator");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(forSeconds, "for_seconds");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(panelId, "panel_id");
            Utils.checkRequired(resourceKind, "resource_kind");
            Utils.checkRequired(resourceName, "resource_name");
            Utils.checkRequired(resourceRef, "resource_ref");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(updatedAt, "updated_at");
            return new AlertRuleDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AlertRuleDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AlertRuleDto fromJson(String json) {
        return Utils.parse(json, AlertRuleDto.class);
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
