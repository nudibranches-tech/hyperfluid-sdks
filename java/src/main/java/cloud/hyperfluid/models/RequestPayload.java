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
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The typed body of a request.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = RequestPayload.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = RequestPayload.Permission.class, name = "permission"),
    @JsonSubTypes.Type(
            value = RequestPayload.ApprovalRuleChange.class,
            name = "approval_rule_change"),
    @JsonSubTypes.Type(value = RequestPayload.Feature.class, name = "feature"),
    @JsonSubTypes.Type(value = RequestPayload.Quota.class, name = "quota"),
    @JsonSubTypes.Type(value = RequestPayload.LlmKeyLimit.class, name = "llm_key_limit"),
    @JsonSubTypes.Type(value = RequestPayload.RoleChange.class, name = "role_change"),
    @JsonSubTypes.Type(
            value = RequestPayload.ServiceAccountAccess.class,
            name = "service_account_access")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class RequestPayload {

    private RequestPayload() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code permission} variant.
     *
     * @return whether it is
     */
    public final boolean isPermission() {
        return this instanceof Permission;
    }

    /**
     * This value as the {@code permission} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Permission asPermission() {
        if (this instanceof Permission) {
            return (Permission) this;
        }
        throw new IllegalStateException("not the permission variant: " + kind());
    }

    /**
     * Whether this is the {@code approval_rule_change} variant.
     *
     * @return whether it is
     */
    public final boolean isApprovalRuleChange() {
        return this instanceof ApprovalRuleChange;
    }

    /**
     * This value as the {@code approval_rule_change} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ApprovalRuleChange asApprovalRuleChange() {
        if (this instanceof ApprovalRuleChange) {
            return (ApprovalRuleChange) this;
        }
        throw new IllegalStateException("not the approval_rule_change variant: " + kind());
    }

    /**
     * Whether this is the {@code feature} variant.
     *
     * @return whether it is
     */
    public final boolean isFeature() {
        return this instanceof Feature;
    }

    /**
     * This value as the {@code feature} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Feature asFeature() {
        if (this instanceof Feature) {
            return (Feature) this;
        }
        throw new IllegalStateException("not the feature variant: " + kind());
    }

    /**
     * Whether this is the {@code quota} variant.
     *
     * @return whether it is
     */
    public final boolean isQuota() {
        return this instanceof Quota;
    }

    /**
     * This value as the {@code quota} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Quota asQuota() {
        if (this instanceof Quota) {
            return (Quota) this;
        }
        throw new IllegalStateException("not the quota variant: " + kind());
    }

    /**
     * Whether this is the {@code llm_key_limit} variant.
     *
     * @return whether it is
     */
    public final boolean isLlmKeyLimit() {
        return this instanceof LlmKeyLimit;
    }

    /**
     * This value as the {@code llm_key_limit} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final LlmKeyLimit asLlmKeyLimit() {
        if (this instanceof LlmKeyLimit) {
            return (LlmKeyLimit) this;
        }
        throw new IllegalStateException("not the llm_key_limit variant: " + kind());
    }

    /**
     * Whether this is the {@code role_change} variant.
     *
     * @return whether it is
     */
    public final boolean isRoleChange() {
        return this instanceof RoleChange;
    }

    /**
     * This value as the {@code role_change} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RoleChange asRoleChange() {
        if (this instanceof RoleChange) {
            return (RoleChange) this;
        }
        throw new IllegalStateException("not the role_change variant: " + kind());
    }

    /**
     * Whether this is the {@code service_account_access} variant.
     *
     * @return whether it is
     */
    public final boolean isServiceAccountAccess() {
        return this instanceof ServiceAccountAccess;
    }

    /**
     * This value as the {@code service_account_access} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ServiceAccountAccess asServiceAccountAccess() {
        if (this instanceof ServiceAccountAccess) {
            return (ServiceAccountAccess) this;
        }
        throw new IllegalStateException("not the service_account_access variant: " + kind());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + kind());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code permission} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPermission(RequestPayloadPermissionVariant value);

        /**
         * Visits the {@code approval_rule_change} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitApprovalRuleChange(RequestPayloadApprovalRuleChangeVariant value);

        /**
         * Visits the {@code feature} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFeature(RequestPayloadFeatureVariant value);

        /**
         * Visits the {@code quota} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitQuota(RequestPayloadQuotaVariant value);

        /**
         * Visits the {@code llm_key_limit} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitLlmKeyLimit(RequestPayloadLlmKeyLimitVariant value);

        /**
         * Visits the {@code role_change} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRoleChange(RequestPayloadRoleChangeVariant value);

        /**
         * Visits the {@code service_account_access} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitServiceAccountAccess(RequestPayloadServiceAccountAccessVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown RequestPayload variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code RequestPayload}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RequestPayload fromJson(String json) {
        return Utils.parse(json, RequestPayload.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code permission} variant. */
    @JsonTypeName("permission")
    public static final class Permission extends RequestPayload {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RequestPayloadPermissionVariant data;

        private Permission() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Permission(RequestPayloadPermissionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Permission of(RequestPayloadPermissionVariant data) {
            return new Permission(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "permission";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RequestPayloadPermissionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Permission that = (Permission) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Permission{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPermission(data);
        }
    }

    /** The {@code approval_rule_change} variant. */
    @JsonTypeName("approval_rule_change")
    public static final class ApprovalRuleChange extends RequestPayload {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RequestPayloadApprovalRuleChangeVariant data;

        private ApprovalRuleChange() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ApprovalRuleChange(RequestPayloadApprovalRuleChangeVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ApprovalRuleChange of(RequestPayloadApprovalRuleChangeVariant data) {
            return new ApprovalRuleChange(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "approval_rule_change";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RequestPayloadApprovalRuleChangeVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ApprovalRuleChange that = (ApprovalRuleChange) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ApprovalRuleChange{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitApprovalRuleChange(data);
        }
    }

    /** The {@code feature} variant. */
    @JsonTypeName("feature")
    public static final class Feature extends RequestPayload {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RequestPayloadFeatureVariant data;

        private Feature() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Feature(RequestPayloadFeatureVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Feature of(RequestPayloadFeatureVariant data) {
            return new Feature(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "feature";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RequestPayloadFeatureVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Feature that = (Feature) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Feature{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFeature(data);
        }
    }

    /** The {@code quota} variant. */
    @JsonTypeName("quota")
    public static final class Quota extends RequestPayload {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RequestPayloadQuotaVariant data;

        private Quota() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Quota(RequestPayloadQuotaVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Quota of(RequestPayloadQuotaVariant data) {
            return new Quota(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "quota";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RequestPayloadQuotaVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Quota that = (Quota) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Quota{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitQuota(data);
        }
    }

    /** The {@code llm_key_limit} variant. */
    @JsonTypeName("llm_key_limit")
    public static final class LlmKeyLimit extends RequestPayload {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RequestPayloadLlmKeyLimitVariant data;

        private LlmKeyLimit() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public LlmKeyLimit(RequestPayloadLlmKeyLimitVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static LlmKeyLimit of(RequestPayloadLlmKeyLimitVariant data) {
            return new LlmKeyLimit(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "llm_key_limit";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RequestPayloadLlmKeyLimitVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            LlmKeyLimit that = (LlmKeyLimit) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "LlmKeyLimit{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitLlmKeyLimit(data);
        }
    }

    /** The {@code role_change} variant. */
    @JsonTypeName("role_change")
    public static final class RoleChange extends RequestPayload {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RequestPayloadRoleChangeVariant data;

        private RoleChange() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RoleChange(RequestPayloadRoleChangeVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RoleChange of(RequestPayloadRoleChangeVariant data) {
            return new RoleChange(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "role_change";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RequestPayloadRoleChangeVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RoleChange that = (RoleChange) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RoleChange{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRoleChange(data);
        }
    }

    /** The {@code service_account_access} variant. */
    @JsonTypeName("service_account_access")
    public static final class ServiceAccountAccess extends RequestPayload {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RequestPayloadServiceAccountAccessVariant data;

        private ServiceAccountAccess() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ServiceAccountAccess(RequestPayloadServiceAccountAccessVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ServiceAccountAccess of(RequestPayloadServiceAccountAccessVariant data) {
            return new ServiceAccountAccess(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "service_account_access";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RequestPayloadServiceAccountAccessVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ServiceAccountAccess that = (ServiceAccountAccess) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ServiceAccountAccess{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitServiceAccountAccess(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends RequestPayload {
        @JsonProperty("kind")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("kind")
        public String kind() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
