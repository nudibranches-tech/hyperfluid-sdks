// this file is @generated
use serde::{Deserialize, Serialize};

/// A short-lived object-store credential for one bucket connection.
///
/// `endpoint` is the IN-CLUSTER gateway address: a session authenticates at the
/// gateway that minted it and nowhere else, and the only caller of this route
/// runs inside the cluster.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AirflowConnectionS3Session {
    pub access_key_id: String,

    pub endpoint: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// SigV4 signs over the region: ours is the RGW zonegroup `api_name`
    /// (`default`), not `us-east-1`.
    pub region: String,

    pub secret_access_key: String,

    pub session_token: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowConnectionS3Session {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_id: impl Into<String>,
        endpoint: impl Into<String>,
        region: impl Into<String>,
        secret_access_key: impl Into<String>,
        session_token: impl Into<String>,
    ) -> Self {
        Self {
            access_key_id: access_key_id.into(),
            endpoint: endpoint.into(),
            expires_at: None,
            region: region.into(),
            secret_access_key: secret_access_key.into(),
            session_token: session_token.into(),
            extra: serde_json::Map::new(),
        }
    }
}
