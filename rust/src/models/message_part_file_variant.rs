// this file is @generated
use serde::{Deserialize, Serialize};

/// A file attached to the turn — today the images a user pastes or drops
/// in the composer. The BYTES stay out of the message list: opencode stores
/// them as a `data:` URL on the part, and a thread with a few screenshots
/// would re-download megabytes on every refetch during a turn. When
/// `embedded` is true they are served by
/// `GET …/messages/{mid}/parts/{pid}/content` instead.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct MessagePartFileVariant {
    /// True when opencode holds the bytes with the message (`data:` URL) —
    /// i.e. the part-content endpoint can serve them. False for parts that
    /// only reference a path (`file://` @-mentions from other clients).
    pub embedded: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub filename: Option<String>,

    /// opencode part id (`prt_...`); also the `{pid}` of the content endpoint.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<String>,

    pub kind: String,

    /// MIME type as opencode recorded it (e.g. `image/png`).
    pub mime: String,

    /// Decoded size in bytes, when the content is embedded.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub size: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartFileVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(embedded: bool, mime: impl Into<String>) -> Self {
        Self {
            embedded,
            filename: None,
            id: None,
            kind: "file".into(),
            mime: mime.into(),
            size: None,
            extra: serde_json::Map::new(),
        }
    }
}
