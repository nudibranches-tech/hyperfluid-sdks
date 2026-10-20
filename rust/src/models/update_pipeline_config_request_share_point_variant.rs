// this file is @generated
use serde::{Deserialize, Serialize};

use super::update_share_point_source_config::UpdateSharePointSourceConfig;

/// SharePoint: update the site, library, folder, Entra ID credential or
/// destination of an existing connector.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdatePipelineConfigRequestSharePointVariant {
    /// HFBucket CRD name (must be Ready). The destination is resolved in the
    /// harbor that owns the bucket, which may differ from the pipeline's.
    pub bucket_name: String,

    /// Optional prefix path within the destination bucket
    #[serde(skip_serializing_if = "Option::is_none")]
    pub destination_prefix: Option<String>,

    /// New cron expression or `"one_off"`. Omit to leave the schedule
    /// unchanged. Must keep the pipeline's existing run cadence *kind* - a
    /// one-off connector cannot become recurring through this endpoint, and
    /// vice versa, because that also means swapping the underlying
    /// Kubernetes `Job` for a `CronJob` (or back), which the operator does
    /// not do to a live pipeline. Delete and recreate the connector to change
    /// that.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub schedule: Option<String>,

    pub source: UpdateSharePointSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineConfigRequestSharePointVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_name: impl Into<String>, source: UpdateSharePointSourceConfig) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            destination_prefix: None,
            schedule: None,
            source,
            r#type: "share_point".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `destination_prefix`.
    #[must_use]
    pub fn destination_prefix(mut self, destination_prefix: impl Into<String>) -> Self {
        self.destination_prefix = Some(destination_prefix.into());
        self
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(schedule.into());
        self
    }
}
