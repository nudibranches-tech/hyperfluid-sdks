// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IssuedScopedS3Key {
    pub access_key_id: String,

    /// A long-lived key is only valid at the gateway; RGW answers `InvalidAccessKeyId`.
    pub endpoint: String,

    pub id: uuid::Uuid,

    pub key_epoch: i32,

    pub permissions: Vec<String>,

    pub region: String,

    pub scopes: Vec<String>,

    pub secret_access_key: String,

    pub service_account_client_id: String,

    /// The dedicated, customer-owned service account created to carry this key's
    /// grants. Revoke the key, or delete this account, to end the credential.
    pub service_account_id: uuid::Uuid,

    pub tenant: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IssuedScopedS3Key {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_id: impl Into<String>,
        endpoint: impl Into<String>,
        id: uuid::Uuid,
        key_epoch: i32,
        permissions: Vec<String>,
        region: impl Into<String>,
        scopes: Vec<String>,
        secret_access_key: impl Into<String>,
        service_account_client_id: impl Into<String>,
        service_account_id: uuid::Uuid,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            access_key_id: access_key_id.into(),
            endpoint: endpoint.into(),
            id,
            key_epoch,
            permissions,
            region: region.into(),
            scopes,
            secret_access_key: secret_access_key.into(),
            service_account_client_id: service_account_client_id.into(),
            service_account_id,
            tenant: tenant.into(),
            extra: serde_json::Map::new(),
        }
    }
}
