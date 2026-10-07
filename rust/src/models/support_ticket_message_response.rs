// this file is @generated
use serde::{Deserialize, Serialize};

use super::message_author_kind::MessageAuthorKind;

/// One message in a thread.
///
/// There is no `internal_note` field, and that is deliberate: the tenant read
/// filters internal notes out in SQL, so a flag here could only ever be
/// `false` — and publishing it would invite a future caller to trust it
/// instead of the query.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SupportTicketMessageResponse {
    pub author_display: String,

    pub author_kind: MessageAuthorKind,

    pub body_markdown: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    pub ticket_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SupportTicketMessageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        author_display: impl Into<String>,
        author_kind: MessageAuthorKind,
        body_markdown: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        ticket_id: uuid::Uuid,
    ) -> Self {
        Self {
            author_display: author_display.into(),
            author_kind,
            body_markdown: body_markdown.into(),
            created_at,
            id,
            ticket_id,
            extra: serde_json::Map::new(),
        }
    }
}
