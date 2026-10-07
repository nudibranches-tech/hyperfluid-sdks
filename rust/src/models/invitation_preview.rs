// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct InvitationPreview {
    pub email: String,

    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub inviter_name: String,

    pub is_accepted: bool,

    pub is_declined: bool,

    pub is_expired: bool,

    pub organization_name: String,

    pub organization_slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationPreview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        email: impl Into<String>,
        expires_at: chrono::DateTime<chrono::Utc>,
        inviter_name: impl Into<String>,
        is_accepted: bool,
        is_declined: bool,
        is_expired: bool,
        organization_name: impl Into<String>,
        organization_slug: impl Into<String>,
    ) -> Self {
        Self {
            email: email.into(),
            expires_at,
            inviter_name: inviter_name.into(),
            is_accepted,
            is_declined,
            is_expired,
            organization_name: organization_name.into(),
            organization_slug: organization_slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}
