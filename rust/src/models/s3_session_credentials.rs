// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct S3SessionCredentials {
    pub access_key_id: String,

    pub endpoint: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub internal_endpoint: String,

    /// SigV4 signs over the region: ours is the RGW zonegroup `api_name`
    /// (`default`), not `us-east-1`. Wrong value fails every signature check.
    pub region: String,

    pub secret_access_key: String,

    pub session_token: String,

    pub tenant: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl S3SessionCredentials {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_id: impl Into<String>,
        endpoint: impl Into<String>,
        internal_endpoint: impl Into<String>,
        region: impl Into<String>,
        secret_access_key: impl Into<String>,
        session_token: impl Into<String>,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            access_key_id: access_key_id.into(),
            endpoint: endpoint.into(),
            expires_at: None,
            internal_endpoint: internal_endpoint.into(),
            region: region.into(),
            secret_access_key: secret_access_key.into(),
            session_token: session_token.into(),
            tenant: tenant.into(),
            extra: serde_json::Map::new(),
        }
    }
}
