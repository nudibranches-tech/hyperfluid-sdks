// this file is @generated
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
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GithubRunnerPoolEgressFlowsResponse {
    pub flows: Vec<EgressFlowSummaryDto>,

    /// `"{harbor_id}/{pool_name}"` — see [`pool_resource_id`].
    pub resource_id: String,

    pub resource_type: String,

    /// Effective lookback window this response covers, in seconds.
    pub window_secs: i64,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for GithubRunnerPoolEgressFlowsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("flows")?;
        let field_1 = fields.required("resource_id")?;
        let field_2 = fields.required("resource_type")?;
        let field_3 = fields.required("window_secs")?;
        let rest = fields.rest()?;
        Ok(Self {
            flows: field_0,
            resource_id: field_1,
            resource_type: field_2,
            window_secs: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GithubRunnerPoolEgressFlowsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("flows", &self.flows)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("resource_type", &self.resource_type)?;
        out.put("window_secs", &self.window_secs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GithubRunnerPoolEgressFlowsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GithubRunnerPoolEgressFlowsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
