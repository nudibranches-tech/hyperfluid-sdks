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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HarborStorageBindingView {
    @JsonProperty("conditions")
    private List<ConditionView> conditions;

    @JsonProperty("harbor_slug")
    private String harborSlug;

    @JsonProperty("last_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastMessage = JsonField.missing();

    @JsonProperty("last_transition_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastTransitionTime = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("owner_credentials_secret_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ownerCredentialsSecretRef = JsonField.missing();

    @JsonProperty("owner_user_ensured")
    private Boolean ownerUserEnsured;

    @JsonProperty("quota_gb")
    private Integer quotaGb;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("rgw_user")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rgwUser = JsonField.missing();

    @JsonProperty("sts_role_arn")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> stsRoleArn = JsonField.missing();

    @JsonProperty("tenant")
    private String tenant;

    @JsonProperty("tenant_ensured")
    private Boolean tenantEnsured;

    @JsonProperty("zone_id")
    private String zoneId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HarborStorageBindingView() {}

    private HarborStorageBindingView(Builder builder) {
        this.conditions = Utils.copyList(builder.conditions);
        this.harborSlug = builder.harborSlug;
        this.lastMessage = builder.lastMessage;
        this.lastTransitionTime = builder.lastTransitionTime;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.ownerCredentialsSecretRef = builder.ownerCredentialsSecretRef;
        this.ownerUserEnsured = builder.ownerUserEnsured;
        this.quotaGb = builder.quotaGb;
        this.ready = builder.ready;
        this.rgwUser = builder.rgwUser;
        this.stsRoleArn = builder.stsRoleArn;
        this.tenant = builder.tenant;
        this.tenantEnsured = builder.tenantEnsured;
        this.zoneId = builder.zoneId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HarborStorageBindingView}.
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
        builder.conditions = Utils.mutableList(conditions);
        builder.harborSlug = harborSlug;
        builder.lastMessage = lastMessage;
        builder.lastTransitionTime = lastTransitionTime;
        builder.name = name;
        builder.namespace = namespace;
        builder.ownerCredentialsSecretRef = ownerCredentialsSecretRef;
        builder.ownerUserEnsured = ownerUserEnsured;
        builder.quotaGb = quotaGb;
        builder.ready = ready;
        builder.rgwUser = rgwUser;
        builder.stsRoleArn = stsRoleArn;
        builder.tenant = tenant;
        builder.tenantEnsured = tenantEnsured;
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Full set of <code>.status.conditions</code> from the HarborStorageBinding CRD, surfaced to
     * the UI so operators can see per-subsystem state (OrgStorageReady, TenantEnsured,
     * OwnerUserEnsured, StsRoleReady, OwnerIamCapsRevoked).
     *
     * @return the value, empty when unset
     */
    public Optional<List<ConditionView>> conditions() {
        return Optional.ofNullable(conditions);
    }

    /**
     * The {@code harbor_slug} property.
     *
     * @return the value, never null
     */
    public String harborSlug() {
        return Utils.required(harborSlug, "harbor_slug");
    }

    /**
     * The {@code last_message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastMessage() {
        return lastMessage.asOptional();
    }

    /**
     * The {@code last_transition_time} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastTransitionTime() {
        return lastTransitionTime.asOptional();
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
     * The {@code namespace} property.
     *
     * @return the value, never null
     */
    public String namespace() {
        return Utils.required(namespace, "namespace");
    }

    /**
     * The {@code owner_credentials_secret_ref} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ownerCredentialsSecretRef() {
        return ownerCredentialsSecretRef.asOptional();
    }

    /**
     * The {@code owner_user_ensured} property.
     *
     * @return the value, never null
     */
    public Boolean ownerUserEnsured() {
        return Utils.required(ownerUserEnsured, "owner_user_ensured");
    }

    /**
     * The {@code quota_gb} property.
     *
     * @return the value, never null
     */
    public Integer quotaGb() {
        return Utils.required(quotaGb, "quota_gb");
    }

    /**
     * The {@code ready} property.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code rgw_user} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rgwUser() {
        return rgwUser.asOptional();
    }

    /**
     * ARN of the per-Harbor STS IAM role registered in RGW. The console uses this to call <code>
     * AssumeRoleWithWebIdentity</code> on behalf of users; surfacing it makes "is STS ready?"
     * trivially diagnosable from the UI.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> stsRoleArn() {
        return stsRoleArn.asOptional();
    }

    /**
     * The {@code tenant} property.
     *
     * @return the value, never null
     */
    public String tenant() {
        return Utils.required(tenant, "tenant");
    }

    /**
     * The {@code tenant_ensured} property.
     *
     * @return the value, never null
     */
    public Boolean tenantEnsured() {
        return Utils.required(tenantEnsured, "tenant_ensured");
    }

    /**
     * Storage zone this tenant lives in (<code>"default"</code> for the primary).
     *
     * @return the value, never null
     */
    public String zoneId() {
        return Utils.required(zoneId, "zone_id");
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
        HarborStorageBindingView that = (HarborStorageBindingView) o;
        return Objects.equals(conditions, that.conditions)
                && Objects.equals(harborSlug, that.harborSlug)
                && Objects.equals(lastMessage, that.lastMessage)
                && Objects.equals(lastTransitionTime, that.lastTransitionTime)
                && Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(ownerCredentialsSecretRef, that.ownerCredentialsSecretRef)
                && Objects.equals(ownerUserEnsured, that.ownerUserEnsured)
                && Objects.equals(quotaGb, that.quotaGb)
                && Objects.equals(ready, that.ready)
                && Objects.equals(rgwUser, that.rgwUser)
                && Objects.equals(stsRoleArn, that.stsRoleArn)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(tenantEnsured, that.tenantEnsured)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                conditions,
                harborSlug,
                lastMessage,
                lastTransitionTime,
                name,
                namespace,
                ownerCredentialsSecretRef,
                ownerUserEnsured,
                quotaGb,
                ready,
                rgwUser,
                stsRoleArn,
                tenant,
                tenantEnsured,
                zoneId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HarborStorageBindingView{"
                + "conditions="
                + conditions
                + ", harborSlug="
                + harborSlug
                + ", lastMessage="
                + lastMessage
                + ", lastTransitionTime="
                + lastTransitionTime
                + ", name="
                + name
                + ", namespace="
                + namespace
                + ", ownerCredentialsSecretRef="
                + ownerCredentialsSecretRef
                + ", ownerUserEnsured="
                + ownerUserEnsured
                + ", quotaGb="
                + quotaGb
                + ", ready="
                + ready
                + ", rgwUser="
                + rgwUser
                + ", stsRoleArn="
                + stsRoleArn
                + ", tenant="
                + tenant
                + ", tenantEnsured="
                + tenantEnsured
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HarborStorageBindingView}. */
    public static final class Builder {
        private List<ConditionView> conditions;
        private String harborSlug;
        private JsonField<String> lastMessage = JsonField.missing();
        private JsonField<OffsetDateTime> lastTransitionTime = JsonField.missing();
        private String name;
        private String namespace;
        private JsonField<String> ownerCredentialsSecretRef = JsonField.missing();
        private Boolean ownerUserEnsured;
        private Integer quotaGb;
        private Boolean ready;
        private JsonField<String> rgwUser = JsonField.missing();
        private JsonField<String> stsRoleArn = JsonField.missing();
        private String tenant;
        private Boolean tenantEnsured;
        private String zoneId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Full set of <code>.status.conditions</code> from the HarborStorageBinding CRD, surfaced
         * to the UI so operators can see per-subsystem state (OrgStorageReady, TenantEnsured,
         * OwnerUserEnsured, StsRoleReady, OwnerIamCapsRevoked).
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(List<ConditionView> conditions) {
            this.conditions = Utils.mutableList(conditions);
            return this;
        }

        /**
         * Adds an item to {@code conditions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConditionsItem(ConditionView item) {
            if (this.conditions == null) {
                this.conditions = new ArrayList<>();
            }
            this.conditions.add(item);
            return this;
        }

        /**
         * The {@code harbor_slug} property.
         *
         * @param harborSlug the value
         * @return this builder
         */
        public Builder harborSlug(String harborSlug) {
            this.harborSlug = harborSlug;
            return this;
        }

        /**
         * The {@code last_message} property.
         *
         * @param lastMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastMessage(String lastMessage) {
            this.lastMessage = JsonField.ofNullable(lastMessage);
            return this;
        }

        /**
         * The {@code last_transition_time} property.
         *
         * @param lastTransitionTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastTransitionTime(OffsetDateTime lastTransitionTime) {
            this.lastTransitionTime = JsonField.ofNullable(lastTransitionTime);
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
         * The {@code owner_credentials_secret_ref} property.
         *
         * @param ownerCredentialsSecretRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerCredentialsSecretRef(String ownerCredentialsSecretRef) {
            this.ownerCredentialsSecretRef = JsonField.ofNullable(ownerCredentialsSecretRef);
            return this;
        }

        /**
         * The {@code owner_user_ensured} property.
         *
         * @param ownerUserEnsured the value
         * @return this builder
         */
        public Builder ownerUserEnsured(Boolean ownerUserEnsured) {
            this.ownerUserEnsured = ownerUserEnsured;
            return this;
        }

        /**
         * The {@code quota_gb} property.
         *
         * @param quotaGb the value
         * @return this builder
         */
        public Builder quotaGb(Integer quotaGb) {
            this.quotaGb = quotaGb;
            return this;
        }

        /**
         * The {@code ready} property.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code rgw_user} property.
         *
         * @param rgwUser the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rgwUser(String rgwUser) {
            this.rgwUser = JsonField.ofNullable(rgwUser);
            return this;
        }

        /**
         * ARN of the per-Harbor STS IAM role registered in RGW. The console uses this to call
         * <code>AssumeRoleWithWebIdentity</code> on behalf of users; surfacing it makes "is STS
         * ready?" trivially diagnosable from the UI.
         *
         * @param stsRoleArn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stsRoleArn(String stsRoleArn) {
            this.stsRoleArn = JsonField.ofNullable(stsRoleArn);
            return this;
        }

        /**
         * The {@code tenant} property.
         *
         * @param tenant the value
         * @return this builder
         */
        public Builder tenant(String tenant) {
            this.tenant = tenant;
            return this;
        }

        /**
         * The {@code tenant_ensured} property.
         *
         * @param tenantEnsured the value
         * @return this builder
         */
        public Builder tenantEnsured(Boolean tenantEnsured) {
            this.tenantEnsured = tenantEnsured;
            return this;
        }

        /**
         * Storage zone this tenant lives in (<code>"default"</code> for the primary).
         *
         * @param zoneId the value
         * @return this builder
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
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
         * The {@code HarborStorageBindingView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HarborStorageBindingView build() {
            Utils.checkRequired(harborSlug, "harbor_slug");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(namespace, "namespace");
            Utils.checkRequired(ownerUserEnsured, "owner_user_ensured");
            Utils.checkRequired(quotaGb, "quota_gb");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(tenant, "tenant");
            Utils.checkRequired(tenantEnsured, "tenant_ensured");
            Utils.checkRequired(zoneId, "zone_id");
            return new HarborStorageBindingView(this);
        }
    }

    /**
     * Parse {@code json} as {@code HarborStorageBindingView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HarborStorageBindingView fromJson(String json) {
        return Utils.parse(json, HarborStorageBindingView.class);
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
