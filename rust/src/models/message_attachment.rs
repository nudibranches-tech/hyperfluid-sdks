// this file is @generated
use serde::{Deserialize, Serialize};

/// One image attached to a user turn. The BFF re-encodes it as the `data:`
/// URL `file` part opencode expects — verified on opencode 1.18.18: a
/// `{ type: "file", mime, filename, url: "data:<mime>;base64,…" }` part is
/// accepted on `/session/{id}/message`, stored verbatim in the message list,
/// and handed to the model as an image.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct MessageAttachment {
    /// Raw bytes, standard base64 (NO `data:` prefix). Decoded size ≤ 5 MiB.
    pub data: String,

    /// Original file name, shown in the transcript. Sanitized before forwarding.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub filename: Option<String>,

    /// Image MIME type; one of `image/png`, `image/jpeg`, `image/gif`,
    /// `image/webp`.
    pub mime: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessageAttachment {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: impl Into<String>, mime: impl Into<String>) -> Self {
        Self {
            data: data.into(),
            filename: None,
            mime: mime.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `filename`.
    #[must_use]
    pub fn filename(mut self, filename: impl Into<String>) -> Self {
        self.filename = Some(filename.into());
        self
    }
}
