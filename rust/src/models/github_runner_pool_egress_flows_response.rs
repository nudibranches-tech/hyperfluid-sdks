// this file is @generated
use serde::{Deserialize, Serialize};

use super::egress_flow_summary_dto::EgressFlowSummaryDto;

/// Aggregated egress flows for one CI Farm runner pool, forwarded and blocked.
///
/// Scoped to the pool the same way the logs are — by the
/// `hyperfluid.io/github-runner` pod label — because runner pods are ephemeral
/// (ARC replaces them after every job) and every pool of a harbor shares one
/// namespace, so neither the pod name nor the namespace identifies a pool.
///
/// Best-effort by construction: Hubble Relay keeps a bounded in-memory ring
/// buffer, so this answers "what happened in the last few minutes", never "what
/// has this pool ever dialled". That is the right shape for the job it does —
/// a user reads it right after a workflow step failed, and the destination they
/// need is the one that was just blocked.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GithubRunnerPoolEgressFlowsResponse {
    pub flows: Vec<EgressFlowSummaryDto>,

    /// `"{harbor_id}/{pool_name}"` — see [`pool_resource_id`].
    pub resource_id: String,

    pub resource_type: String,

    /// Effective lookback window this response covers, in seconds.
    pub window_secs: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubRunnerPoolEgressFlowsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        flows: Vec<EgressFlowSummaryDto>,
        resource_id: impl Into<String>,
        resource_type: impl Into<String>,
        window_secs: i64,
    ) -> Self {
        Self {
            flows,
            resource_id: resource_id.into(),
            resource_type: resource_type.into(),
            window_secs,
            extra: serde_json::Map::new(),
        }
    }
}
