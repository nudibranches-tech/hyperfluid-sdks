// this file is @generated
use serde::{Deserialize, Serialize};

use super::install_media::InstallMedia;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct VirtualMachineResponse {
    /// Observed guest capabilities: which consoles are attached, whether the
    /// guest agent is connected, and the guest OS when it reports one. `None`
    /// until the operator has seen a `VirtualMachineInstance`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub capabilities: Option<serde_json::Value>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub conditions: Option<serde_json::Value>,

    pub cpu: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub disk: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub image_key: String,

    pub image_source_ref: String,

    /// Percentage of the root disk imported so far; present only while the
    /// import runs.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub import_progress: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub install_media: Option<InstallMedia>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub ip_address: Option<String>,

    pub memory: String,

    pub name: String,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    pub running: bool,

    pub slug: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub user_data_secret_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub vmi_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        disk: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        image_key: impl Into<String>,
        image_source_ref: impl Into<String>,
        memory: impl Into<String>,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        running: bool,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            capabilities: None,
            conditions: None,
            cpu: cpu.into(),
            created_at,
            description: None,
            disk: disk.into(),
            harbor_id,
            id,
            image_key: image_key.into(),
            image_source_ref: image_source_ref.into(),
            import_progress: None,
            install_media: None,
            ip_address: None,
            memory: memory.into(),
            name: name.into(),
            organization_id,
            phase: None,
            running,
            slug: slug.into(),
            tags,
            updated_at,
            user_data_secret_name: None,
            vmi_name: None,
            extra: serde_json::Map::new(),
        }
    }
}
