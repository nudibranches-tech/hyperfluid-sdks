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
import java.util.UUID;

/**
 * The sponsor of a service account changed (ADR-0077 cycle 2, B18).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceAccountSponsorChangedLog {
    @JsonProperty("changed_by")
    private String changedBy;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("previous_sponsor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> previousSponsorId = JsonField.missing();

    @JsonProperty("removed_grants")
    private Integer removedGrants;

    @JsonProperty("service_account_id")
    private UUID serviceAccountId;

    @JsonProperty("sponsor_id")
    private UUID sponsorId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceAccountSponsorChangedLog() {}

    private ServiceAccountSponsorChangedLog(Builder builder) {
        this.changedBy = builder.changedBy;
        this.organizationId = builder.organizationId;
        this.previousSponsorId = builder.previousSponsorId;
        this.removedGrants = builder.removedGrants;
        this.serviceAccountId = builder.serviceAccountId;
        this.sponsorId = builder.sponsorId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceAccountSponsorChangedLog}.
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
        builder.changedBy = changedBy;
        builder.organizationId = organizationId;
        builder.previousSponsorId = previousSponsorId;
        builder.removedGrants = removedGrants;
        builder.serviceAccountId = serviceAccountId;
        builder.sponsorId = sponsorId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>user:&lt;id&gt;</code> or <code>service_account:&lt;id&gt;</code> of whoever made the
     * change.
     *
     * @return the value, never null
     */
    public String changedBy() {
        return Utils.required(changedBy, "changed_by");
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
     * The sponsor before, absent when the account had none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> previousSponsorId() {
        return previousSponsorId.asOptional();
    }

    /**
     * Request-born grants of the account the new sponsor does not hold, which the change removed.
     *
     * @return the value, never null
     */
    public Integer removedGrants() {
        return Utils.required(removedGrants, "removed_grants");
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
     * The sponsor after.
     *
     * @return the value, never null
     */
    public UUID sponsorId() {
        return Utils.required(sponsorId, "sponsor_id");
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
        ServiceAccountSponsorChangedLog that = (ServiceAccountSponsorChangedLog) o;
        return Objects.equals(changedBy, that.changedBy)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(previousSponsorId, that.previousSponsorId)
                && Objects.equals(removedGrants, that.removedGrants)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(sponsorId, that.sponsorId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                changedBy,
                organizationId,
                previousSponsorId,
                removedGrants,
                serviceAccountId,
                sponsorId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceAccountSponsorChangedLog{"
                + "changedBy="
                + changedBy
                + ", organizationId="
                + organizationId
                + ", previousSponsorId="
                + previousSponsorId
                + ", removedGrants="
                + removedGrants
                + ", serviceAccountId="
                + serviceAccountId
                + ", sponsorId="
                + sponsorId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceAccountSponsorChangedLog}. */
    public static final class Builder {
        private String changedBy;
        private UUID organizationId;
        private JsonField<UUID> previousSponsorId = JsonField.missing();
        private Integer removedGrants;
        private UUID serviceAccountId;
        private UUID sponsorId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>user:&lt;id&gt;</code> or <code>service_account:&lt;id&gt;</code> of whoever made
         * the change.
         *
         * @param changedBy the value
         * @return this builder
         */
        public Builder changedBy(String changedBy) {
            this.changedBy = changedBy;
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
         * The sponsor before, absent when the account had none.
         *
         * @param previousSponsorId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previousSponsorId(UUID previousSponsorId) {
            this.previousSponsorId = JsonField.ofNullable(previousSponsorId);
            return this;
        }

        /**
         * Request-born grants of the account the new sponsor does not hold, which the change
         * removed.
         *
         * @param removedGrants the value
         * @return this builder
         */
        public Builder removedGrants(Integer removedGrants) {
            this.removedGrants = removedGrants;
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
         * The sponsor after.
         *
         * @param sponsorId the value
         * @return this builder
         */
        public Builder sponsorId(UUID sponsorId) {
            this.sponsorId = sponsorId;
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
         * The {@code ServiceAccountSponsorChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceAccountSponsorChangedLog build() {
            Utils.checkRequired(changedBy, "changed_by");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(removedGrants, "removed_grants");
            Utils.checkRequired(serviceAccountId, "service_account_id");
            Utils.checkRequired(sponsorId, "sponsor_id");
            return new ServiceAccountSponsorChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceAccountSponsorChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceAccountSponsorChangedLog fromJson(String json) {
        return Utils.parse(json, ServiceAccountSponsorChangedLog.class);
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
