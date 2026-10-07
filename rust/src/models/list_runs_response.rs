// this file is @generated
use serde::{Deserialize, Serialize};

use super::pipeline_run::PipelineRun;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ListRunsResponse {
    pub runs: Vec<PipelineRun>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListRunsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(runs: Vec<PipelineRun>) -> Self {
        Self {
            runs,
            extra: serde_json::Map::new(),
        }
    }
}
