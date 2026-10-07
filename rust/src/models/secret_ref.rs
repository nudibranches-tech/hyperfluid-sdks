// this file is @generated
use serde::{Deserialize, Serialize};

/// A Passe-Partout secret, addressed the way the secret store addresses one:
/// `organizations/{organization_id}/{secret_id}`.
///
/// Deliberately not `hf_lib_domain_core::dev_workstations::crd::ScmSecretRef`,
/// which carries the same two fields for the agent's model key: that one is
/// named for source-control credentials, lives in the workstation module, and
/// derives neither `PartialEq` nor `ToSchema`, both of which this needs. Kept
/// structurally identical so the two can be merged if a neutral home appears.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SecretRef {
    pub organization_id: uuid::Uuid,

    pub secret_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecretRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(organization_id: uuid::Uuid, secret_id: uuid::Uuid) -> Self {
        Self {
            organization_id,
            secret_id,
            extra: serde_json::Map::new(),
        }
    }
}
