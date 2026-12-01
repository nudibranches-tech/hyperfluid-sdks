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

/**
 * A rule as an organization sees it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ApprovalRule {
    @JsonProperty("is_default")
    private Boolean isDefault;

    @JsonProperty("key")
    private ApprovalRuleKey key;

    @JsonProperty("required_approvals")
    private Integer requiredApprovals;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApprovalRule() {}

    private ApprovalRule(Builder builder) {
        this.isDefault = builder.isDefault;
        this.key = builder.key;
        this.requiredApprovals = builder.requiredApprovals;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApprovalRule}.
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
        builder.isDefault = isDefault;
        builder.key = key;
        builder.requiredApprovals = requiredApprovals;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * No row is stored for the key: the built-in count applies.
     *
     * @return the value, never null
     */
    public Boolean isDefault() {
        return Utils.required(isDefault, "is_default");
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public ApprovalRuleKey key() {
        return Utils.required(key, "key");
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
        ApprovalRule that = (ApprovalRule) o;
        return Objects.equals(isDefault, that.isDefault)
                && Objects.equals(key, that.key)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isDefault, key, requiredApprovals, additionalProperties);
    }

    @Override
    public String toString() {
        return "ApprovalRule{"
                + "isDefault="
                + isDefault
                + ", key="
                + key
                + ", requiredApprovals="
                + requiredApprovals
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApprovalRule}. */
    public static final class Builder {
        private Boolean isDefault;
        private ApprovalRuleKey key;
        private Integer requiredApprovals;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * No row is stored for the key: the built-in count applies.
         *
         * @param isDefault the value
         * @return this builder
         */
        public Builder isDefault(Boolean isDefault) {
            this.isDefault = isDefault;
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(ApprovalRuleKey key) {
            this.key = key;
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
         * The {@code ApprovalRule}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApprovalRule build() {
            Utils.checkRequired(isDefault, "is_default");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(requiredApprovals, "required_approvals");
            return new ApprovalRule(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApprovalRule}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApprovalRule fromJson(String json) {
        return Utils.parse(json, ApprovalRule.class);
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
