// this file is @generated

/// Resolved OAuth credentials for a service account, plus the contextual
/// fields (`org`, `org_id`, `api_url`) required by
/// `hfctl auth login --service-account`.
///
/// This is the ONE wire shape for service-account credentials in this crate —
/// shared, verbatim, by two handlers:
/// - `download_service_account_handler` (user-facing, `GET
///   /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`)
/// - `dev_workstations::internal_handlers::get_workstation_service_account_credentials`
///   (operator-only, `GET
///   /internal/orgs/{organization_id}/service-accounts/{service_account_id}/credentials`)
///
/// Both routes appear in different OpenAPI documents (external vs internal)
/// but reference this same Rust type, so their schemas can never drift from
/// each other. `hf_bin_cli::commands::auth::ServiceAccountFile` is the CLI's
/// parse target for the JSON this struct serializes to (either downloaded by
/// hand from the console, or materialized into a dev workstation by the
/// operator) — see the compile-time shape guard next to that struct.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DownloadServiceAccountResponse {
    /// Console API base URL the CLI should target (same value used to generate
    /// the install script).
    pub api_url: String,

    pub auth_uri: String,

    pub client_id: String,

    pub client_secret: String,

    pub issuer: String,

    /// Organization slug — lets `hfctl auth login --service-account` configure
    /// the org automatically, no manual `hfctl config set` needed.
    pub org: String,

    /// Organization UUID — cached client-side so hfctl skips the slug→id lookup.
    pub org_id: uuid::Uuid,

    pub token_uri: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DownloadServiceAccountResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_url: impl Into<String>,
        auth_uri: impl Into<String>,
        client_id: impl Into<String>,
        client_secret: impl Into<String>,
        issuer: impl Into<String>,
        org: impl Into<String>,
        org_id: uuid::Uuid,
        token_uri: impl Into<String>,
    ) -> Self {
        Self {
            api_url: api_url.into(),
            auth_uri: auth_uri.into(),
            client_id: client_id.into(),
            client_secret: client_secret.into(),
            issuer: issuer.into(),
            org: org.into(),
            org_id,
            token_uri: token_uri.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DownloadServiceAccountResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_url")?;
        let field_1 = fields.required("auth_uri")?;
        let field_2 = fields.required("client_id")?;
        let field_3 = fields.required("client_secret")?;
        let field_4 = fields.required("issuer")?;
        let field_5 = fields.required("org")?;
        let field_6 = fields.required("org_id")?;
        let field_7 = fields.required("token_uri")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_url: field_0,
            auth_uri: field_1,
            client_id: field_2,
            client_secret: field_3,
            issuer: field_4,
            org: field_5,
            org_id: field_6,
            token_uri: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DownloadServiceAccountResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_url", &self.api_url)?;
        out.put("auth_uri", &self.auth_uri)?;
        out.put("client_id", &self.client_id)?;
        out.put("client_secret", &self.client_secret)?;
        out.put("issuer", &self.issuer)?;
        out.put("org", &self.org)?;
        out.put("org_id", &self.org_id)?;
        out.put("token_uri", &self.token_uri)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DownloadServiceAccountResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DownloadServiceAccountResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
