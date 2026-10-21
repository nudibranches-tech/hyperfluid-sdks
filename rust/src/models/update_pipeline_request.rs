// this file is @generated
use serde::{Deserialize, Serialize};

/// Request body for PATCH /organizations/{org_id}/pipelines/{pipeline_id}
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdatePipelineRequest {
    /// Wall-clock budget for one run, in minutes (1..=1440), or `null` to hand
    /// the budget back to the schedule — three times its interval, clamped into
    /// 15 minutes ..= 6 hours.
    ///
    /// Applied as stated rather than as a patch, like `suspend` beside it: this
    /// is the value the pipeline should end up with. An omitted field therefore
    /// means "automatic", which is what every pipeline had before the column
    /// existed, so a caller written against the older shape is unaffected.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub max_duration_minutes: Option<Option<i32>>,

    /// When true the underlying CronJob is suspended (no new runs will be scheduled).
    pub suspend: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(suspend: bool) -> Self {
        Self {
            max_duration_minutes: None,
            suspend,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `max_duration_minutes`.
    #[must_use]
    pub fn max_duration_minutes(mut self, max_duration_minutes: impl Into<i32>) -> Self {
        self.max_duration_minutes = Some(Some(max_duration_minutes.into()));
        self
    }

    /// Sends `max_duration_minutes` as `null`, clearing it.
    #[must_use]
    pub fn clear_max_duration_minutes(mut self) -> Self {
        self.max_duration_minutes = Some(None);
        self
    }
}
