// this file is @generated
use super::workload_egress_status::WorkloadEgressStatus;

/// Lifecycle status of the pool.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GithubRunnerStatusResponse {
    /// Total live runner pods (idle + busy).
    pub current_runners: i32,

    pub egress: Option<WorkloadEgressStatus>,

    /// Runners in a failed state.
    pub failed_runners: i32,

    /// Human-readable status message (last error or transition reason).
    pub message: Option<String>,

    /// Runners still starting up.
    pub pending_runners: i32,

    /// `"Pending"`, `"Provisioning"`, `"Running"`, `"Failed"`; `null` until the platform has
    /// reported it.
    pub phase: Option<String>,

    /// The scale-set name this pool is registered under with GitHub — the exact value a workflow
    /// must put in `runs-on:`. Either the pool's `runs_on` or, when that is unset, the name the
    /// platform derives (it is namespace-scoped, so two harbors of one org can both run a pool
    /// called `ci`). `null` until the platform has published it.
    pub runner_scale_set_name: Option<String>,

    /// Runners currently executing a job.
    pub running_runners: i32,

    /// Properties this version of the SDK does not know, sent back as received.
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
            egress: None,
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

impl crate::models::codec::Decode for GithubRunnerStatusResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("current_runners")?;
        let field_1 = fields.optional("egress")?;
        let field_2 = fields.required("failed_runners")?;
        let field_3 = fields.optional("message")?;
        let field_4 = fields.required("pending_runners")?;
        let field_5 = fields.optional("phase")?;
        let field_6 = fields.optional("runner_scale_set_name")?;
        let field_7 = fields.required("running_runners")?;
        let rest = fields.rest()?;
        Ok(Self {
            current_runners: field_0,
            egress: field_1,
            failed_runners: field_2,
            message: field_3,
            pending_runners: field_4,
            phase: field_5,
            runner_scale_set_name: field_6,
            running_runners: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GithubRunnerStatusResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("current_runners", &self.current_runners)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        out.put("failed_runners", &self.failed_runners)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("pending_runners", &self.pending_runners)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "runner_scale_set_name", &self.runner_scale_set_name)?;
        out.put("running_runners", &self.running_runners)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GithubRunnerStatusResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GithubRunnerStatusResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
