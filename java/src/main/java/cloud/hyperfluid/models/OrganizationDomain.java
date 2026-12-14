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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrganizationDomain {
    @JsonProperty("name")
    private String name;

    @JsonProperty("verification_record_name")
    private String verificationRecordName;

    @JsonProperty("verification_record_value")
    private String verificationRecordValue;

    @JsonProperty("verified")
    private Boolean verified;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrganizationDomain() {}

    private OrganizationDomain(Builder builder) {
        this.name = builder.name;
        this.verificationRecordName = builder.verificationRecordName;
        this.verificationRecordValue = builder.verificationRecordValue;
        this.verified = builder.verified;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrganizationDomain}.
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
        builder.name = name;
        builder.verificationRecordName = verificationRecordName;
        builder.verificationRecordValue = verificationRecordValue;
        builder.verified = verified;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * DNS TXT record proving the domain: name and value to publish.
     *
     * @return the value, never null
     */
    public String verificationRecordName() {
        return Utils.required(verificationRecordName, "verification_record_name");
    }

    /**
     * The {@code verification_record_value} property.
     *
     * @return the value, never null
     */
    public String verificationRecordValue() {
        return Utils.required(verificationRecordValue, "verification_record_value");
    }

    /**
     * The {@code verified} property.
     *
     * @return the value, never null
     */
    public Boolean verified() {
        return Utils.required(verified, "verified");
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
        OrganizationDomain that = (OrganizationDomain) o;
        return Objects.equals(name, that.name)
                && Objects.equals(verificationRecordName, that.verificationRecordName)
                && Objects.equals(verificationRecordValue, that.verificationRecordValue)
                && Objects.equals(verified, that.verified)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                name,
                verificationRecordName,
                verificationRecordValue,
                verified,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrganizationDomain{"
                + "name="
                + name
                + ", verificationRecordName="
                + verificationRecordName
                + ", verificationRecordValue="
                + verificationRecordValue
                + ", verified="
                + verified
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrganizationDomain}. */
    public static final class Builder {
        private String name;
        private String verificationRecordName;
        private String verificationRecordValue;
        private Boolean verified;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * DNS TXT record proving the domain: name and value to publish.
         *
         * @param verificationRecordName the value
         * @return this builder
         */
        public Builder verificationRecordName(String verificationRecordName) {
            this.verificationRecordName = verificationRecordName;
            return this;
        }

        /**
         * The {@code verification_record_value} property.
         *
         * @param verificationRecordValue the value
         * @return this builder
         */
        public Builder verificationRecordValue(String verificationRecordValue) {
            this.verificationRecordValue = verificationRecordValue;
            return this;
        }

        /**
         * The {@code verified} property.
         *
         * @param verified the value
         * @return this builder
         */
        public Builder verified(Boolean verified) {
            this.verified = verified;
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
         * The {@code OrganizationDomain}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrganizationDomain build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(verificationRecordName, "verification_record_name");
            Utils.checkRequired(verificationRecordValue, "verification_record_value");
            Utils.checkRequired(verified, "verified");
            return new OrganizationDomain(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrganizationDomain}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrganizationDomain fromJson(String json) {
        return Utils.parse(json, OrganizationDomain.class);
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
