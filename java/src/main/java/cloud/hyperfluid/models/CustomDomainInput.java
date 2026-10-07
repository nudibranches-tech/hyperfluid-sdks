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
public final class CustomDomainInput {
    @JsonProperty("fqdn")
    private String fqdn;

    @JsonProperty("tls_mode")
    private CustomDomainTlsModeInput tlsMode;

    @JsonProperty("tls_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tlsSecretName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomDomainInput() {}

    private CustomDomainInput(Builder builder) {
        this.fqdn = builder.fqdn;
        this.tlsMode = builder.tlsMode;
        this.tlsSecretName = builder.tlsSecretName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomDomainInput}.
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
        builder.fqdn = fqdn;
        builder.tlsMode = tlsMode;
        builder.tlsSecretName = tlsSecretName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * FQDN to expose, e.g. <code>app.acme.com</code>.
     *
     * @return the value, never null
     */
    public String fqdn() {
        return Utils.required(fqdn, "fqdn");
    }

    /**
     * The {@code tls_mode} property.
     *
     * @return the value, never null
     */
    public CustomDomainTlsModeInput tlsMode() {
        return Utils.required(tlsMode, "tls_mode");
    }

    /**
     * Required when <code>tls_mode == "secret"</code>; ignored otherwise.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tlsSecretName() {
        return tlsSecretName.asOptional();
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
        CustomDomainInput that = (CustomDomainInput) o;
        return Objects.equals(fqdn, that.fqdn)
                && Objects.equals(tlsMode, that.tlsMode)
                && Objects.equals(tlsSecretName, that.tlsSecretName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fqdn, tlsMode, tlsSecretName, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomDomainInput{"
                + "fqdn="
                + fqdn
                + ", tlsMode="
                + tlsMode
                + ", tlsSecretName="
                + tlsSecretName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomDomainInput}. */
    public static final class Builder {
        private String fqdn;
        private CustomDomainTlsModeInput tlsMode;
        private JsonField<String> tlsSecretName = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * FQDN to expose, e.g. <code>app.acme.com</code>.
         *
         * @param fqdn the value
         * @return this builder
         */
        public Builder fqdn(String fqdn) {
            this.fqdn = fqdn;
            return this;
        }

        /**
         * The {@code tls_mode} property.
         *
         * @param tlsMode the value
         * @return this builder
         */
        public Builder tlsMode(CustomDomainTlsModeInput tlsMode) {
            this.tlsMode = tlsMode;
            return this;
        }

        /**
         * Required when <code>tls_mode == "secret"</code>; ignored otherwise.
         *
         * @param tlsSecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tlsSecretName(String tlsSecretName) {
            this.tlsSecretName = JsonField.ofNullable(tlsSecretName);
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
         * The {@code CustomDomainInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomDomainInput build() {
            Utils.checkRequired(fqdn, "fqdn");
            Utils.checkRequired(tlsMode, "tls_mode");
            return new CustomDomainInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomDomainInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CustomDomainInput fromJson(String json) {
        return Utils.parse(json, CustomDomainInput.class);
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
