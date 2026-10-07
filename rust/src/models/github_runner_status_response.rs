// this file is @generated
use serde::{Deserialize, Serialize};

/// Lifecycle status of the pool, derived from the CR `.status` subresource.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GithubRunnerStatusResponse {
    /// Total live runner pods (idle + busy).
    pub current_runners: i32,

    /// Runners in a failed state.
    pub failed_runners: i32,

    /// Human-readable status message (last error or transition reason).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    /// Runners still starting up.
    pub pending_runners: i32,

    /// `"Pending"`, `"Provisioning"`, `"Running"`, `"Failed"`; `null` before
    /// the operator acts on the CR.
    ///
    /// Also `"Terminating"` — not a CR phase, but derived from
    /// `metadata.deletionTimestamp`: a deleted pool stays listable until the
    /// operator's finalizer releases, and reporting the phase it had before the
    /// delete would render it as a healthy pool.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    /// The scale-set name this pool is registered under with GitHub — the
    /// exact value a workflow must put in `runs-on:`. Either the pool's
    /// `runs_on` or, when that is unset, the name the operator derives (it is
    /// namespace-scoped, so two harbors of one org can both run a pool called
    /// `ci`). Published by the operator, so it is `null` until it has
    /// reconciled the CR.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub runner_scale_set_name: Option<String>,

    /// Runners currently executing a job.
    pub running_runners: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubRunnerStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current_runners: i32,
        failed_runners: i32,
        pending_runners: i32,
        running_runners: i32,
    ) -> Self {
        Self {
            current_runners,
            failed_runners,
            message: None,
            pending_runners,
            phase: None,
            runner_scale_set_name: None,
            running_runners,
            extra: serde_json::Map::new(),
        }
    }
}
