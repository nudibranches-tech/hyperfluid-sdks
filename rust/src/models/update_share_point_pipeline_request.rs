// this file is @generated
use serde::{Deserialize, Serialize};

use super::update_share_point_source_config::UpdateSharePointSourceConfig;

/// Update a SharePoint connector's settings without recreating the pipeline.
///
/// Every field here states the value the connector should end up with, the
/// same "not a patch" contract [`UpdatePipelineRequest`] already uses for
/// `suspend`/`max_duration_minutes` - except the credential pair, which is the
/// one field the console can never echo back into a form (it is never
/// resolved server-side, let alone sent to the browser). Leaving both
/// `client_secret` and `client_secret_secret` unset means "keep the credential
/// this connector already has"; naming exactly one replaces it, the same
/// choice [`api_key::exactly_one_key`] enforces at creation.
///
/// `pipeline.name`/`id`, `harbor_id` and text extraction are deliberately
/// absent: a pipeline's name is its identity and never changes, and moving a
/// connector to a different Harbor means moving its CRD to a different
/// namespace, which is not a field update. Extraction is a structural change
/// (new steps, new Trino connections), not a value swap, so it stays
/// read-only from this endpoint too.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct UpdateSharePointPipelineRequest {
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

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateSharePointPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_name: impl Into<String>, source: UpdateSharePointSourceConfig) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            destination_prefix: None,
            schedule: None,
            source,
            extra: serde_json::Map::new(),
        }
    }
}
