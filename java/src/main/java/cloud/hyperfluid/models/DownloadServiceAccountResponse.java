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
import java.util.UUID;

/**
 * Resolved OAuth credentials for a service account, plus the contextual fields (<code>org</code>,
 * <code>org_id</code>, <code>api_url</code>) required by <code>hfctl auth login --service-account
 * </code>.
 *
 * <p>This is the ONE wire shape for service-account credentials in this crate — shared, verbatim,
 * by two handlers: - <code>download_service_account_handler</code> (user-facing, <code>GET
 *   /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download</code>) - <code>
 * dev_workstations::internal_handlers::get_workstation_service_account_credentials</code>
 * (operator-only, <code>GET
 *   /internal/orgs/{organization_id}/service-accounts/{service_account_id}/credentials</code>)
 *
 * <p>Both routes appear in different OpenAPI documents (external vs internal) but reference this
 * same Rust type, so their schemas can never drift from each other. <code>
 * hf_bin_cli::commands::auth::ServiceAccountFile</code> is the CLI's parse target for the JSON this
 * struct serializes to (either downloaded by hand from the console, or materialized into a dev
 * workstation by the operator) — see the compile-time shape guard next to that struct.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DownloadServiceAccountResponse {
    @JsonProperty("api_url")
    private String apiUrl;

    @JsonProperty("auth_uri")
    private String authUri;

    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("client_secret")
    private String clientSecret;

    @JsonProperty("issuer")
    private String issuer;

    @JsonProperty("org")
    private String org;

    @JsonProperty("org_id")
    private UUID orgId;

    @JsonProperty("token_uri")
    private String tokenUri;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DownloadServiceAccountResponse() {}

    private DownloadServiceAccountResponse(Builder builder) {
        this.apiUrl = builder.apiUrl;
        this.authUri = builder.authUri;
        this.clientId = builder.clientId;
        this.clientSecret = builder.clientSecret;
        this.issuer = builder.issuer;
        this.org = builder.org;
        this.orgId = builder.orgId;
        this.tokenUri = builder.tokenUri;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DownloadServiceAccountResponse}.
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
        builder.apiUrl = apiUrl;
        builder.authUri = authUri;
        builder.clientId = clientId;
        builder.clientSecret = clientSecret;
        builder.issuer = issuer;
        builder.org = org;
        builder.orgId = orgId;
        builder.tokenUri = tokenUri;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Console API base URL the CLI should target (same value used to generate the install script).
     *
     * @return the value, never null
     */
    public String apiUrl() {
        return Utils.required(apiUrl, "api_url");
    }

    /**
     * The {@code auth_uri} property.
     *
     * @return the value, never null
     */
    public String authUri() {
        return Utils.required(authUri, "auth_uri");
    }

    /**
     * The {@code client_id} property.
     *
     * @return the value, never null
     */
    public String clientId() {
        return Utils.required(clientId, "client_id");
    }

    /**
     * The {@code client_secret} property.
     *
     * @return the value, never null
     */
    public String clientSecret() {
        return Utils.required(clientSecret, "client_secret");
    }

    /**
     * The {@code issuer} property.
     *
     * @return the value, never null
     */
    public String issuer() {
        return Utils.required(issuer, "issuer");
    }

    /**
     * Organization slug — lets <code>hfctl auth login --service-account</code> configure the org
     * automatically, no manual <code>hfctl config set</code> needed.
     *
     * @return the value, never null
     */
    public String org() {
        return Utils.required(org, "org");
    }

    /**
     * Organization UUID — cached client-side so hfctl skips the slug→id lookup.
     *
     * @return the value, never null
     */
    public UUID orgId() {
        return Utils.required(orgId, "org_id");
    }

    /**
     * The {@code token_uri} property.
     *
     * @return the value, never null
     */
    public String tokenUri() {
        return Utils.required(tokenUri, "token_uri");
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
        DownloadServiceAccountResponse that = (DownloadServiceAccountResponse) o;
        return Objects.equals(apiUrl, that.apiUrl)
                && Objects.equals(authUri, that.authUri)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(clientSecret, that.clientSecret)
                && Objects.equals(issuer, that.issuer)
                && Objects.equals(org, that.org)
                && Objects.equals(orgId, that.orgId)
                && Objects.equals(tokenUri, that.tokenUri)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiUrl,
                authUri,
                clientId,
                clientSecret,
                issuer,
                org,
                orgId,
                tokenUri,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DownloadServiceAccountResponse{"
                + "apiUrl="
                + apiUrl
                + ", authUri="
                + authUri
                + ", clientId="
                + clientId
                + ", clientSecret="
                + clientSecret
                + ", issuer="
                + issuer
                + ", org="
                + org
                + ", orgId="
                + orgId
                + ", tokenUri="
                + tokenUri
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DownloadServiceAccountResponse}. */
    public static final class Builder {
        private String apiUrl;
        private String authUri;
        private String clientId;
        private String clientSecret;
        private String issuer;
        private String org;
        private UUID orgId;
        private String tokenUri;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Console API base URL the CLI should target (same value used to generate the install
         * script).
         *
         * @param apiUrl the value
         * @return this builder
         */
        public Builder apiUrl(String apiUrl) {
            this.apiUrl = apiUrl;
            return this;
        }

        /**
         * The {@code auth_uri} property.
         *
         * @param authUri the value
         * @return this builder
         */
        public Builder authUri(String authUri) {
            this.authUri = authUri;
            return this;
        }

        /**
         * The {@code client_id} property.
         *
         * @param clientId the value
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        /**
         * The {@code client_secret} property.
         *
         * @param clientSecret the value
         * @return this builder
         */
        public Builder clientSecret(String clientSecret) {
            this.clientSecret = clientSecret;
            return this;
        }

        /**
         * The {@code issuer} property.
         *
         * @param issuer the value
         * @return this builder
         */
        public Builder issuer(String issuer) {
            this.issuer = issuer;
            return this;
        }

        /**
         * Organization slug — lets <code>hfctl auth login --service-account</code> configure the
         * org automatically, no manual <code>hfctl config set</code> needed.
         *
         * @param org the value
         * @return this builder
         */
        public Builder org(String org) {
            this.org = org;
            return this;
        }

        /**
         * Organization UUID — cached client-side so hfctl skips the slug→id lookup.
         *
         * @param orgId the value
         * @return this builder
         */
        public Builder orgId(UUID orgId) {
            this.orgId = orgId;
            return this;
        }

        /**
         * The {@code token_uri} property.
         *
         * @param tokenUri the value
         * @return this builder
         */
        public Builder tokenUri(String tokenUri) {
            this.tokenUri = tokenUri;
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
         * The {@code DownloadServiceAccountResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DownloadServiceAccountResponse build() {
            Utils.checkRequired(apiUrl, "api_url");
            Utils.checkRequired(authUri, "auth_uri");
            Utils.checkRequired(clientId, "client_id");
            Utils.checkRequired(clientSecret, "client_secret");
            Utils.checkRequired(issuer, "issuer");
            Utils.checkRequired(org, "org");
            Utils.checkRequired(orgId, "org_id");
            Utils.checkRequired(tokenUri, "token_uri");
            return new DownloadServiceAccountResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DownloadServiceAccountResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DownloadServiceAccountResponse fromJson(String json) {
        return Utils.parse(json, DownloadServiceAccountResponse.class);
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
