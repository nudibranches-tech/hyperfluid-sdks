// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct VirtualMachineUserResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The user has a generated password (readable through its credentials).
    pub has_password: bool,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    pub slug: String,

    /// Secret-manager name of the SSH public key authorized on the account.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ssh_key_secret_name: Option<String>,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub username: String,

    pub virtual_machine_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineUserResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        has_password: bool,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        username: impl Into<String>,
        virtual_machine_id: uuid::Uuid,
    ) -> Self {
        Self {
            conditions: None,
            created_at,
            has_password,
            id,
            organization_id,
            phase: None,
            slug: slug.into(),
            ssh_key_secret_name: None,
            tags,
            updated_at,
            username: username.into(),
            virtual_machine_id,
            extra: serde_json::Map::new(),
        }
    }
}
