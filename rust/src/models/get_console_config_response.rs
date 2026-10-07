// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    ceph_zone_response::CephZoneResponse, console_config_feature_flag::ConsoleConfigFeatureFlag,
    custom_domain_target_response::CustomDomainTargetResponse,
    managed_mail_config_response::ManagedMailConfigResponse,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub apps_base_domain: Option<String>,

    pub bifrost_api_url: String,

    pub bifrost_sql_endpoint: String,

    /// Available Ceph zones for DataDock creation.
    pub ceph_zones: Vec<CephZoneResponse>,

    /// The base domain for the console (e.g., "localhost" for dev, "hyperfluid.app" for prod).
    pub console_base_domain: String,

    /// Full canonical public URL of the console (e.g. "https://console.hyperfluid.cloud").
    /// Lets the frontend show canonical URLs (e.g. the CLI install command) instead
    /// of the org-subdomain origin the user happens to be browsing.
    pub console_public_url: String,

    pub console_service_account_client_id: String,

    #[serde(skip_serializing_if = "Option::is_none")]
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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub preview_host_suffix: Option<String>,

    pub sapience_api_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
            extra: serde_json::Map::new(),
        }
    }
}
