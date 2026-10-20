// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AtlasAssistantRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub article_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub locale: Option<String>,

    pub question: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasAssistantRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(question: impl Into<String>) -> Self {
        Self {
            article_id: None,
            locale: None,
            question: question.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `article_id`.
    #[must_use]
    pub fn article_id(mut self, article_id: impl Into<String>) -> Self {
        self.article_id = Some(article_id.into());
        self
    }

    /// Sets `locale`.
    #[must_use]
    pub fn locale(mut self, locale: impl Into<String>) -> Self {
        self.locale = Some(locale.into());
        self
    }
}
