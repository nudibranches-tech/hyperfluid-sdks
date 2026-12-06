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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * A request-born grant of a service account was removed because its sponsor does not hold the
 * access it gives (ADR-0077 cycle 2, B18).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SponsoredAccessRemovedLog {
    @JsonProperty("grant_ids")
    private List<UUID> grantIds;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("service_account_id")
    private UUID serviceAccountId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SponsoredAccessRemovedLog() {}

    private SponsoredAccessRemovedLog(Builder builder) {
        this.grantIds = Utils.copyList(builder.grantIds);
        this.organizationId = builder.organizationId;
        this.reason = builder.reason;
        this.serviceAccountId = builder.serviceAccountId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SponsoredAccessRemovedLog}.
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
        builder.grantIds = Utils.mutableList(grantIds);
        builder.organizationId = organizationId;
        builder.reason = reason;
        builder.serviceAccountId = serviceAccountId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code grant_ids} property.
     *
     * @return the value, never null
     */
    public List<UUID> grantIds() {
        return Utils.required(grantIds, "grant_ids");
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
     * <code>sponsor_changed</code>: the new sponsor does not hold it. <code>sponsor_no_longer_holds
     * </code>: the sponsor lost it. <code>sponsor_gone</code>: the sponsor left and the access is
     * sensitive. <code>sponsor_gone_grace_over</code>: the sponsor left and 14 days went by.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The {@code service_account_id} property.
     *
     * @return the value, never null
     */
    public UUID serviceAccountId() {
        return Utils.required(serviceAccountId, "service_account_id");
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
        SponsoredAccessRemovedLog that = (SponsoredAccessRemovedLog) o;
        return Objects.equals(grantIds, that.grantIds)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(reason, that.reason)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                grantIds, organizationId, reason, serviceAccountId, additionalProperties);
    }

    @Override
    public String toString() {
        return "SponsoredAccessRemovedLog{"
                + "grantIds="
                + grantIds
                + ", organizationId="
                + organizationId
                + ", reason="
                + reason
                + ", serviceAccountId="
                + serviceAccountId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SponsoredAccessRemovedLog}. */
    public static final class Builder {
        private List<UUID> grantIds;
        private UUID organizationId;
        private String reason;
        private UUID serviceAccountId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code grant_ids} property.
         *
         * @param grantIds the value
         * @return this builder
         */
        public Builder grantIds(List<UUID> grantIds) {
            this.grantIds = Utils.mutableList(grantIds);
            return this;
        }

        /**
         * Adds an item to {@code grant_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantIdsItem(UUID item) {
            if (this.grantIds == null) {
                this.grantIds = new ArrayList<>();
            }
            this.grantIds.add(item);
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
         * <code>sponsor_changed</code>: the new sponsor does not hold it. <code>
         * sponsor_no_longer_holds</code>: the sponsor lost it. <code>sponsor_gone</code>: the
         * sponsor left and the access is sensitive. <code>sponsor_gone_grace_over</code>: the
         * sponsor left and 14 days went by.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code service_account_id} property.
         *
         * @param serviceAccountId the value
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = serviceAccountId;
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
         * The {@code SponsoredAccessRemovedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SponsoredAccessRemovedLog build() {
            Utils.checkRequired(grantIds, "grant_ids");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(serviceAccountId, "service_account_id");
            return new SponsoredAccessRemovedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code SponsoredAccessRemovedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SponsoredAccessRemovedLog fromJson(String json) {
        return Utils.parse(json, SponsoredAccessRemovedLog.class);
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
