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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomDomainAvailabilityResponse {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("dns_record")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomDomainDnsRecord> dnsRecord = JsonField.missing();

    @JsonProperty("fqdn")
    private String fqdn;

    @JsonProperty("holder")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomDomainHolder> holder = JsonField.missing();

    @JsonProperty("ownership_verified")
    private Boolean ownershipVerified;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("required_apex")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> requiredApex = JsonField.missing();

    @JsonProperty("verified_by_apex")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> verifiedByApex = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomDomainAvailabilityResponse() {}

    private CustomDomainAvailabilityResponse(Builder builder) {
        this.available = builder.available;
        this.dnsRecord = builder.dnsRecord;
        this.fqdn = builder.fqdn;
        this.holder = builder.holder;
        this.ownershipVerified = builder.ownershipVerified;
        this.reason = builder.reason;
        this.requiredApex = builder.requiredApex;
        this.verifiedByApex = builder.verifiedByApex;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomDomainAvailabilityResponse}.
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
        builder.available = available;
        builder.dnsRecord = dnsRecord;
        builder.fqdn = fqdn;
        builder.holder = holder;
        builder.ownershipVerified = ownershipVerified;
        builder.reason = reason;
        builder.requiredApex = requiredApex;
        builder.verifiedByApex = verifiedByApex;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * True when the FQDN is well-formed, unclaimed, and covered by a verified domain — i.e.
     * assigning it now would succeed.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * The {@code dns_record} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CustomDomainDnsRecord> dnsRecord() {
        return dnsRecord.asOptional();
    }

    /**
     * The normalised FQDN the rest of the response describes.
     *
     * @return the value, never null
     */
    public String fqdn() {
        return Utils.required(fqdn, "fqdn");
    }

    /**
     * The {@code holder} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CustomDomainHolder> holder() {
        return holder.asOptional();
    }

    /**
     * True when a <code>Verified</code> domain in this organization covers the FQDN.
     *
     * @return the value, never null
     */
    public Boolean ownershipVerified() {
        return Utils.required(ownershipVerified, "ownership_verified");
    }

    /**
     * Why the FQDN cannot be used, when <code>available</code> is false.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * Domain the organization needs to verify to use this FQDN, when it has not.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> requiredApex() {
        return requiredApex.asOptional();
    }

    /**
     * The verified domain covering the FQDN, when there is one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> verifiedByApex() {
        return verifiedByApex.asOptional();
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
        CustomDomainAvailabilityResponse that = (CustomDomainAvailabilityResponse) o;
        return Objects.equals(available, that.available)
                && Objects.equals(dnsRecord, that.dnsRecord)
                && Objects.equals(fqdn, that.fqdn)
                && Objects.equals(holder, that.holder)
                && Objects.equals(ownershipVerified, that.ownershipVerified)
                && Objects.equals(reason, that.reason)
                && Objects.equals(requiredApex, that.requiredApex)
                && Objects.equals(verifiedByApex, that.verifiedByApex)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                dnsRecord,
                fqdn,
                holder,
                ownershipVerified,
                reason,
                requiredApex,
                verifiedByApex,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomDomainAvailabilityResponse{"
                + "available="
                + available
                + ", dnsRecord="
                + dnsRecord
                + ", fqdn="
                + fqdn
                + ", holder="
                + holder
                + ", ownershipVerified="
                + ownershipVerified
                + ", reason="
                + reason
                + ", requiredApex="
                + requiredApex
                + ", verifiedByApex="
                + verifiedByApex
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomDomainAvailabilityResponse}. */
    public static final class Builder {
        private Boolean available;
        private JsonField<CustomDomainDnsRecord> dnsRecord = JsonField.missing();
        private String fqdn;
        private JsonField<CustomDomainHolder> holder = JsonField.missing();
        private Boolean ownershipVerified;
        private JsonField<String> reason = JsonField.missing();
        private JsonField<String> requiredApex = JsonField.missing();
        private JsonField<String> verifiedByApex = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * True when the FQDN is well-formed, unclaimed, and covered by a verified domain — i.e.
         * assigning it now would succeed.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * The {@code dns_record} property.
         *
         * @param dnsRecord the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dnsRecord(CustomDomainDnsRecord dnsRecord) {
            this.dnsRecord = JsonField.ofNullable(dnsRecord);
            return this;
        }

        /**
         * The normalised FQDN the rest of the response describes.
         *
         * @param fqdn the value
         * @return this builder
         */
        public Builder fqdn(String fqdn) {
            this.fqdn = fqdn;
            return this;
        }

        /**
         * The {@code holder} property.
         *
         * @param holder the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder holder(CustomDomainHolder holder) {
            this.holder = JsonField.ofNullable(holder);
            return this;
        }

        /**
         * True when a <code>Verified</code> domain in this organization covers the FQDN.
         *
         * @param ownershipVerified the value
         * @return this builder
         */
        public Builder ownershipVerified(Boolean ownershipVerified) {
            this.ownershipVerified = ownershipVerified;
            return this;
        }

        /**
         * Why the FQDN cannot be used, when <code>available</code> is false.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * Domain the organization needs to verify to use this FQDN, when it has not.
         *
         * @param requiredApex the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requiredApex(String requiredApex) {
            this.requiredApex = JsonField.ofNullable(requiredApex);
            return this;
        }

        /**
         * The verified domain covering the FQDN, when there is one.
         *
         * @param verifiedByApex the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder verifiedByApex(String verifiedByApex) {
            this.verifiedByApex = JsonField.ofNullable(verifiedByApex);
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
         * The {@code CustomDomainAvailabilityResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomDomainAvailabilityResponse build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(fqdn, "fqdn");
            Utils.checkRequired(ownershipVerified, "ownership_verified");
            return new CustomDomainAvailabilityResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomDomainAvailabilityResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CustomDomainAvailabilityResponse fromJson(String json) {
        return Utils.parse(json, CustomDomainAvailabilityResponse.class);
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
