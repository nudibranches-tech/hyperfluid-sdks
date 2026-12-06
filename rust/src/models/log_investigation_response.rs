// this file is @generated
use super::{
    investigation_subject_view::InvestigationSubjectView,
    log_investigation_event::LogInvestigationEvent,
    log_investigation_result::LogInvestigationResult, log_view::LogView, masked_count::MaskedCount,
    pause_reason::PauseReason, run_outcome::RunOutcome, run_status::RunStatus,
    selected_log_line::SelectedLogLine,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub elapsed_ms: i64,

    pub events: Vec<LogInvestigationEvent>,

    pub feedback_useful: Option<bool>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    /// The lines the run started from, as masked before they reached the model.
    pub lines: Vec<SelectedLogLine>,

    pub masked: MaskedCount,

    pub model: String,

    pub outcome: Option<RunOutcome>,

    pub pause_reason: Option<PauseReason>,

    pub question: Option<String>,

    pub result: Option<LogInvestigationResult>,

    pub status: RunStatus,

    pub step: i32,

    pub steps_max: i32,

    pub subject: InvestigationSubjectView,

    pub tokens_max: i64,

    pub tokens_used: i64,

    pub turn: i32,

    pub view: LogView,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        elapsed_ms: i64,
        events: Vec<LogInvestigationEvent>,
        id: uuid::Uuid,
        lines: Vec<SelectedLogLine>,
        masked: MaskedCount,
        model: impl Into<String>,
        status: impl Into<RunStatus>,
        step: i32,
        steps_max: i32,
        subject: InvestigationSubjectView,
        tokens_max: i64,
        tokens_used: i64,
        turn: i32,
        view: LogView,
    ) -> Self {
        Self {
            created_at,
            elapsed_ms,
            events,
            feedback_useful: None,
            finished_at: None,
            id,
            lines,
            masked,
            model: model.into(),
            outcome: None,
            pause_reason: None,
            question: None,
            result: None,
            status: status.into(),
            step,
            steps_max,
            subject,
            tokens_max,
            tokens_used,
            turn,
            view,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("elapsed_ms")?;
        let field_2 = fields.required("events")?;
        let field_3 = fields.optional("feedback_useful")?;
        let field_4 = fields.optional("finished_at")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("lines")?;
        let field_7 = fields.required("masked")?;
        let field_8 = fields.required("model")?;
        let field_9 = fields.optional("outcome")?;
        let field_10 = fields.optional("pause_reason")?;
        let field_11 = fields.optional("question")?;
        let field_12 = fields.optional("result")?;
        let field_13 = fields.required("status")?;
        let field_14 = fields.required("step")?;
        let field_15 = fields.required("steps_max")?;
        let field_16 = fields.required("subject")?;
        let field_17 = fields.required("tokens_max")?;
        let field_18 = fields.required("tokens_used")?;
        let field_19 = fields.required("turn")?;
        let field_20 = fields.required("view")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            elapsed_ms: field_1,
            events: field_2,
            feedback_useful: field_3,
            finished_at: field_4,
            id: field_5,
            lines: field_6,
            masked: field_7,
            model: field_8,
            outcome: field_9,
            pause_reason: field_10,
            question: field_11,
            result: field_12,
            status: field_13,
            step: field_14,
            steps_max: field_15,
            subject: field_16,
            tokens_max: field_17,
            tokens_used: field_18,
            turn: field_19,
            view: field_20,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("elapsed_ms", &self.elapsed_ms)?;
        out.put("events", &self.events)?;
        crate::models::codec::put_some(out, "feedback_useful", &self.feedback_useful)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("id", &self.id)?;
        out.put("lines", &self.lines)?;
        out.put("masked", &self.masked)?;
        out.put("model", &self.model)?;
        crate::models::codec::put_some(out, "outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "pause_reason", &self.pause_reason)?;
        crate::models::codec::put_some(out, "question", &self.question)?;
        crate::models::codec::put_some(out, "result", &self.result)?;
        out.put("status", &self.status)?;
        out.put("step", &self.step)?;
        out.put("steps_max", &self.steps_max)?;
        out.put("subject", &self.subject)?;
        out.put("tokens_max", &self.tokens_max)?;
        out.put("tokens_used", &self.tokens_used)?;
        out.put("turn", &self.turn)?;
        out.put("view", &self.view)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
