// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct QuestionReplyRequest {
    /// User answers in the order of the request's questions. Each answer is
    /// the list of selected option labels (or one custom free-text answer);
    /// a single-select question sends a one-element list.
    pub answers: Vec<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuestionReplyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(answers: Vec<Vec<String>>) -> Self {
        Self {
            answers,
            extra: serde_json::Map::new(),
        }
    }
}
