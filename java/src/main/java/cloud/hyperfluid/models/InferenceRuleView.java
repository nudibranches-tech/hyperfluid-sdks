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

/**
 * One inference routing rule of the organization.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InferenceRuleView {
    @JsonProperty("default_value")
    private SecurityPolicyValue defaultValue;

    @JsonProperty("own_value")
    private SecurityPolicyValue ownValue;

    @JsonProperty("platform_scoped")
    private Boolean platformScoped;

    @JsonProperty("policy")
    private SecurityPolicy policy;

    @JsonProperty("requires")
    private List<SecurityPolicy> requires;

    @JsonProperty("source")
    private InferenceRuleSource source;

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAt = JsonField.missing();

    @JsonProperty("updated_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> updatedBy = JsonField.missing();

    @JsonProperty("value")
    private SecurityPolicyValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InferenceRuleView() {}

    private InferenceRuleView(Builder builder) {
        this.defaultValue = builder.defaultValue;
        this.ownValue = builder.ownValue;
        this.platformScoped = builder.platformScoped;
        this.policy = builder.policy;
        this.requires = Utils.copyList(builder.requires);
        this.source = builder.source;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InferenceRuleView}.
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
        builder.defaultValue = defaultValue;
        builder.ownValue = ownValue;
        builder.platformScoped = platformScoped;
        builder.policy = policy;
        builder.requires = Utils.mutableList(requires);
        builder.source = source;
        builder.updatedAt = updatedAt;
        builder.updatedBy = updatedBy;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code default_value} property.
     *
     * @return the value, never null
     */
    public SecurityPolicyValue defaultValue() {
        return Utils.required(defaultValue, "default_value");
    }

    /**
     * The {@code own_value} property.
     *
     * @return the value, never null
     */
    public SecurityPolicyValue ownValue() {
        return Utils.required(ownValue, "own_value");
    }

    /**
     * Set for every organization by the platform operator: the organization cannot change it.
     *
     * @return the value, never null
     */
    public Boolean platformScoped() {
        return Utils.required(platformScoped, "platform_scoped");
    }

    /**
     * The {@code policy} property.
     *
     * @return the value, never null
     */
    public SecurityPolicy policy() {
        return Utils.required(policy, "policy");
    }

    /**
     * Rules that must be on for this one to apply.
     *
     * @return the value, never null
     */
    public List<SecurityPolicy> requires() {
        return Utils.required(requires, "requires");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public InferenceRuleSource source() {
        return Utils.required(source, "source");
    }

    /**
     * When the organization's value was last set.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> updatedAt() {
        return updatedAt.asOptional();
    }

    /**
     * Who set the organization's value (an email, or a service account's client id).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> updatedBy() {
        return updatedBy.asOptional();
    }

    /**
     * The {@code value} property.
     *
     * @return the value, never null
     */
    public SecurityPolicyValue value() {
        return Utils.required(value, "value");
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
        InferenceRuleView that = (InferenceRuleView) o;
        return Objects.equals(defaultValue, that.defaultValue)
                && Objects.equals(ownValue, that.ownValue)
                && Objects.equals(platformScoped, that.platformScoped)
                && Objects.equals(policy, that.policy)
                && Objects.equals(requires, that.requires)
                && Objects.equals(source, that.source)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(updatedBy, that.updatedBy)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                defaultValue,
                ownValue,
                platformScoped,
                policy,
                requires,
                source,
                updatedAt,
                updatedBy,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InferenceRuleView{"
                + "defaultValue="
                + defaultValue
                + ", ownValue="
                + ownValue
                + ", platformScoped="
                + platformScoped
                + ", policy="
                + policy
                + ", requires="
                + requires
                + ", source="
                + source
                + ", updatedAt="
                + updatedAt
                + ", updatedBy="
                + updatedBy
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InferenceRuleView}. */
    public static final class Builder {
        private SecurityPolicyValue defaultValue;
        private SecurityPolicyValue ownValue;
        private Boolean platformScoped;
        private SecurityPolicy policy;
        private List<SecurityPolicy> requires;
        private InferenceRuleSource source;
        private JsonField<OffsetDateTime> updatedAt = JsonField.missing();
        private JsonField<String> updatedBy = JsonField.missing();
        private SecurityPolicyValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code default_value} property.
         *
         * @param defaultValue the value
         * @return this builder
         */
        public Builder defaultValue(SecurityPolicyValue defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }

        /**
         * The {@code own_value} property.
         *
         * @param ownValue the value
         * @return this builder
         */
        public Builder ownValue(SecurityPolicyValue ownValue) {
            this.ownValue = ownValue;
            return this;
        }

        /**
         * Set for every organization by the platform operator: the organization cannot change it.
         *
         * @param platformScoped the value
         * @return this builder
         */
        public Builder platformScoped(Boolean platformScoped) {
            this.platformScoped = platformScoped;
            return this;
        }

        /**
         * The {@code policy} property.
         *
         * @param policy the value
         * @return this builder
         */
        public Builder policy(SecurityPolicy policy) {
            this.policy = policy;
            return this;
        }

        /**
         * Rules that must be on for this one to apply.
         *
         * @param requires the value
         * @return this builder
         */
        public Builder requires(List<SecurityPolicy> requires) {
            this.requires = Utils.mutableList(requires);
            return this;
        }

        /**
         * Adds an item to {@code requires}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRequiresItem(SecurityPolicy item) {
            if (this.requires == null) {
                this.requires = new ArrayList<>();
            }
            this.requires.add(item);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(InferenceRuleSource source) {
            this.source = source;
            return this;
        }

        /**
         * When the organization's value was last set.
         *
         * @param updatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = JsonField.ofNullable(updatedAt);
            return this;
        }

        /**
         * Who set the organization's value (an email, or a service account's client id).
         *
         * @param updatedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = JsonField.ofNullable(updatedBy);
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(SecurityPolicyValue value) {
            this.value = value;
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
         * The {@code InferenceRuleView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InferenceRuleView build() {
            Utils.checkRequired(defaultValue, "default_value");
            Utils.checkRequired(ownValue, "own_value");
            Utils.checkRequired(platformScoped, "platform_scoped");
            Utils.checkRequired(policy, "policy");
            Utils.checkRequired(requires, "requires");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(value, "value");
            return new InferenceRuleView(this);
        }
    }

    /**
     * Parse {@code json} as {@code InferenceRuleView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InferenceRuleView fromJson(String json) {
        return Utils.parse(json, InferenceRuleView.class);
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
