// this file is @generated
use serde::{Deserialize, Serialize};

/// An invitation row as returned to API callers.
///
/// The token itself is deliberately absent: only its SHA-256 hash is persisted
/// (`token_hash`), and the raw token is delivered to the invitee by email. This
/// keeps the org-viewer-gated list endpoint from ever exposing a usable token.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrganizationInvitation {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub email: String,

    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    /// `None` for owner-bootstrap invitations sent by the platform cockpit,
    /// whose admins are not console users.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub invited_by: Option<uuid::Uuid>,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub responded_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub role_id: Option<uuid::Uuid>,

    pub status: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationInvitation {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        email: impl Into<String>,
        expires_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        status: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            email: email.into(),
            expires_at,
            id,
            invited_by: None,
            organization_id,
            responded_at: None,
            role_id: None,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}
