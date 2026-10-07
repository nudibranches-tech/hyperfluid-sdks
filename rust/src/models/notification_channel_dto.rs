// this file is @generated
use serde::{Deserialize, Serialize};

use super::channel_kind::ChannelKind;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct NotificationChannelDto {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub enabled: bool,

    pub id: uuid::Uuid,

    pub kind: ChannelKind,

    pub name: String,

    /// Email channels only. Empty means "the organization's admins".
    pub recipients: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Webhook channels only, and deliberately truncated — the full URL is a
    /// credential.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub url_masked: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NotificationChannelDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        id: uuid::Uuid,
        kind: ChannelKind,
        name: impl Into<String>,
        recipients: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            enabled,
            id,
            kind,
            name: name.into(),
            recipients,
            updated_at,
            url_masked: None,
            extra: serde_json::Map::new(),
        }
    }
}
