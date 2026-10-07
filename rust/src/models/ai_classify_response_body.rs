// this file is @generated
use serde::{Deserialize, Serialize};

use super::ai_classification_result_response::AiClassificationResultResponse;

/// Response for AI classification operation.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiClassifyResponseBody {
    pub classified_count: i64,

    pub failed_count: i64,

    pub results: Vec<AiClassificationResultResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiClassifyResponseBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        classified_count: i64,
        failed_count: i64,
        results: Vec<AiClassificationResultResponse>,
    ) -> Self {
        Self {
            classified_count,
            failed_count,
            results,
            extra: serde_json::Map::new(),
        }
    }
}
