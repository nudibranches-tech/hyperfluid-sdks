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
 * The sponsor of a service account is gone (no user, no longer a member) or no longer holds <code>
 * service_account:update</code> on it (ADR-0077 cycle 2, B20). One record per account, when the
 * sponsor watch first notices.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceAccountSponsorLostLog {
    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("service_account_id")
    private UUID serviceAccountId;

    @JsonProperty("sponsor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> sponsorId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceAccountSponsorLostLog() {}

    private ServiceAccountSponsorLostLog(Builder builder) {
        this.organizationId = builder.organizationId;
        this.reason = builder.reason;
        this.serviceAccountId = builder.serviceAccountId;
        this.sponsorId = builder.sponsorId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceAccountSponsorLostLog}.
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
        builder.organizationId = organizationId;
        builder.reason = reason;
        builder.serviceAccountId = serviceAccountId;
        builder.sponsorId = sponsorId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * <code>no_sponsor</code>, <code>left_organization</code> or <code>cannot_update_account</code>
     * .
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
     * The sponsor who was lost; absent when the user row is gone.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> sponsorId() {
        return sponsorId.asOptional();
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
        ServiceAccountSponsorLostLog that = (ServiceAccountSponsorLostLog) o;
        return Objects.equals(organizationId, that.organizationId)
                && Objects.equals(reason, that.reason)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(sponsorId, that.sponsorId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                organizationId, reason, serviceAccountId, sponsorId, additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceAccountSponsorLostLog{"
                + "organizationId="
                + organizationId
                + ", reason="
                + reason
                + ", serviceAccountId="
                + serviceAccountId
                + ", sponsorId="
                + sponsorId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceAccountSponsorLostLog}. */
    public static final class Builder {
        private UUID organizationId;
        private String reason;
        private UUID serviceAccountId;
        private JsonField<UUID> sponsorId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * <code>no_sponsor</code>, <code>left_organization</code> or <code>cannot_update_account
         * </code>.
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
         * The sponsor who was lost; absent when the user row is gone.
         *
         * @param sponsorId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sponsorId(UUID sponsorId) {
            this.sponsorId = JsonField.ofNullable(sponsorId);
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
         * The {@code ServiceAccountSponsorLostLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceAccountSponsorLostLog build() {
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(serviceAccountId, "service_account_id");
            return new ServiceAccountSponsorLostLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceAccountSponsorLostLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceAccountSponsorLostLog fromJson(String json) {
        return Utils.parse(json, ServiceAccountSponsorLostLog.class);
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
