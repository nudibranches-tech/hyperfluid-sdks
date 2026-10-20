// this file is @generated
use serde::{Deserialize, Serialize};

use super::{available_image::AvailableImage, resolved_image::ResolvedImage};

/// Current state of a Git image source. History lives in the console
/// database, never here.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ImageSourceStatus {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub available: Option<AvailableImage>,

    /// sha256 of the resolved entry; only a change rolls the app out.
    #[serde(rename = "entryHash", skip_serializing_if = "Option::is_none")]
    pub entry_hash: Option<String>,

    /// Why the last check failed. Cleared by the next successful one.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    /// ETag sent as `If-None-Match` on the next check.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub etag: Option<String>,

    /// Provider blob SHA of the whole file.
    #[serde(rename = "fileSha", skip_serializing_if = "Option::is_none")]
    pub file_sha: Option<String>,

    /// Last time `entryHash` changed and the app rolled out (RFC 3339).
    #[serde(rename = "lastAppliedAt", skip_serializing_if = "Option::is_none")]
    pub last_applied_at: Option<String>,

    /// Last check attempt (RFC 3339), successful or not.
    #[serde(rename = "lastAttemptAt", skip_serializing_if = "Option::is_none")]
    pub last_attempt_at: Option<String>,

    /// `hyperfluid.nudibranches.tech/check-requested-at` annotation the
    /// operator last acted on.
    #[serde(
        rename = "lastObservedCheckRequestedAt",
        skip_serializing_if = "Option::is_none"
    )]
    pub last_observed_check_requested_at: Option<String>,

    /// `hyperfluid.nudibranches.tech/sync-requested-at` annotation the
    /// operator last acted on.
    #[serde(
        rename = "lastObservedSyncRequestedAt",
        skip_serializing_if = "Option::is_none"
    )]
    pub last_observed_sync_requested_at: Option<String>,

    /// Last successful check (RFC 3339), changed or not.
    #[serde(rename = "lastSyncedAt", skip_serializing_if = "Option::is_none")]
    pub last_synced_at: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolved: Option<ResolvedImage>,

    /// Branch name, or the tag the pattern selected.
    #[serde(rename = "resolvedRef", skip_serializing_if = "Option::is_none")]
    pub resolved_ref: Option<String>,

    /// Commit the applied entry came from.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub revision: Option<String>,

    /// Why the source is checked as manual although it asks for automatic
    /// sync, e.g. the organization turned automatic sync off.
    #[serde(rename = "syncPolicyReason", skip_serializing_if = "Option::is_none")]
    pub sync_policy_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageSourceStatus {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            available: None,
            entry_hash: None,
            error: None,
            etag: None,
            file_sha: None,
            last_applied_at: None,
            last_attempt_at: None,
            last_observed_check_requested_at: None,
            last_observed_sync_requested_at: None,
            last_synced_at: None,
            resolved: None,
            resolved_ref: None,
            revision: None,
            sync_policy_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}
