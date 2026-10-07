// this file is @generated
use serde::{Deserialize, Serialize};

use super::pipeline_run::PipelineRun;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GetRunResponse {
    pub run: PipelineRun,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GetRunResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(run: PipelineRun) -> Self {
        Self {
            run,
            extra: serde_json::Map::new(),
        }
    }
}
