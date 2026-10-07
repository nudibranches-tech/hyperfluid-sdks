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

/**
 * SharePoint source configuration.
 *
 * <p>The connector authenticates as an Entra ID (Azure AD) **application**, not as a user: the
 * client-credentials grant against the tenant's token endpoint, exchanged for a Microsoft Graph
 * token. That is the only shape that survives an unattended nightly run, since it involves no
 * refresh token to expire and no user whose password rotation stops the pipeline.
 *
 * <p>The app registration needs the <code>Sites.Read.All</code> application permission with tenant
 * admin consent — or, better scoped, <code>Sites.Selected</code> plus a per-site grant on just the
 * libraries being ingested.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SharePointSourceConfig {
    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("client_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientSecret = JsonField.missing();

    @JsonProperty("client_secret_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SecretRef> clientSecretSecret = JsonField.missing();

    @JsonProperty("drive_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> driveName = JsonField.missing();

    @JsonProperty("prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prefix = JsonField.missing();

    @JsonProperty("site_url")
    private String siteUrl;

    @JsonProperty("tenant_id")
    private String tenantId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SharePointSourceConfig() {}

    private SharePointSourceConfig(Builder builder) {
        this.clientId = builder.clientId;
        this.clientSecret = builder.clientSecret;
        this.clientSecretSecret = builder.clientSecretSecret;
        this.driveName = builder.driveName;
        this.prefix = builder.prefix;
        this.siteUrl = builder.siteUrl;
        this.tenantId = builder.tenantId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SharePointSourceConfig}.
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
        builder.clientId = clientId;
        builder.clientSecret = clientSecret;
        builder.clientSecretSecret = clientSecretSecret;
        builder.driveName = driveName;
        builder.prefix = prefix;
        builder.siteUrl = siteUrl;
        builder.tenantId = tenantId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Application (client) ID of the app registration.
     *
     * @return the value, never null
     */
    public String clientId() {
        return Utils.required(clientId, "client_id");
    }

    /**
     * The application's client secret, as a literal.
     *
     * <p>Optional, and mutually exclusive with <code>client_secret_secret</code>: exactly one of
     * the two is required. Present at all only so a caller with no secret manager entry can still
     * create a connector; the reference form is the one the console sends, and the only one that
     * keeps the credential out of the pipeline document.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientSecret() {
        return clientSecret.asOptional();
    }

    /**
     * The {@code client_secret_secret} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SecretRef> clientSecretSecret() {
        return clientSecretSecret.asOptional();
    }

    /**
     * Document library to ingest, by its display name ("Documents", "Dossiers patients"). Omit it
     * for the site's default library.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> driveName() {
        return driveName.asOptional();
    }

    /**
     * Folder path within the library, e.g. <code>"Imagerie/2026"</code>. Omit it for the whole
     * library.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prefix() {
        return prefix.asOptional();
    }

    /**
     * The site to read, as its browser URL: <code>https://contoso.sharepoint.com/sites/Documents
     * </code>.
     *
     * <p>Taken as a URL rather than a Graph site id because the URL is what a user can copy out of
     * their address bar, and the id is what no one can find. The connector resolves one to the
     * other at run time.
     *
     * @return the value, never null
     */
    public String siteUrl() {
        return Utils.required(siteUrl, "site_url");
    }

    /**
     * Entra ID tenant, as a GUID or a verified domain (<code>contoso.onmicrosoft.com</code>).
     *
     * @return the value, never null
     */
    public String tenantId() {
        return Utils.required(tenantId, "tenant_id");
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
        SharePointSourceConfig that = (SharePointSourceConfig) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(clientSecret, that.clientSecret)
                && Objects.equals(clientSecretSecret, that.clientSecretSecret)
                && Objects.equals(driveName, that.driveName)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(siteUrl, that.siteUrl)
                && Objects.equals(tenantId, that.tenantId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientId,
                clientSecret,
                clientSecretSecret,
                driveName,
                prefix,
                siteUrl,
                tenantId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SharePointSourceConfig{"
                + "clientId="
                + clientId
                + ", clientSecret="
                + clientSecret
                + ", clientSecretSecret="
                + clientSecretSecret
                + ", driveName="
                + driveName
                + ", prefix="
                + prefix
                + ", siteUrl="
                + siteUrl
                + ", tenantId="
                + tenantId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SharePointSourceConfig}. */
    public static final class Builder {
        private String clientId;
        private JsonField<String> clientSecret = JsonField.missing();
        private JsonField<SecretRef> clientSecretSecret = JsonField.missing();
        private JsonField<String> driveName = JsonField.missing();
        private JsonField<String> prefix = JsonField.missing();
        private String siteUrl;
        private String tenantId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Application (client) ID of the app registration.
         *
         * @param clientId the value
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        /**
         * The application's client secret, as a literal.
         *
         * <p>Optional, and mutually exclusive with <code>client_secret_secret</code>: exactly one
         * of the two is required. Present at all only so a caller with no secret manager entry can
         * still create a connector; the reference form is the one the console sends, and the only
         * one that keeps the credential out of the pipeline document.
         *
         * @param clientSecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientSecret(String clientSecret) {
            this.clientSecret = JsonField.ofNullable(clientSecret);
            return this;
        }

        /**
         * The {@code client_secret_secret} property.
         *
         * @param clientSecretSecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientSecretSecret(SecretRef clientSecretSecret) {
            this.clientSecretSecret = JsonField.ofNullable(clientSecretSecret);
            return this;
        }

        /**
         * Document library to ingest, by its display name ("Documents", "Dossiers patients"). Omit
         * it for the site's default library.
         *
         * @param driveName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder driveName(String driveName) {
            this.driveName = JsonField.ofNullable(driveName);
            return this;
        }

        /**
         * Folder path within the library, e.g. <code>"Imagerie/2026"</code>. Omit it for the whole
         * library.
         *
         * @param prefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = JsonField.ofNullable(prefix);
            return this;
        }

        /**
         * The site to read, as its browser URL: <code>
         * https://contoso.sharepoint.com/sites/Documents</code>.
         *
         * <p>Taken as a URL rather than a Graph site id because the URL is what a user can copy out
         * of their address bar, and the id is what no one can find. The connector resolves one to
         * the other at run time.
         *
         * @param siteUrl the value
         * @return this builder
         */
        public Builder siteUrl(String siteUrl) {
            this.siteUrl = siteUrl;
            return this;
        }

        /**
         * Entra ID tenant, as a GUID or a verified domain (<code>contoso.onmicrosoft.com</code>).
         *
         * @param tenantId the value
         * @return this builder
         */
        public Builder tenantId(String tenantId) {
            this.tenantId = tenantId;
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
         * The {@code SharePointSourceConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SharePointSourceConfig build() {
            Utils.checkRequired(clientId, "client_id");
            Utils.checkRequired(siteUrl, "site_url");
            Utils.checkRequired(tenantId, "tenant_id");
            return new SharePointSourceConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code SharePointSourceConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SharePointSourceConfig fromJson(String json) {
        return Utils.parse(json, SharePointSourceConfig.class);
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
