// this file is @generated
use serde::{Deserialize, Serialize};

use super::setup_outcome::SetupOutcome;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DevWorkstationSetupReportResponse {
    /// Exit code parsed from the failure marker, when the run failed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub exit_code: Option<i32>,

    /// RFC3339 timestamp of the run's completion/failure marker.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub finished_at: Option<String>,

    /// The raw marker line the verdict was derived from.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    pub outcome: SetupOutcome,

    pub output_truncated: bool,

    /// The script's own output for the reported run, oldest first, with the
    /// log prefix stripped. Capped; `output_truncated` says whether lines were
    /// dropped.
    pub script_output: Vec<String>,

    /// RFC3339 timestamp of the run's start marker.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub started_at: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationSetupReportResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(outcome: SetupOutcome, output_truncated: bool, script_output: Vec<String>) -> Self {
        Self {
            exit_code: None,
            finished_at: None,
            message: None,
            outcome,
            output_truncated,
            script_output,
            started_at: None,
            extra: serde_json::Map::new(),
        }
    }
}
