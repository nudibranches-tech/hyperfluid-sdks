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
 * A SAML 2.0 upstream provider (Microsoft Entra ID, ADFS, Okta…).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SamlSettings {
    @JsonProperty("email_attribute")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> emailAttribute = JsonField.missing();

    @JsonProperty("first_name_attribute")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> firstNameAttribute = JsonField.missing();

    @JsonProperty("idp_entity_id")
    private String idpEntityId;

    @JsonProperty("last_name_attribute")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastNameAttribute = JsonField.missing();

    @JsonProperty("name_id_format")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SamlNameIdFormat> nameIdFormat = JsonField.missing();

    @JsonProperty("principal_attribute")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> principalAttribute = JsonField.missing();

    @JsonProperty("signing_certificates")
    private List<String> signingCertificates;

    @JsonProperty("single_logout_service_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> singleLogoutServiceUrl = JsonField.missing();

    @JsonProperty("single_sign_on_service_url")
    private String singleSignOnServiceUrl;

    @JsonProperty("sp_entity_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> spEntityId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SamlSettings() {}

    private SamlSettings(Builder builder) {
        this.emailAttribute = builder.emailAttribute;
        this.firstNameAttribute = builder.firstNameAttribute;
        this.idpEntityId = builder.idpEntityId;
        this.lastNameAttribute = builder.lastNameAttribute;
        this.nameIdFormat = builder.nameIdFormat;
        this.principalAttribute = builder.principalAttribute;
        this.signingCertificates = Utils.copyList(builder.signingCertificates);
        this.singleLogoutServiceUrl = builder.singleLogoutServiceUrl;
        this.singleSignOnServiceUrl = builder.singleSignOnServiceUrl;
        this.spEntityId = builder.spEntityId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SamlSettings}.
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
        builder.emailAttribute = emailAttribute;
        builder.firstNameAttribute = firstNameAttribute;
        builder.idpEntityId = idpEntityId;
        builder.lastNameAttribute = lastNameAttribute;
        builder.nameIdFormat = nameIdFormat;
        builder.principalAttribute = principalAttribute;
        builder.signingCertificates = Utils.mutableList(signingCertificates);
        builder.singleLogoutServiceUrl = singleLogoutServiceUrl;
        builder.singleSignOnServiceUrl = singleSignOnServiceUrl;
        builder.spEntityId = spEntityId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Assertion attribute imported as the user's email.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> emailAttribute() {
        return emailAttribute.asOptional();
    }

    /**
     * The {@code first_name_attribute} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> firstNameAttribute() {
        return firstNameAttribute.asOptional();
    }

    /**
     * The upstream provider's entity ID (Entra: <code>https://sts.windows.net/&lt;tenant&gt;/
     * </code>).
     *
     * @return the value, never null
     */
    public String idpEntityId() {
        return Utils.required(idpEntityId, "idp_entity_id");
    }

    /**
     * The {@code last_name_attribute} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastNameAttribute() {
        return lastNameAttribute.asOptional();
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
     * Assertion attribute identifying the user. Absent means the Subject NameID.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> principalAttribute() {
        return principalAttribute.asOptional();
    }

    /**
     * X.509 certificates the assertions are signed with, as PEM or base64 DER. At least one:
     * unsigned assertions are refused. Read back as base64 DER.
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
     * @return the value, never null
     */
    public String singleSignOnServiceUrl() {
        return Utils.required(singleSignOnServiceUrl, "single_sign_on_service_url");
    }

    /**
     * Entity ID presented to the provider. Absent means the organization realm's issuer URL (<code>
     * &lt;keycloak&gt;/realms/&lt;organization&gt;</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> spEntityId() {
        return spEntityId.asOptional();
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
        SamlSettings that = (SamlSettings) o;
        return Objects.equals(emailAttribute, that.emailAttribute)
                && Objects.equals(firstNameAttribute, that.firstNameAttribute)
                && Objects.equals(idpEntityId, that.idpEntityId)
                && Objects.equals(lastNameAttribute, that.lastNameAttribute)
                && Objects.equals(nameIdFormat, that.nameIdFormat)
                && Objects.equals(principalAttribute, that.principalAttribute)
                && Objects.equals(signingCertificates, that.signingCertificates)
                && Objects.equals(singleLogoutServiceUrl, that.singleLogoutServiceUrl)
                && Objects.equals(singleSignOnServiceUrl, that.singleSignOnServiceUrl)
                && Objects.equals(spEntityId, that.spEntityId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                emailAttribute,
                firstNameAttribute,
                idpEntityId,
                lastNameAttribute,
                nameIdFormat,
                principalAttribute,
                signingCertificates,
                singleLogoutServiceUrl,
                singleSignOnServiceUrl,
                spEntityId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SamlSettings{"
                + "emailAttribute="
                + emailAttribute
                + ", firstNameAttribute="
                + firstNameAttribute
                + ", idpEntityId="
                + idpEntityId
                + ", lastNameAttribute="
                + lastNameAttribute
                + ", nameIdFormat="
                + nameIdFormat
                + ", principalAttribute="
                + principalAttribute
                + ", signingCertificates="
                + signingCertificates
                + ", singleLogoutServiceUrl="
                + singleLogoutServiceUrl
                + ", singleSignOnServiceUrl="
                + singleSignOnServiceUrl
                + ", spEntityId="
                + spEntityId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SamlSettings}. */
    public static final class Builder {
        private JsonField<String> emailAttribute = JsonField.missing();
        private JsonField<String> firstNameAttribute = JsonField.missing();
        private String idpEntityId;
        private JsonField<String> lastNameAttribute = JsonField.missing();
        private JsonField<SamlNameIdFormat> nameIdFormat = JsonField.missing();
        private JsonField<String> principalAttribute = JsonField.missing();
        private List<String> signingCertificates;
        private JsonField<String> singleLogoutServiceUrl = JsonField.missing();
        private String singleSignOnServiceUrl;
        private JsonField<String> spEntityId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Assertion attribute imported as the user's email.
         *
         * @param emailAttribute the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder emailAttribute(String emailAttribute) {
            this.emailAttribute = JsonField.ofNullable(emailAttribute);
            return this;
        }

        /**
         * The {@code first_name_attribute} property.
         *
         * @param firstNameAttribute the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder firstNameAttribute(String firstNameAttribute) {
            this.firstNameAttribute = JsonField.ofNullable(firstNameAttribute);
            return this;
        }

        /**
         * The upstream provider's entity ID (Entra: <code>https://sts.windows.net/&lt;tenant&gt;/
         * </code>).
         *
         * @param idpEntityId the value
         * @return this builder
         */
        public Builder idpEntityId(String idpEntityId) {
            this.idpEntityId = idpEntityId;
            return this;
        }

        /**
         * The {@code last_name_attribute} property.
         *
         * @param lastNameAttribute the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastNameAttribute(String lastNameAttribute) {
            this.lastNameAttribute = JsonField.ofNullable(lastNameAttribute);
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
         * Assertion attribute identifying the user. Absent means the Subject NameID.
         *
         * @param principalAttribute the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principalAttribute(String principalAttribute) {
            this.principalAttribute = JsonField.ofNullable(principalAttribute);
            return this;
        }

        /**
         * X.509 certificates the assertions are signed with, as PEM or base64 DER. At least one:
         * unsigned assertions are refused. Read back as base64 DER.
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
         * @param singleSignOnServiceUrl the value
         * @return this builder
         */
        public Builder singleSignOnServiceUrl(String singleSignOnServiceUrl) {
            this.singleSignOnServiceUrl = singleSignOnServiceUrl;
            return this;
        }

        /**
         * Entity ID presented to the provider. Absent means the organization realm's issuer URL (
         * <code>&lt;keycloak&gt;/realms/&lt;organization&gt;</code>).
         *
         * @param spEntityId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder spEntityId(String spEntityId) {
            this.spEntityId = JsonField.ofNullable(spEntityId);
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
         * The {@code SamlSettings}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SamlSettings build() {
            Utils.checkRequired(idpEntityId, "idp_entity_id");
            Utils.checkRequired(signingCertificates, "signing_certificates");
            Utils.checkRequired(singleSignOnServiceUrl, "single_sign_on_service_url");
            return new SamlSettings(this);
        }
    }

    /**
     * Parse {@code json} as {@code SamlSettings}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SamlSettings fromJson(String json) {
        return Utils.parse(json, SamlSettings.class);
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
