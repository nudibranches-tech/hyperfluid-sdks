// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IssuedS3Key {
    pub access_key_id: String,

    /// A long-lived key is only valid at the gateway; presenting it to RGW
    /// answers `InvalidAccessKeyId`.
    pub endpoint: String,

    pub id: uuid::Uuid,

    pub key_epoch: i32,

    pub region: String,

    pub secret_access_key: String,

    pub tenant: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IssuedS3Key {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_id: impl Into<String>,
        endpoint: impl Into<String>,
        id: uuid::Uuid,
        key_epoch: i32,
        region: impl Into<String>,
        secret_access_key: impl Into<String>,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            access_key_id: access_key_id.into(),
            endpoint: endpoint.into(),
            id,
            key_epoch,
            region: region.into(),
            secret_access_key: secret_access_key.into(),
            tenant: tenant.into(),
            extra: serde_json::Map::new(),
        }
    }
}
