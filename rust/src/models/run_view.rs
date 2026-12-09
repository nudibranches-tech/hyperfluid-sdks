// this file is @generated
use super::{
    run_commits::RunCommits, run_error::RunError, run_stage::RunStage, run_step::RunStep,
    transcript_meta::TranscriptMeta, ygg_run_status::YggRunStatus,
};

/// A run as the Change and the Timeline show it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunView {
    pub attempt: i32,

    pub change_id: uuid::Uuid,

    pub commits: Option<RunCommits>,

    /// What the run cost, in millionths of a US dollar, when the provider says.
    pub cost_micros: Option<i64>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub error: Option<RunError>,

    /// The usual length of the current stage on this product, from its last runs.
    pub eta_seconds: Option<i64>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    pub model: Option<String>,

    pub note: Option<String>,

    /// The run succeeded without sending code: the agent found that the code already does what
    /// its Tasks ask, and says why in `summary`. Its Tasks are done.
    pub nothing_to_change: bool,

    /// The person the run acts for, and who pressed Build.
    pub owner_id: uuid::Uuid,

    /// The person's Spec edits the agent rebased over before it pushed.
    pub rebased_over: i32,

    pub stage: Option<RunStage>,

    /// When the current stage began: the elapsed time of the stage.
    pub stage_since: Option<chrono::DateTime<chrono::Utc>>,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    pub status: YggRunStatus,

    /// From the agent's own todo list: "Writing code (k of n steps)".
    pub steps: Vec<RunStep>,

    /// What the agent says it did, and the assumptions it made instead of asking.
    pub summary: Option<String>,

    /// The Tasks the run carries, by key.
    pub task_keys: Vec<String>,

    pub tokens_in: i64,

    pub tokens_out: i64,

    pub transcript: Option<TranscriptMeta>,

    /// The run's workstation waits for room in this environment: what the scheduler says, in a
    /// few words ("0/3 nodes: Insufficient cpu"). Absent while nothing waits.
    pub waiting: Option<String>,

    /// Since when it waits for room.
    pub waiting_since: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attempt: i32,
        change_id: uuid::Uuid,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        nothing_to_change: bool,
        owner_id: uuid::Uuid,
        rebased_over: i32,
        status: impl Into<YggRunStatus>,
        steps: Vec<RunStep>,
        task_keys: Vec<String>,
        tokens_in: i64,
        tokens_out: i64,
    ) -> Self {
        Self {
            attempt,
            change_id,
            commits: None,
            cost_micros: None,
            created_at,
            error: None,
            eta_seconds: None,
            finished_at: None,
            id,
            model: None,
            note: None,
            nothing_to_change,
            owner_id,
            rebased_over,
            stage: None,
            stage_since: None,
            started_at: None,
            status: status.into(),
            steps,
            summary: None,
            task_keys,
            tokens_in,
            tokens_out,
            transcript: None,
            waiting: None,
            waiting_since: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attempt")?;
        let field_1 = fields.required("change_id")?;
        let field_2 = fields.optional("commits")?;
        let field_3 = fields.optional("cost_micros")?;
        let field_4 = fields.required("created_at")?;
        let field_5 = fields.optional("error")?;
        let field_6 = fields.optional("eta_seconds")?;
        let field_7 = fields.optional("finished_at")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.optional("model")?;
        let field_10 = fields.optional("note")?;
        let field_11 = fields.required("nothing_to_change")?;
        let field_12 = fields.required("owner_id")?;
        let field_13 = fields.required("rebased_over")?;
        let field_14 = fields.optional("stage")?;
        let field_15 = fields.optional("stage_since")?;
        let field_16 = fields.optional("started_at")?;
        let field_17 = fields.required("status")?;
        let field_18 = fields.required("steps")?;
        let field_19 = fields.optional("summary")?;
        let field_20 = fields.required("task_keys")?;
        let field_21 = fields.required("tokens_in")?;
        let field_22 = fields.required("tokens_out")?;
        let field_23 = fields.optional("transcript")?;
        let field_24 = fields.optional("waiting")?;
        let field_25 = fields.optional("waiting_since")?;
        let rest = fields.rest()?;
        Ok(Self {
            attempt: field_0,
            change_id: field_1,
            commits: field_2,
            cost_micros: field_3,
            created_at: field_4,
            error: field_5,
            eta_seconds: field_6,
            finished_at: field_7,
            id: field_8,
            model: field_9,
            note: field_10,
            nothing_to_change: field_11,
            owner_id: field_12,
            rebased_over: field_13,
            stage: field_14,
            stage_since: field_15,
            started_at: field_16,
            status: field_17,
            steps: field_18,
            summary: field_19,
            task_keys: field_20,
            tokens_in: field_21,
            tokens_out: field_22,
            transcript: field_23,
            waiting: field_24,
            waiting_since: field_25,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attempt", &self.attempt)?;
        out.put("change_id", &self.change_id)?;
        crate::models::codec::put_some(out, "commits", &self.commits)?;
        crate::models::codec::put_some(out, "cost_micros", &self.cost_micros)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "eta_seconds", &self.eta_seconds)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "note", &self.note)?;
        out.put("nothing_to_change", &self.nothing_to_change)?;
        out.put("owner_id", &self.owner_id)?;
        out.put("rebased_over", &self.rebased_over)?;
        crate::models::codec::put_some(out, "stage", &self.stage)?;
        crate::models::codec::put_some(out, "stage_since", &self.stage_since)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        out.put("status", &self.status)?;
        out.put("steps", &self.steps)?;
        crate::models::codec::put_some(out, "summary", &self.summary)?;
        out.put("task_keys", &self.task_keys)?;
        out.put("tokens_in", &self.tokens_in)?;
        out.put("tokens_out", &self.tokens_out)?;
        crate::models::codec::put_some(out, "transcript", &self.transcript)?;
        crate::models::codec::put_some(out, "waiting", &self.waiting)?;
        crate::models::codec::put_some(out, "waiting_since", &self.waiting_since)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
