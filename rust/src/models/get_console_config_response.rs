// this file is @generated
use super::{
    catalogue_mode::CatalogueMode, ceph_zone_response::CephZoneResponse,
    console_config_feature_flag::ConsoleConfigFeatureFlag,
    custom_domain_target_response::CustomDomainTargetResponse,
    managed_mail_config_response::ManagedMailConfigResponse,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GetConsoleConfigResponse {
    pub app_version: String,

    /// Base domain under which ContainerApp workloads are served
    /// (e.g. `"apps.192.168.121.100.nip.io"` in dev). `None` when the platform
    /// has not configured a CaaS apps domain.
    ///
    /// Platform information only: a client cannot derive a ContainerApp URL
    /// from it, because the operator scopes the app's bare `network.host` label
    /// with the org and harbor per a platform-wide host naming mode the client
    /// never sees. The serving URL is `ContainerApp.status.endpoint`, or
    /// `status.customDomains[]` for a bring-your-own domain.
    pub apps_base_domain: Option<String>,

    pub bifrost_api_url: String,

    pub bifrost_sql_endpoint: String,

    /// Available Ceph zones for DataDock creation.
    pub ceph_zones: Vec<CephZoneResponse>,

    /// Keycloak client id `hfctl` signs a user in with (ADR-0082), in the
    /// organization's realm under `oidc_base_url`. Absent when the platform
    /// does not accept user login from the CLI.
    pub cli_public_client_id: Option<String>,

    /// The base domain for the console (e.g., "localhost" for dev, "hyperfluid.app" for prod).
    pub console_base_domain: String,

    /// Full canonical public URL of the console (e.g. "https://console.hyperfluid.cloud").
    /// Lets the frontend show canonical URLs (e.g. the CLI install command) instead
    /// of the org-subdomain origin the user happens to be browsing.
    pub console_public_url: String,

    pub console_service_account_client_id: String,

    pub custom_domain_target: Option<CustomDomainTargetResponse>,

    pub feature_flags: Vec<ConsoleConfigFeatureFlag>,

    /// Public ingress URL of the LLMaaS gateway, shown in copy-paste endpoint
    /// snippets on model detail pages. Empty when the gateway has no public
    /// ingress; the console then falls back to its own origin.
    pub llm_gateway_public_url: String,

    pub managed_mail: ManagedMailConfigResponse,

    pub oidc_base_url: String,

    pub oidc_expected_audiences: Vec<String>,

    /// Fixed DNS parent workstation previews are served under, e.g.
    /// `"ws-preview.example.com"` — a preview is then
    /// `p-{workstation_id}-{port}.<suffix>`. `null` means previews live one
    /// label under the console host the browser is on, which is what a
    /// single-host console uses; the frontend falls back to
    /// `window.location.host` there.
    pub preview_host_suffix: Option<String>,

    pub sapience_api_url: String,

    /// Public base URL of the port-forward relay (ADR-0062), e.g.
    /// `"https://console.example.com"`: `hfctl port-forward` opens
    /// `<tunnel_base_url>/tunnel/v1/...` on it, as `wss://`. Absent when port
    /// forwarding is unavailable (the body is then unchanged); a client
    /// that finds none uses the console origin.
    pub tunnel_base_url: Option<String>,

    /// The volume backup engine runs (ADR-0063): the console shows the environment's Backups
    /// page. Absent means `false`.
    pub volume_backups_enabled: Option<bool>,

    pub volume_storage_catalogue: Option<CatalogueMode>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GetConsoleConfigResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        app_version: impl Into<String>,
        bifrost_api_url: impl Into<String>,
        bifrost_sql_endpoint: impl Into<String>,
        ceph_zones: Vec<CephZoneResponse>,
        console_base_domain: impl Into<String>,
        console_public_url: impl Into<String>,
        console_service_account_client_id: impl Into<String>,
        feature_flags: Vec<ConsoleConfigFeatureFlag>,
        llm_gateway_public_url: impl Into<String>,
        managed_mail: ManagedMailConfigResponse,
        oidc_base_url: impl Into<String>,
        oidc_expected_audiences: Vec<String>,
        sapience_api_url: impl Into<String>,
    ) -> Self {
        Self {
            app_version: app_version.into(),
            apps_base_domain: None,
            bifrost_api_url: bifrost_api_url.into(),
            bifrost_sql_endpoint: bifrost_sql_endpoint.into(),
            ceph_zones,
            cli_public_client_id: None,
            console_base_domain: console_base_domain.into(),
            console_public_url: console_public_url.into(),
            console_service_account_client_id: console_service_account_client_id.into(),
            custom_domain_target: None,
            feature_flags,
            llm_gateway_public_url: llm_gateway_public_url.into(),
            managed_mail,
            oidc_base_url: oidc_base_url.into(),
            oidc_expected_audiences,
            preview_host_suffix: None,
            sapience_api_url: sapience_api_url.into(),
            tunnel_base_url: None,
            volume_backups_enabled: None,
            volume_storage_catalogue: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GetConsoleConfigResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("app_version")?;
        let field_1 = fields.optional("apps_base_domain")?;
        let field_2 = fields.required("bifrost_api_url")?;
        let field_3 = fields.required("bifrost_sql_endpoint")?;
        let field_4 = fields.required("ceph_zones")?;
        let field_5 = fields.optional("cli_public_client_id")?;
        let field_6 = fields.required("console_base_domain")?;
        let field_7 = fields.required("console_public_url")?;
        let field_8 = fields.required("console_service_account_client_id")?;
        let field_9 = fields.optional("custom_domain_target")?;
        let field_10 = fields.required("feature_flags")?;
        let field_11 = fields.required("llm_gateway_public_url")?;
        let field_12 = fields.required("managed_mail")?;
        let field_13 = fields.required("oidc_base_url")?;
        let field_14 = fields.required("oidc_expected_audiences")?;
        let field_15 = fields.optional("preview_host_suffix")?;
        let field_16 = fields.required("sapience_api_url")?;
        let field_17 = fields.optional("tunnel_base_url")?;
        let field_18 = fields.optional("volume_backups_enabled")?;
        let field_19 = fields.optional("volume_storage_catalogue")?;
        let rest = fields.rest()?;
        Ok(Self {
            app_version: field_0,
            apps_base_domain: field_1,
            bifrost_api_url: field_2,
            bifrost_sql_endpoint: field_3,
            ceph_zones: field_4,
            cli_public_client_id: field_5,
            console_base_domain: field_6,
            console_public_url: field_7,
            console_service_account_client_id: field_8,
            custom_domain_target: field_9,
            feature_flags: field_10,
            llm_gateway_public_url: field_11,
            managed_mail: field_12,
            oidc_base_url: field_13,
            oidc_expected_audiences: field_14,
            preview_host_suffix: field_15,
            sapience_api_url: field_16,
            tunnel_base_url: field_17,
            volume_backups_enabled: field_18,
            volume_storage_catalogue: field_19,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GetConsoleConfigResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("app_version", &self.app_version)?;
        crate::models::codec::put_some(out, "apps_base_domain", &self.apps_base_domain)?;
        out.put("bifrost_api_url", &self.bifrost_api_url)?;
        out.put("bifrost_sql_endpoint", &self.bifrost_sql_endpoint)?;
        out.put("ceph_zones", &self.ceph_zones)?;
        crate::models::codec::put_some(out, "cli_public_client_id", &self.cli_public_client_id)?;
        out.put("console_base_domain", &self.console_base_domain)?;
        out.put("console_public_url", &self.console_public_url)?;
        out.put(
            "console_service_account_client_id",
            &self.console_service_account_client_id,
        )?;
        crate::models::codec::put_some(out, "custom_domain_target", &self.custom_domain_target)?;
        out.put("feature_flags", &self.feature_flags)?;
        out.put("llm_gateway_public_url", &self.llm_gateway_public_url)?;
        out.put("managed_mail", &self.managed_mail)?;
        out.put("oidc_base_url", &self.oidc_base_url)?;
        out.put("oidc_expected_audiences", &self.oidc_expected_audiences)?;
        crate::models::codec::put_some(out, "preview_host_suffix", &self.preview_host_suffix)?;
        out.put("sapience_api_url", &self.sapience_api_url)?;
        crate::models::codec::put_some(out, "tunnel_base_url", &self.tunnel_base_url)?;
        crate::models::codec::put_some(
            out,
            "volume_backups_enabled",
            &self.volume_backups_enabled,
        )?;
        crate::models::codec::put_some(
            out,
            "volume_storage_catalogue",
            &self.volume_storage_catalogue,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GetConsoleConfigResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GetConsoleConfigResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
