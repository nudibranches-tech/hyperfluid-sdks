// this file is @generated
use super::{
    argocd_error_code::ArgocdErrorCode, argocd_open_record::ArgocdOpenRecord,
    argocd_project_warning::ArgocdProjectWarning, argocd_version_warning::ArgocdVersionWarning,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdConnectionResponse {
    pub argo_version: Option<String>,

    /// SHA-256 of the CA the connection trusts; the CA itself is never returned.
    pub ca_sha256: Option<String>,

    pub destination_server: Option<String>,

    pub last_check_at: Option<chrono::DateTime<chrono::Utc>>,

    pub last_check_error: Option<ArgocdErrorCode>,

    pub open_records: Vec<ArgocdOpenRecord>,

    pub project: String,

    pub project_checked_at: Option<chrono::DateTime<chrono::Utc>>,

    pub project_warnings: Vec<ArgocdProjectWarning>,

    pub token_expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub token_last4: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub url: String,

    pub version_warning: Option<ArgocdVersionWarning>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdConnectionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        open_records: Vec<ArgocdOpenRecord>,
        project: impl Into<String>,
        project_warnings: Vec<ArgocdProjectWarning>,
        token_last4: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            argo_version: None,
            ca_sha256: None,
            destination_server: None,
            last_check_at: None,
            last_check_error: None,
            open_records,
            project: project.into(),
            project_checked_at: None,
            project_warnings,
            token_expires_at: None,
            token_last4: token_last4.into(),
            updated_at,
            url: url.into(),
            version_warning: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdConnectionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("argo_version")?;
        let field_1 = fields.optional("ca_sha256")?;
        let field_2 = fields.optional("destination_server")?;
        let field_3 = fields.optional("last_check_at")?;
        let field_4 = fields.optional("last_check_error")?;
        let field_5 = fields.required("open_records")?;
        let field_6 = fields.required("project")?;
        let field_7 = fields.optional("project_checked_at")?;
        let field_8 = fields.required("project_warnings")?;
        let field_9 = fields.optional("token_expires_at")?;
        let field_10 = fields.required("token_last4")?;
        let field_11 = fields.required("updated_at")?;
        let field_12 = fields.required("url")?;
        let field_13 = fields.optional("version_warning")?;
        let rest = fields.rest()?;
        Ok(Self {
            argo_version: field_0,
            ca_sha256: field_1,
            destination_server: field_2,
            last_check_at: field_3,
            last_check_error: field_4,
            open_records: field_5,
            project: field_6,
            project_checked_at: field_7,
            project_warnings: field_8,
            token_expires_at: field_9,
            token_last4: field_10,
            updated_at: field_11,
            url: field_12,
            version_warning: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdConnectionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "argo_version", &self.argo_version)?;
        crate::models::codec::put_some(out, "ca_sha256", &self.ca_sha256)?;
        crate::models::codec::put_some(out, "destination_server", &self.destination_server)?;
        crate::models::codec::put_some(out, "last_check_at", &self.last_check_at)?;
        crate::models::codec::put_some(out, "last_check_error", &self.last_check_error)?;
        out.put("open_records", &self.open_records)?;
        out.put("project", &self.project)?;
        crate::models::codec::put_some(out, "project_checked_at", &self.project_checked_at)?;
        out.put("project_warnings", &self.project_warnings)?;
        crate::models::codec::put_some(out, "token_expires_at", &self.token_expires_at)?;
        out.put("token_last4", &self.token_last4)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("url", &self.url)?;
        crate::models::codec::put_some(out, "version_warning", &self.version_warning)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdConnectionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdConnectionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
