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
import java.util.UUID;

/**
 * Audit payload for a guardrail removed by cascade-GC on resource delete. One entry is written per
 * removed guardrail.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AuthzOrganizationPolicyRevokedLog {
    @JsonProperty("action")
    private String action;

    @JsonProperty("policy_id")
    private UUID policyId;

    @JsonProperty("resource_pattern")
    private String resourcePattern;

    @JsonProperty("triggering_resource_path")
    private String triggeringResourcePath;

    @JsonProperty("triggering_resource_type")
    private String triggeringResourceType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AuthzOrganizationPolicyRevokedLog() {}

    private AuthzOrganizationPolicyRevokedLog(Builder builder) {
        this.action = builder.action;
        this.policyId = builder.policyId;
        this.resourcePattern = builder.resourcePattern;
        this.triggeringResourcePath = builder.triggeringResourcePath;
        this.triggeringResourceType = builder.triggeringResourceType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AuthzOrganizationPolicyRevokedLog}.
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
        builder.action = action;
        builder.policyId = policyId;
        builder.resourcePattern = resourcePattern;
        builder.triggeringResourcePath = triggeringResourcePath;
        builder.triggeringResourceType = triggeringResourceType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The removed guardrail's action pattern (e.g. <code>secret:*</code> or <code>*</code>).
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * Id of the removed guardrail.
     *
     * @return the value, never null
     */
    public UUID policyId() {
        return Utils.required(policyId, "policy_id");
    }

    /**
     * The removed guardrail's resource-id pattern (e.g. <code>team-a/*</code>).
     *
     * @return the value, never null
     */
    public String resourcePattern() {
        return Utils.required(resourcePattern, "resource_pattern");
    }

    /**
     * Canonical path of the deleted resource (e.g. <code>team-a</code> or <code>team-a/sales-db
     * </code>).
     *
     * @return the value, never null
     */
    public String triggeringResourcePath() {
        return Utils.required(triggeringResourcePath, "triggering_resource_path");
    }

    /**
     * Resource family whose deletion triggered the cascade (e.g. <code>harbor</code>).
     *
     * @return the value, never null
     */
    public String triggeringResourceType() {
        return Utils.required(triggeringResourceType, "triggering_resource_type");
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
        AuthzOrganizationPolicyRevokedLog that = (AuthzOrganizationPolicyRevokedLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(policyId, that.policyId)
                && Objects.equals(resourcePattern, that.resourcePattern)
                && Objects.equals(triggeringResourcePath, that.triggeringResourcePath)
                && Objects.equals(triggeringResourceType, that.triggeringResourceType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                policyId,
                resourcePattern,
                triggeringResourcePath,
                triggeringResourceType,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AuthzOrganizationPolicyRevokedLog{"
                + "action="
                + action
                + ", policyId="
                + policyId
                + ", resourcePattern="
                + resourcePattern
                + ", triggeringResourcePath="
                + triggeringResourcePath
                + ", triggeringResourceType="
                + triggeringResourceType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AuthzOrganizationPolicyRevokedLog}. */
    public static final class Builder {
        private String action;
        private UUID policyId;
        private String resourcePattern;
        private String triggeringResourcePath;
        private String triggeringResourceType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The removed guardrail's action pattern (e.g. <code>secret:*</code> or <code>*</code>).
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * Id of the removed guardrail.
         *
         * @param policyId the value
         * @return this builder
         */
        public Builder policyId(UUID policyId) {
            this.policyId = policyId;
            return this;
        }

        /**
         * The removed guardrail's resource-id pattern (e.g. <code>team-a/*</code>).
         *
         * @param resourcePattern the value
         * @return this builder
         */
        public Builder resourcePattern(String resourcePattern) {
            this.resourcePattern = resourcePattern;
            return this;
        }

        /**
         * Canonical path of the deleted resource (e.g. <code>team-a</code> or <code>team-a/sales-db
         * </code>).
         *
         * @param triggeringResourcePath the value
         * @return this builder
         */
        public Builder triggeringResourcePath(String triggeringResourcePath) {
            this.triggeringResourcePath = triggeringResourcePath;
            return this;
        }

        /**
         * Resource family whose deletion triggered the cascade (e.g. <code>harbor</code>).
         *
         * @param triggeringResourceType the value
         * @return this builder
         */
        public Builder triggeringResourceType(String triggeringResourceType) {
            this.triggeringResourceType = triggeringResourceType;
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
         * The {@code AuthzOrganizationPolicyRevokedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AuthzOrganizationPolicyRevokedLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(policyId, "policy_id");
            Utils.checkRequired(resourcePattern, "resource_pattern");
            Utils.checkRequired(triggeringResourcePath, "triggering_resource_path");
            Utils.checkRequired(triggeringResourceType, "triggering_resource_type");
            return new AuthzOrganizationPolicyRevokedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AuthzOrganizationPolicyRevokedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AuthzOrganizationPolicyRevokedLog fromJson(String json) {
        return Utils.parse(json, AuthzOrganizationPolicyRevokedLog.class);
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
