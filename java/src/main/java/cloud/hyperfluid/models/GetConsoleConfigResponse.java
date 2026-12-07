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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GetConsoleConfigResponse {
    @JsonProperty("app_version")
    private String appVersion;

    @JsonProperty("apps_base_domain")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> appsBaseDomain = JsonField.missing();

    @JsonProperty("bifrost_api_url")
    private String bifrostApiUrl;

    @JsonProperty("bifrost_sql_endpoint")
    private String bifrostSqlEndpoint;

    @JsonProperty("ceph_zones")
    private List<CephZoneResponse> cephZones;

    @JsonProperty("cli_public_client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cliPublicClientId = JsonField.missing();

    @JsonProperty("console_base_domain")
    private String consoleBaseDomain;

    @JsonProperty("console_public_url")
    private String consolePublicUrl;

    @JsonProperty("console_service_account_client_id")
    private String consoleServiceAccountClientId;

    @JsonProperty("custom_domain_target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomDomainTargetResponse> customDomainTarget = JsonField.missing();

    @JsonProperty("feature_flags")
    private List<ConsoleConfigFeatureFlag> featureFlags;

    @JsonProperty("llm_gateway_public_url")
    private String llmGatewayPublicUrl;

    @JsonProperty("managed_mail")
    private ManagedMailConfigResponse managedMail;

    @JsonProperty("oidc_base_url")
    private String oidcBaseUrl;

    @JsonProperty("oidc_expected_audiences")
    private List<String> oidcExpectedAudiences;

    @JsonProperty("preview_host_suffix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> previewHostSuffix = JsonField.missing();

    @JsonProperty("sapience_api_url")
    private String sapienceApiUrl;

    @JsonProperty("tunnel_base_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tunnelBaseUrl = JsonField.missing();

    @JsonProperty("volume_backups_enabled")
    private Boolean volumeBackupsEnabled;

    @JsonProperty("volume_storage_catalogue")
    private CatalogueMode volumeStorageCatalogue;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GetConsoleConfigResponse() {}

    private GetConsoleConfigResponse(Builder builder) {
        this.appVersion = builder.appVersion;
        this.appsBaseDomain = builder.appsBaseDomain;
        this.bifrostApiUrl = builder.bifrostApiUrl;
        this.bifrostSqlEndpoint = builder.bifrostSqlEndpoint;
        this.cephZones = Utils.copyList(builder.cephZones);
        this.cliPublicClientId = builder.cliPublicClientId;
        this.consoleBaseDomain = builder.consoleBaseDomain;
        this.consolePublicUrl = builder.consolePublicUrl;
        this.consoleServiceAccountClientId = builder.consoleServiceAccountClientId;
        this.customDomainTarget = builder.customDomainTarget;
        this.featureFlags = Utils.copyList(builder.featureFlags);
        this.llmGatewayPublicUrl = builder.llmGatewayPublicUrl;
        this.managedMail = builder.managedMail;
        this.oidcBaseUrl = builder.oidcBaseUrl;
        this.oidcExpectedAudiences = Utils.copyList(builder.oidcExpectedAudiences);
        this.previewHostSuffix = builder.previewHostSuffix;
        this.sapienceApiUrl = builder.sapienceApiUrl;
        this.tunnelBaseUrl = builder.tunnelBaseUrl;
        this.volumeBackupsEnabled = builder.volumeBackupsEnabled;
        this.volumeStorageCatalogue = builder.volumeStorageCatalogue;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GetConsoleConfigResponse}.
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
        builder.appVersion = appVersion;
        builder.appsBaseDomain = appsBaseDomain;
        builder.bifrostApiUrl = bifrostApiUrl;
        builder.bifrostSqlEndpoint = bifrostSqlEndpoint;
        builder.cephZones = Utils.mutableList(cephZones);
        builder.cliPublicClientId = cliPublicClientId;
        builder.consoleBaseDomain = consoleBaseDomain;
        builder.consolePublicUrl = consolePublicUrl;
        builder.consoleServiceAccountClientId = consoleServiceAccountClientId;
        builder.customDomainTarget = customDomainTarget;
        builder.featureFlags = Utils.mutableList(featureFlags);
        builder.llmGatewayPublicUrl = llmGatewayPublicUrl;
        builder.managedMail = managedMail;
        builder.oidcBaseUrl = oidcBaseUrl;
        builder.oidcExpectedAudiences = Utils.mutableList(oidcExpectedAudiences);
        builder.previewHostSuffix = previewHostSuffix;
        builder.sapienceApiUrl = sapienceApiUrl;
        builder.tunnelBaseUrl = tunnelBaseUrl;
        builder.volumeBackupsEnabled = volumeBackupsEnabled;
        builder.volumeStorageCatalogue = volumeStorageCatalogue;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code app_version} property.
     *
     * @return the value, never null
     */
    public String appVersion() {
        return Utils.required(appVersion, "app_version");
    }

    /**
     * Base domain under which ContainerApp workloads are served (e.g. <code>
     * "apps.192.168.121.100.nip.io"</code> in dev). <code>None</code> when the platform has not
     * configured a CaaS apps domain.
     *
     * <p>Platform information only: a client cannot derive a ContainerApp URL from it, because the
     * operator scopes the app's bare <code>network.host</code> label with the org and harbor per a
     * platform-wide host naming mode the client never sees. The serving URL is <code>
     * ContainerApp.status.endpoint</code>, or <code>status.customDomains[]</code> for a
     * bring-your-own domain.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> appsBaseDomain() {
        return appsBaseDomain.asOptional();
    }

    /**
     * The {@code bifrost_api_url} property.
     *
     * @return the value, never null
     */
    public String bifrostApiUrl() {
        return Utils.required(bifrostApiUrl, "bifrost_api_url");
    }

    /**
     * The {@code bifrost_sql_endpoint} property.
     *
     * @return the value, never null
     */
    public String bifrostSqlEndpoint() {
        return Utils.required(bifrostSqlEndpoint, "bifrost_sql_endpoint");
    }

    /**
     * Available Ceph zones for DataDock creation.
     *
     * @return the value, never null
     */
    public List<CephZoneResponse> cephZones() {
        return Utils.required(cephZones, "ceph_zones");
    }

    /**
     * Keycloak client id <code>hfctl</code> signs a user in with (ADR-0082), in the organization's
     * realm under <code>oidc_base_url</code>. Absent when the platform does not accept user login
     * from the CLI.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cliPublicClientId() {
        return cliPublicClientId.asOptional();
    }

    /**
     * The base domain for the console (e.g., "localhost" for dev, "hyperfluid.app" for prod).
     *
     * @return the value, never null
     */
    public String consoleBaseDomain() {
        return Utils.required(consoleBaseDomain, "console_base_domain");
    }

    /**
     * Full canonical public URL of the console (e.g. "https://console.hyperfluid.cloud"). Lets the
     * frontend show canonical URLs (e.g. the CLI install command) instead of the org-subdomain
     * origin the user happens to be browsing.
     *
     * @return the value, never null
     */
    public String consolePublicUrl() {
        return Utils.required(consolePublicUrl, "console_public_url");
    }

    /**
     * The {@code console_service_account_client_id} property.
     *
     * @return the value, never null
     */
    public String consoleServiceAccountClientId() {
        return Utils.required(consoleServiceAccountClientId, "console_service_account_client_id");
    }

    /**
     * The {@code custom_domain_target} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CustomDomainTargetResponse> customDomainTarget() {
        return customDomainTarget.asOptional();
    }

    /**
     * The {@code feature_flags} property.
     *
     * @return the value, never null
     */
    public List<ConsoleConfigFeatureFlag> featureFlags() {
        return Utils.required(featureFlags, "feature_flags");
    }

    /**
     * Public ingress URL of the LLMaaS gateway, shown in copy-paste endpoint snippets on model
     * detail pages. Empty when the gateway has no public ingress; the console then falls back to
     * its own origin.
     *
     * @return the value, never null
     */
    public String llmGatewayPublicUrl() {
        return Utils.required(llmGatewayPublicUrl, "llm_gateway_public_url");
    }

    /**
     * The {@code managed_mail} property.
     *
     * @return the value, never null
     */
    public ManagedMailConfigResponse managedMail() {
        return Utils.required(managedMail, "managed_mail");
    }

    /**
     * The {@code oidc_base_url} property.
     *
     * @return the value, never null
     */
    public String oidcBaseUrl() {
        return Utils.required(oidcBaseUrl, "oidc_base_url");
    }

    /**
     * The {@code oidc_expected_audiences} property.
     *
     * @return the value, never null
     */
    public List<String> oidcExpectedAudiences() {
        return Utils.required(oidcExpectedAudiences, "oidc_expected_audiences");
    }

    /**
     * Fixed DNS parent workstation previews are served under, e.g. <code>"ws-preview.example.com"
     * </code> — a preview is then <code>p-{workstation_id}-{port}.&lt;suffix&gt;</code>. <code>null
     * </code> means previews live one label under the console host the browser is on, which is what
     * a single-host console uses; the frontend falls back to <code>window.location.host</code>
     * there.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> previewHostSuffix() {
        return previewHostSuffix.asOptional();
    }

    /**
     * The {@code sapience_api_url} property.
     *
     * @return the value, never null
     */
    public String sapienceApiUrl() {
        return Utils.required(sapienceApiUrl, "sapience_api_url");
    }

    /**
     * Public base URL of the port-forward relay (ADR-0062), e.g. <code>
     * "https://console.example.com"</code>: <code>hfctl port-forward</code> opens <code>
     * &lt;tunnel_base_url&gt;/tunnel/v1/...</code> on it, as <code>wss://</code>. Absent when port
     * forwarding is unavailable (the body is then unchanged); a client that finds none uses the
     * console origin.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tunnelBaseUrl() {
        return tunnelBaseUrl.asOptional();
    }

    /**
     * The volume backup engine runs (ADR-0063): the console shows the environment's Backups page.
     * Absent means <code>false</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> volumeBackupsEnabled() {
        return Optional.ofNullable(volumeBackupsEnabled);
    }

    /**
     * The {@code volume_storage_catalogue} property.
     *
     * @return the value, empty when unset
     */
    public Optional<CatalogueMode> volumeStorageCatalogue() {
        return Optional.ofNullable(volumeStorageCatalogue);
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
        GetConsoleConfigResponse that = (GetConsoleConfigResponse) o;
        return Objects.equals(appVersion, that.appVersion)
                && Objects.equals(appsBaseDomain, that.appsBaseDomain)
                && Objects.equals(bifrostApiUrl, that.bifrostApiUrl)
                && Objects.equals(bifrostSqlEndpoint, that.bifrostSqlEndpoint)
                && Objects.equals(cephZones, that.cephZones)
                && Objects.equals(cliPublicClientId, that.cliPublicClientId)
                && Objects.equals(consoleBaseDomain, that.consoleBaseDomain)
                && Objects.equals(consolePublicUrl, that.consolePublicUrl)
                && Objects.equals(consoleServiceAccountClientId, that.consoleServiceAccountClientId)
                && Objects.equals(customDomainTarget, that.customDomainTarget)
                && Objects.equals(featureFlags, that.featureFlags)
                && Objects.equals(llmGatewayPublicUrl, that.llmGatewayPublicUrl)
                && Objects.equals(managedMail, that.managedMail)
                && Objects.equals(oidcBaseUrl, that.oidcBaseUrl)
                && Objects.equals(oidcExpectedAudiences, that.oidcExpectedAudiences)
                && Objects.equals(previewHostSuffix, that.previewHostSuffix)
                && Objects.equals(sapienceApiUrl, that.sapienceApiUrl)
                && Objects.equals(tunnelBaseUrl, that.tunnelBaseUrl)
                && Objects.equals(volumeBackupsEnabled, that.volumeBackupsEnabled)
                && Objects.equals(volumeStorageCatalogue, that.volumeStorageCatalogue)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appVersion,
                appsBaseDomain,
                bifrostApiUrl,
                bifrostSqlEndpoint,
                cephZones,
                cliPublicClientId,
                consoleBaseDomain,
                consolePublicUrl,
                consoleServiceAccountClientId,
                customDomainTarget,
                featureFlags,
                llmGatewayPublicUrl,
                managedMail,
                oidcBaseUrl,
                oidcExpectedAudiences,
                previewHostSuffix,
                sapienceApiUrl,
                tunnelBaseUrl,
                volumeBackupsEnabled,
                volumeStorageCatalogue,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "GetConsoleConfigResponse{"
                + "appVersion="
                + appVersion
                + ", appsBaseDomain="
                + appsBaseDomain
                + ", bifrostApiUrl="
                + bifrostApiUrl
                + ", bifrostSqlEndpoint="
                + bifrostSqlEndpoint
                + ", cephZones="
                + cephZones
                + ", cliPublicClientId="
                + cliPublicClientId
                + ", consoleBaseDomain="
                + consoleBaseDomain
                + ", consolePublicUrl="
                + consolePublicUrl
                + ", consoleServiceAccountClientId="
                + consoleServiceAccountClientId
                + ", customDomainTarget="
                + customDomainTarget
                + ", featureFlags="
                + featureFlags
                + ", llmGatewayPublicUrl="
                + llmGatewayPublicUrl
                + ", managedMail="
                + managedMail
                + ", oidcBaseUrl="
                + oidcBaseUrl
                + ", oidcExpectedAudiences="
                + oidcExpectedAudiences
                + ", previewHostSuffix="
                + previewHostSuffix
                + ", sapienceApiUrl="
                + sapienceApiUrl
                + ", tunnelBaseUrl="
                + tunnelBaseUrl
                + ", volumeBackupsEnabled="
                + volumeBackupsEnabled
                + ", volumeStorageCatalogue="
                + volumeStorageCatalogue
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GetConsoleConfigResponse}. */
    public static final class Builder {
        private String appVersion;
        private JsonField<String> appsBaseDomain = JsonField.missing();
        private String bifrostApiUrl;
        private String bifrostSqlEndpoint;
        private List<CephZoneResponse> cephZones;
        private JsonField<String> cliPublicClientId = JsonField.missing();
        private String consoleBaseDomain;
        private String consolePublicUrl;
        private String consoleServiceAccountClientId;
        private JsonField<CustomDomainTargetResponse> customDomainTarget = JsonField.missing();
        private List<ConsoleConfigFeatureFlag> featureFlags;
        private String llmGatewayPublicUrl;
        private ManagedMailConfigResponse managedMail;
        private String oidcBaseUrl;
        private List<String> oidcExpectedAudiences;
        private JsonField<String> previewHostSuffix = JsonField.missing();
        private String sapienceApiUrl;
        private JsonField<String> tunnelBaseUrl = JsonField.missing();
        private Boolean volumeBackupsEnabled;
        private CatalogueMode volumeStorageCatalogue;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code app_version} property.
         *
         * @param appVersion the value
         * @return this builder
         */
        public Builder appVersion(String appVersion) {
            this.appVersion = appVersion;
            return this;
        }

        /**
         * Base domain under which ContainerApp workloads are served (e.g. <code>
         * "apps.192.168.121.100.nip.io"</code> in dev). <code>None</code> when the platform has not
         * configured a CaaS apps domain.
         *
         * <p>Platform information only: a client cannot derive a ContainerApp URL from it, because
         * the operator scopes the app's bare <code>network.host</code> label with the org and
         * harbor per a platform-wide host naming mode the client never sees. The serving URL is
         * <code>ContainerApp.status.endpoint</code>, or <code>status.customDomains[]</code> for a
         * bring-your-own domain.
         *
         * @param appsBaseDomain the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appsBaseDomain(String appsBaseDomain) {
            this.appsBaseDomain = JsonField.ofNullable(appsBaseDomain);
            return this;
        }

        /**
         * The {@code bifrost_api_url} property.
         *
         * @param bifrostApiUrl the value
         * @return this builder
         */
        public Builder bifrostApiUrl(String bifrostApiUrl) {
            this.bifrostApiUrl = bifrostApiUrl;
            return this;
        }

        /**
         * The {@code bifrost_sql_endpoint} property.
         *
         * @param bifrostSqlEndpoint the value
         * @return this builder
         */
        public Builder bifrostSqlEndpoint(String bifrostSqlEndpoint) {
            this.bifrostSqlEndpoint = bifrostSqlEndpoint;
            return this;
        }

        /**
         * Available Ceph zones for DataDock creation.
         *
         * @param cephZones the value
         * @return this builder
         */
        public Builder cephZones(List<CephZoneResponse> cephZones) {
            this.cephZones = Utils.mutableList(cephZones);
            return this;
        }

        /**
         * Adds an item to {@code ceph_zones}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCephZonesItem(CephZoneResponse item) {
            if (this.cephZones == null) {
                this.cephZones = new ArrayList<>();
            }
            this.cephZones.add(item);
            return this;
        }

        /**
         * Keycloak client id <code>hfctl</code> signs a user in with (ADR-0082), in the
         * organization's realm under <code>oidc_base_url</code>. Absent when the platform does not
         * accept user login from the CLI.
         *
         * @param cliPublicClientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cliPublicClientId(String cliPublicClientId) {
            this.cliPublicClientId = JsonField.ofNullable(cliPublicClientId);
            return this;
        }

        /**
         * The base domain for the console (e.g., "localhost" for dev, "hyperfluid.app" for prod).
         *
         * @param consoleBaseDomain the value
         * @return this builder
         */
        public Builder consoleBaseDomain(String consoleBaseDomain) {
            this.consoleBaseDomain = consoleBaseDomain;
            return this;
        }

        /**
         * Full canonical public URL of the console (e.g. "https://console.hyperfluid.cloud"). Lets
         * the frontend show canonical URLs (e.g. the CLI install command) instead of the
         * org-subdomain origin the user happens to be browsing.
         *
         * @param consolePublicUrl the value
         * @return this builder
         */
        public Builder consolePublicUrl(String consolePublicUrl) {
            this.consolePublicUrl = consolePublicUrl;
            return this;
        }

        /**
         * The {@code console_service_account_client_id} property.
         *
         * @param consoleServiceAccountClientId the value
         * @return this builder
         */
        public Builder consoleServiceAccountClientId(String consoleServiceAccountClientId) {
            this.consoleServiceAccountClientId = consoleServiceAccountClientId;
            return this;
        }

        /**
         * The {@code custom_domain_target} property.
         *
         * @param customDomainTarget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customDomainTarget(CustomDomainTargetResponse customDomainTarget) {
            this.customDomainTarget = JsonField.ofNullable(customDomainTarget);
            return this;
        }

        /**
         * The {@code feature_flags} property.
         *
         * @param featureFlags the value
         * @return this builder
         */
        public Builder featureFlags(List<ConsoleConfigFeatureFlag> featureFlags) {
            this.featureFlags = Utils.mutableList(featureFlags);
            return this;
        }

        /**
         * Adds an item to {@code feature_flags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFeatureFlagsItem(ConsoleConfigFeatureFlag item) {
            if (this.featureFlags == null) {
                this.featureFlags = new ArrayList<>();
            }
            this.featureFlags.add(item);
            return this;
        }

        /**
         * Public ingress URL of the LLMaaS gateway, shown in copy-paste endpoint snippets on model
         * detail pages. Empty when the gateway has no public ingress; the console then falls back
         * to its own origin.
         *
         * @param llmGatewayPublicUrl the value
         * @return this builder
         */
        public Builder llmGatewayPublicUrl(String llmGatewayPublicUrl) {
            this.llmGatewayPublicUrl = llmGatewayPublicUrl;
            return this;
        }

        /**
         * The {@code managed_mail} property.
         *
         * @param managedMail the value
         * @return this builder
         */
        public Builder managedMail(ManagedMailConfigResponse managedMail) {
            this.managedMail = managedMail;
            return this;
        }

        /**
         * The {@code oidc_base_url} property.
         *
         * @param oidcBaseUrl the value
         * @return this builder
         */
        public Builder oidcBaseUrl(String oidcBaseUrl) {
            this.oidcBaseUrl = oidcBaseUrl;
            return this;
        }

        /**
         * The {@code oidc_expected_audiences} property.
         *
         * @param oidcExpectedAudiences the value
         * @return this builder
         */
        public Builder oidcExpectedAudiences(List<String> oidcExpectedAudiences) {
            this.oidcExpectedAudiences = Utils.mutableList(oidcExpectedAudiences);
            return this;
        }

        /**
         * Adds an item to {@code oidc_expected_audiences}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOidcExpectedAudiencesItem(String item) {
            if (this.oidcExpectedAudiences == null) {
                this.oidcExpectedAudiences = new ArrayList<>();
            }
            this.oidcExpectedAudiences.add(item);
            return this;
        }

        /**
         * Fixed DNS parent workstation previews are served under, e.g. <code>
         * "ws-preview.example.com"</code> — a preview is then <code>
         * p-{workstation_id}-{port}.&lt;suffix&gt;</code>. <code>null</code> means previews live
         * one label under the console host the browser is on, which is what a single-host console
         * uses; the frontend falls back to <code>window.location.host</code> there.
         *
         * @param previewHostSuffix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previewHostSuffix(String previewHostSuffix) {
            this.previewHostSuffix = JsonField.ofNullable(previewHostSuffix);
            return this;
        }

        /**
         * The {@code sapience_api_url} property.
         *
         * @param sapienceApiUrl the value
         * @return this builder
         */
        public Builder sapienceApiUrl(String sapienceApiUrl) {
            this.sapienceApiUrl = sapienceApiUrl;
            return this;
        }

        /**
         * Public base URL of the port-forward relay (ADR-0062), e.g. <code>
         * "https://console.example.com"</code>: <code>hfctl port-forward</code> opens <code>
         * &lt;tunnel_base_url&gt;/tunnel/v1/...</code> on it, as <code>wss://</code>. Absent when
         * port forwarding is unavailable (the body is then unchanged); a client that finds none
         * uses the console origin.
         *
         * @param tunnelBaseUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tunnelBaseUrl(String tunnelBaseUrl) {
            this.tunnelBaseUrl = JsonField.ofNullable(tunnelBaseUrl);
            return this;
        }

        /**
         * The volume backup engine runs (ADR-0063): the console shows the environment's Backups
         * page. Absent means <code>false</code>.
         *
         * @param volumeBackupsEnabled the value
         * @return this builder
         */
        public Builder volumeBackupsEnabled(Boolean volumeBackupsEnabled) {
            this.volumeBackupsEnabled = volumeBackupsEnabled;
            return this;
        }

        /**
         * The {@code volume_storage_catalogue} property.
         *
         * @param volumeStorageCatalogue the value
         * @return this builder
         */
        public Builder volumeStorageCatalogue(CatalogueMode volumeStorageCatalogue) {
            this.volumeStorageCatalogue = volumeStorageCatalogue;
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
         * The {@code GetConsoleConfigResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GetConsoleConfigResponse build() {
            Utils.checkRequired(appVersion, "app_version");
            Utils.checkRequired(bifrostApiUrl, "bifrost_api_url");
            Utils.checkRequired(bifrostSqlEndpoint, "bifrost_sql_endpoint");
            Utils.checkRequired(cephZones, "ceph_zones");
            Utils.checkRequired(consoleBaseDomain, "console_base_domain");
            Utils.checkRequired(consolePublicUrl, "console_public_url");
            Utils.checkRequired(consoleServiceAccountClientId, "console_service_account_client_id");
            Utils.checkRequired(featureFlags, "feature_flags");
            Utils.checkRequired(llmGatewayPublicUrl, "llm_gateway_public_url");
            Utils.checkRequired(managedMail, "managed_mail");
            Utils.checkRequired(oidcBaseUrl, "oidc_base_url");
            Utils.checkRequired(oidcExpectedAudiences, "oidc_expected_audiences");
            Utils.checkRequired(sapienceApiUrl, "sapience_api_url");
            return new GetConsoleConfigResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code GetConsoleConfigResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GetConsoleConfigResponse fromJson(String json) {
        return Utils.parse(json, GetConsoleConfigResponse.class);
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
