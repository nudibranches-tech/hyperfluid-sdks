// this file is @generated
use serde::{Deserialize, Serialize};

/// One release note as tenants see it. Deliberately narrower than the stored
/// row: `published` is always true here, and `created_at`/`updated_at` are
/// authoring metadata that would only invite the console to display an edit
/// date instead of the release date.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ChangelogEntryResponse {
    /// False for entries that belong in the history without popping the
    /// what's-new dialog (a small patch note).
    pub announce: bool,

    pub body_markdown: String,

    /// Stable identity, and the console's "already seen" key — unchanged by
    /// edits to the body, so amending a note does not re-notify every user.
    pub id: uuid::Uuid,

    pub published_at: chrono::DateTime<chrono::Utc>,

    pub title: String,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChangelogEntryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        announce: bool,
        body_markdown: impl Into<String>,
        id: uuid::Uuid,
        published_at: chrono::DateTime<chrono::Utc>,
        title: impl Into<String>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            announce,
            body_markdown: body_markdown.into(),
            id,
            published_at,
            title: title.into(),
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}
