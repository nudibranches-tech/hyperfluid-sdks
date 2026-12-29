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
 * Write payload; maps 1:1 to <code>AlertRuleInput</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AlertRuleBody {
    @JsonProperty("channel_ids")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<UUID>> channelIds = JsonField.missing();

    @JsonProperty("comparator")
    private Comparator comparator;

    @JsonProperty("critical_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> criticalValue = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("for_seconds")
    private Integer forSeconds;

    @JsonProperty("panel_id")
    private String panelId;

    @JsonProperty("resource_kind")
    private ResourceKind resourceKind;

    @JsonProperty("resource_name")
    private String resourceName;

    @JsonProperty("resource_ref")
    private String resourceRef;

    @JsonProperty("warning_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> warningValue = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AlertRuleBody() {}

    private AlertRuleBody(Builder builder) {
        this.channelIds = builder.channelIds.map(Utils::copyList);
        this.comparator = builder.comparator;
        this.criticalValue = builder.criticalValue;
        this.enabled = builder.enabled;
        this.forSeconds = builder.forSeconds;
        this.panelId = builder.panelId;
        this.resourceKind = builder.resourceKind;
        this.resourceName = builder.resourceName;
        this.resourceRef = builder.resourceRef;
        this.warningValue = builder.warningValue;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AlertRuleBody}.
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
        builder.channelIds = channelIds.map(Utils::mutableList);
        builder.comparator = comparator;
        builder.criticalValue = criticalValue;
        builder.enabled = enabled;
        builder.forSeconds = forSeconds;
        builder.panelId = panelId;
        builder.resourceKind = resourceKind;
        builder.resourceName = resourceName;
        builder.resourceRef = resourceRef;
        builder.warningValue = warningValue;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Notification channels of the organization this rule delivers to. Omitted: unchanged on
     * update, none on create. <code>[]</code>: the rule follows its signal's routing again.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<UUID>> channelIds() {
        return channelIds.asOptional();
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
     * @return the value, empty when unset
     */
    public Optional<Boolean> enabled() {
        return Optional.ofNullable(enabled);
    }

    /**
     * Mirrors the column's own default: vmalert-style rules are usually left at five minutes unless
     * a customer has a reason to tighten or loosen it.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> forSeconds() {
        return Optional.ofNullable(forSeconds);
    }

    /**
     * Id of the panel in the catalog, e.g. <code>trino_queued_queries</code>. The list comes from
     * <code>GET
     * /alertable-panels</code>.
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
     * The console-side identity of the watched resource — the same value the Monitoring page
     * resolves to a <code>MonitoringTarget</code> for this kind.
     *
     * @return the value, never null
     */
    public String resourceRef() {
        return Utils.required(resourceRef, "resource_ref");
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
        AlertRuleBody that = (AlertRuleBody) o;
        return Objects.equals(channelIds, that.channelIds)
                && Objects.equals(comparator, that.comparator)
                && Objects.equals(criticalValue, that.criticalValue)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(forSeconds, that.forSeconds)
                && Objects.equals(panelId, that.panelId)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(resourceName, that.resourceName)
                && Objects.equals(resourceRef, that.resourceRef)
                && Objects.equals(warningValue, that.warningValue)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                channelIds,
                comparator,
                criticalValue,
                enabled,
                forSeconds,
                panelId,
                resourceKind,
                resourceName,
                resourceRef,
                warningValue,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AlertRuleBody{"
                + "channelIds="
                + channelIds
                + ", comparator="
                + comparator
                + ", criticalValue="
                + criticalValue
                + ", enabled="
                + enabled
                + ", forSeconds="
                + forSeconds
                + ", panelId="
                + panelId
                + ", resourceKind="
                + resourceKind
                + ", resourceName="
                + resourceName
                + ", resourceRef="
                + resourceRef
                + ", warningValue="
                + warningValue
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AlertRuleBody}. */
    public static final class Builder {
        private JsonField<List<UUID>> channelIds = JsonField.missing();
        private Comparator comparator;
        private JsonField<Double> criticalValue = JsonField.missing();
        private Boolean enabled;
        private Integer forSeconds;
        private String panelId;
        private ResourceKind resourceKind;
        private String resourceName;
        private String resourceRef;
        private JsonField<Double> warningValue = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Notification channels of the organization this rule delivers to. Omitted: unchanged on
         * update, none on create. <code>[]</code>: the rule follows its signal's routing again.
         *
         * @param channelIds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder channelIds(List<UUID> channelIds) {
            this.channelIds = JsonField.ofNullable(Utils.mutableList(channelIds));
            return this;
        }

        /**
         * Adds an item to {@code channel_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChannelIdsItem(UUID item) {
            List<UUID> items = this.channelIds.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.channelIds = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * Mirrors the column's own default: vmalert-style rules are usually left at five minutes
         * unless a customer has a reason to tighten or loosen it.
         *
         * @param forSeconds the value
         * @return this builder
         */
        public Builder forSeconds(Integer forSeconds) {
            this.forSeconds = forSeconds;
            return this;
        }

        /**
         * Id of the panel in the catalog, e.g. <code>trino_queued_queries</code>. The list comes
         * from <code>GET
         * /alertable-panels</code>.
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
         * The console-side identity of the watched resource — the same value the Monitoring page
         * resolves to a <code>MonitoringTarget</code> for this kind.
         *
         * @param resourceRef the value
         * @return this builder
         */
        public Builder resourceRef(String resourceRef) {
            this.resourceRef = resourceRef;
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
         * The {@code AlertRuleBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AlertRuleBody build() {
            Utils.checkRequired(comparator, "comparator");
            Utils.checkRequired(panelId, "panel_id");
            Utils.checkRequired(resourceKind, "resource_kind");
            Utils.checkRequired(resourceName, "resource_name");
            Utils.checkRequired(resourceRef, "resource_ref");
            return new AlertRuleBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code AlertRuleBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AlertRuleBody fromJson(String json) {
        return Utils.parse(json, AlertRuleBody.class);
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
