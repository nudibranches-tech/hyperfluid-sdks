// this file is @generated
use serde::{Deserialize, Serialize};

use super::channel_kind::ChannelKind;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ChannelBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    pub kind: ChannelKind,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub recipients: Option<Vec<String>>,

    /// Webhook kinds only, rejected for email. Required on create; on update,
    /// omitting it keeps the stored URL — reads never return it in full, so a
    /// caller cannot echo it back.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChannelBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: ChannelKind, name: impl Into<String>) -> Self {
        Self {
            enabled: None,
            kind,
            name: name.into(),
            recipients: None,
            url: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `recipients`.
    #[must_use]
    pub fn recipients(mut self, recipients: impl Into<Vec<String>>) -> Self {
        self.recipients = Some(recipients.into());
        self
    }

    /// Sets `url`.
    #[must_use]
    pub fn url(mut self, url: impl Into<String>) -> Self {
        self.url = Some(url.into());
        self
    }
}
