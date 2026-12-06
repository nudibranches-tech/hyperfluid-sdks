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

    @JsonProperty("legacy_default")
    private Boolean legacyDefault;

    @JsonProperty("platform_floor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> platformFloor = JsonField.missing();

    @JsonProperty("required_approvals")
    private Integer requiredApprovals;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApprovalRule() {}

    private ApprovalRule(Builder builder) {
        this.isDefault = builder.isDefault;
        this.key = builder.key;
        this.legacyDefault = builder.legacyDefault;
        this.platformFloor = builder.platformFloor;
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
        builder.legacyDefault = legacyDefault;
        builder.platformFloor = platformFloor;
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
     * The count is the one the organization had before two approvers became the default for
     * sensitive access, and it never chose it.
     *
     * @return the value, never null
     */
    public Boolean legacyDefault() {
        return Utils.required(legacyDefault, "legacy_default");
    }

    /**
     * The fewest approvers the platform team asks of every organization for this key; absent when
     * the key has no floor.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> platformFloor() {
        return platformFloor.asOptional();
    }

    /**
     * What applies: the organization's rule (or the built-in count), raised to the platform floor
     * when there is one.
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
                && Objects.equals(legacyDefault, that.legacyDefault)
                && Objects.equals(platformFloor, that.platformFloor)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                isDefault,
                key,
                legacyDefault,
                platformFloor,
                requiredApprovals,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ApprovalRule{"
                + "isDefault="
                + isDefault
                + ", key="
                + key
                + ", legacyDefault="
                + legacyDefault
                + ", platformFloor="
                + platformFloor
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
        private Boolean legacyDefault;
        private JsonField<Integer> platformFloor = JsonField.missing();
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
         * The count is the one the organization had before two approvers became the default for
         * sensitive access, and it never chose it.
         *
         * @param legacyDefault the value
         * @return this builder
         */
        public Builder legacyDefault(Boolean legacyDefault) {
            this.legacyDefault = legacyDefault;
            return this;
        }

        /**
         * The fewest approvers the platform team asks of every organization for this key; absent
         * when the key has no floor.
         *
         * @param platformFloor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platformFloor(Integer platformFloor) {
            this.platformFloor = JsonField.ofNullable(platformFloor);
            return this;
        }

        /**
         * What applies: the organization's rule (or the built-in count), raised to the platform
         * floor when there is one.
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
            Utils.checkRequired(legacyDefault, "legacy_default");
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
