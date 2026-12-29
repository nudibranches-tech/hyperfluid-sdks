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
 * What a caller chooses when it instantiates a template.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InstantiateAlertRuleTemplateBody {
    @JsonProperty("channel_ids")
    private List<UUID> channelIds;

    @JsonProperty("critical_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> criticalValue = JsonField.missing();

    @JsonProperty("for_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> forSeconds = JsonField.missing();

    @JsonProperty("resource_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceName = JsonField.missing();

    @JsonProperty("resource_ref")
    private String resourceRef;

    @JsonProperty("warning_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> warningValue = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstantiateAlertRuleTemplateBody() {}

    private InstantiateAlertRuleTemplateBody(Builder builder) {
        this.channelIds = Utils.copyList(builder.channelIds);
        this.criticalValue = builder.criticalValue;
        this.forSeconds = builder.forSeconds;
        this.resourceName = builder.resourceName;
        this.resourceRef = builder.resourceRef;
        this.warningValue = builder.warningValue;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstantiateAlertRuleTemplateBody}.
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
        builder.criticalValue = criticalValue;
        builder.forSeconds = forSeconds;
        builder.resourceName = resourceName;
        builder.resourceRef = resourceRef;
        builder.warningValue = warningValue;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Channels of the organization to deliver to. Empty or omitted: the organization's default
     * routing.
     *
     * @return the value, empty when unset
     */
    public Optional<List<UUID>> channelIds() {
        return Optional.ofNullable(channelIds);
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
     * The template's own duration when omitted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> forSeconds() {
        return forSeconds.asOptional();
    }

    /**
     * Display name of the resource on the alert. The id when omitted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceName() {
        return resourceName.asOptional();
    }

    /**
     * The id of the watched resource: the Kafka service, stream connector, Flink deployment or
     * database the template's kind names.
     *
     * @return the value, never null
     */
    public String resourceRef() {
        return Utils.required(resourceRef, "resource_ref");
    }

    /**
     * Omit both tiers for the template's defaults. Setting one sets exactly the tiers given.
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
        InstantiateAlertRuleTemplateBody that = (InstantiateAlertRuleTemplateBody) o;
        return Objects.equals(channelIds, that.channelIds)
                && Objects.equals(criticalValue, that.criticalValue)
                && Objects.equals(forSeconds, that.forSeconds)
                && Objects.equals(resourceName, that.resourceName)
                && Objects.equals(resourceRef, that.resourceRef)
                && Objects.equals(warningValue, that.warningValue)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                channelIds,
                criticalValue,
                forSeconds,
                resourceName,
                resourceRef,
                warningValue,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InstantiateAlertRuleTemplateBody{"
                + "channelIds="
                + channelIds
                + ", criticalValue="
                + criticalValue
                + ", forSeconds="
                + forSeconds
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

    /** Builds {@link InstantiateAlertRuleTemplateBody}. */
    public static final class Builder {
        private List<UUID> channelIds;
        private JsonField<Double> criticalValue = JsonField.missing();
        private JsonField<Integer> forSeconds = JsonField.missing();
        private JsonField<String> resourceName = JsonField.missing();
        private String resourceRef;
        private JsonField<Double> warningValue = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Channels of the organization to deliver to. Empty or omitted: the organization's default
         * routing.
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
         * The template's own duration when omitted.
         *
         * @param forSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder forSeconds(Integer forSeconds) {
            this.forSeconds = JsonField.ofNullable(forSeconds);
            return this;
        }

        /**
         * Display name of the resource on the alert. The id when omitted.
         *
         * @param resourceName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceName(String resourceName) {
            this.resourceName = JsonField.ofNullable(resourceName);
            return this;
        }

        /**
         * The id of the watched resource: the Kafka service, stream connector, Flink deployment or
         * database the template's kind names.
         *
         * @param resourceRef the value
         * @return this builder
         */
        public Builder resourceRef(String resourceRef) {
            this.resourceRef = resourceRef;
            return this;
        }

        /**
         * Omit both tiers for the template's defaults. Setting one sets exactly the tiers given.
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
         * The {@code InstantiateAlertRuleTemplateBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstantiateAlertRuleTemplateBody build() {
            Utils.checkRequired(resourceRef, "resource_ref");
            return new InstantiateAlertRuleTemplateBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstantiateAlertRuleTemplateBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstantiateAlertRuleTemplateBody fromJson(String json) {
        return Utils.parse(json, InstantiateAlertRuleTemplateBody.class);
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
