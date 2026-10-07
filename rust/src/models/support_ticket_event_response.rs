// this file is @generated
use serde::{Deserialize, Serialize};

use super::message_author_kind::MessageAuthorKind;

/// One timeline entry.
///
/// On the tenant plane `actor_display` has already been redacted to a generic
/// label for a platform actor, and assignment rows are absent entirely — both
/// in SQL, by `list_events_for_tenant`. Which member of the platform team
/// acted is internal routing, exactly as it is on [`SupportTicketResponse`];
/// the timeline is the one surface where that could otherwise leak, because
/// `PlatformAdminIdentity::actor()` is an email address.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SupportTicketEventResponse {
    pub actor_display: String,

    pub actor_kind: MessageAuthorKind,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_value: Option<String>,

    pub id: uuid::Uuid,

    pub kind: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_value: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SupportTicketEventResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_display: impl Into<String>,
        actor_kind: MessageAuthorKind,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        kind: impl Into<String>,
    ) -> Self {
        Self {
            actor_display: actor_display.into(),
            actor_kind,
            created_at,
            from_value: None,
            id,
            kind: kind.into(),
            to_value: None,
            extra: serde_json::Map::new(),
        }
    }
}
