// this file is @generated
use serde::{Deserialize, Serialize};

use super::question_option::QuestionOption;

/// One question inside a pending question request.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct QuestionInfo {
    /// True when a free-text custom answer is allowed (opencode defaults to
    /// allowing it when the field is absent).
    pub custom: bool,

    /// Very short label (chip/tag) for the question.
    pub header: String,

    /// True when several options may be selected.
    pub multiple: bool,

    /// The available choices.
    pub options: Vec<QuestionOption>,

    /// The complete question to ask the user.
    pub question: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuestionInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        custom: bool,
        header: impl Into<String>,
        multiple: bool,
        options: Vec<QuestionOption>,
        question: impl Into<String>,
    ) -> Self {
        Self {
            custom,
            header: header.into(),
            multiple,
            options,
            question: question.into(),
            extra: serde_json::Map::new(),
        }
    }
}
