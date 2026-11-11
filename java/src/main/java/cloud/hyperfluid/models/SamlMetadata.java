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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What a SAML metadata document says about the provider, to prefill a form.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SamlMetadata {
    @JsonProperty("idp_entity_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> idpEntityId = JsonField.missing();

    @JsonProperty("name_id_format")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SamlNameIdFormat> nameIdFormat = JsonField.missing();

    @JsonProperty("signing_certificates")
    private List<String> signingCertificates;

    @JsonProperty("single_logout_service_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> singleLogoutServiceUrl = JsonField.missing();

    @JsonProperty("single_sign_on_service_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> singleSignOnServiceUrl = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SamlMetadata() {}

    private SamlMetadata(Builder builder) {
        this.idpEntityId = builder.idpEntityId;
        this.nameIdFormat = builder.nameIdFormat;
        this.signingCertificates = Utils.copyList(builder.signingCertificates);
        this.singleLogoutServiceUrl = builder.singleLogoutServiceUrl;
        this.singleSignOnServiceUrl = builder.singleSignOnServiceUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SamlMetadata}.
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
        builder.idpEntityId = idpEntityId;
        builder.nameIdFormat = nameIdFormat;
        builder.signingCertificates = Utils.mutableList(signingCertificates);
        builder.singleLogoutServiceUrl = singleLogoutServiceUrl;
        builder.singleSignOnServiceUrl = singleSignOnServiceUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code idp_entity_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> idpEntityId() {
        return idpEntityId.asOptional();
    }

    /**
     * The {@code name_id_format} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SamlNameIdFormat> nameIdFormat() {
        return nameIdFormat.asOptional();
    }

    /**
     * Base64 DER bodies.
     *
     * @return the value, never null
     */
    public List<String> signingCertificates() {
        return Utils.required(signingCertificates, "signing_certificates");
    }

    /**
     * The {@code single_logout_service_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> singleLogoutServiceUrl() {
        return singleLogoutServiceUrl.asOptional();
    }

    /**
     * The {@code single_sign_on_service_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> singleSignOnServiceUrl() {
        return singleSignOnServiceUrl.asOptional();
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
        SamlMetadata that = (SamlMetadata) o;
        return Objects.equals(idpEntityId, that.idpEntityId)
                && Objects.equals(nameIdFormat, that.nameIdFormat)
                && Objects.equals(signingCertificates, that.signingCertificates)
                && Objects.equals(singleLogoutServiceUrl, that.singleLogoutServiceUrl)
                && Objects.equals(singleSignOnServiceUrl, that.singleSignOnServiceUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                idpEntityId,
                nameIdFormat,
                signingCertificates,
                singleLogoutServiceUrl,
                singleSignOnServiceUrl,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SamlMetadata{"
                + "idpEntityId="
                + idpEntityId
                + ", nameIdFormat="
                + nameIdFormat
                + ", signingCertificates="
                + signingCertificates
                + ", singleLogoutServiceUrl="
                + singleLogoutServiceUrl
                + ", singleSignOnServiceUrl="
                + singleSignOnServiceUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SamlMetadata}. */
    public static final class Builder {
        private JsonField<String> idpEntityId = JsonField.missing();
        private JsonField<SamlNameIdFormat> nameIdFormat = JsonField.missing();
        private List<String> signingCertificates;
        private JsonField<String> singleLogoutServiceUrl = JsonField.missing();
        private JsonField<String> singleSignOnServiceUrl = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code idp_entity_id} property.
         *
         * @param idpEntityId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder idpEntityId(String idpEntityId) {
            this.idpEntityId = JsonField.ofNullable(idpEntityId);
            return this;
        }

        /**
         * The {@code name_id_format} property.
         *
         * @param nameIdFormat the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nameIdFormat(SamlNameIdFormat nameIdFormat) {
            this.nameIdFormat = JsonField.ofNullable(nameIdFormat);
            return this;
        }

        /**
         * Base64 DER bodies.
         *
         * @param signingCertificates the value
         * @return this builder
         */
        public Builder signingCertificates(List<String> signingCertificates) {
            this.signingCertificates = Utils.mutableList(signingCertificates);
            return this;
        }

        /**
         * Adds an item to {@code signing_certificates}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSigningCertificatesItem(String item) {
            if (this.signingCertificates == null) {
                this.signingCertificates = new ArrayList<>();
            }
            this.signingCertificates.add(item);
            return this;
        }

        /**
         * The {@code single_logout_service_url} property.
         *
         * @param singleLogoutServiceUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder singleLogoutServiceUrl(String singleLogoutServiceUrl) {
            this.singleLogoutServiceUrl = JsonField.ofNullable(singleLogoutServiceUrl);
            return this;
        }

        /**
         * The {@code single_sign_on_service_url} property.
         *
         * @param singleSignOnServiceUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder singleSignOnServiceUrl(String singleSignOnServiceUrl) {
            this.singleSignOnServiceUrl = JsonField.ofNullable(singleSignOnServiceUrl);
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
         * The {@code SamlMetadata}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SamlMetadata build() {
            Utils.checkRequired(signingCertificates, "signing_certificates");
            return new SamlMetadata(this);
        }
    }

    /**
     * Parse {@code json} as {@code SamlMetadata}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SamlMetadata fromJson(String json) {
        return Utils.parse(json, SamlMetadata.class);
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
