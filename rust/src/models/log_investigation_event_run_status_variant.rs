// this file is @generated
use super::{pause_reason::PauseReason, run_outcome::RunOutcome, run_status::RunStatus};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationEventRunStatusVariant {
    pub elapsed_ms: i64,

    pub kind: String,

    pub outcome: Option<RunOutcome>,

    pub pause_reason: Option<PauseReason>,

    pub status: RunStatus,

    pub step: i32,

    pub steps_max: i32,

    pub tokens_max: i64,

    pub tokens_used: i64,

    pub turn: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationEventRunStatusVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        elapsed_ms: i64,
        status: impl Into<RunStatus>,
        step: i32,
        steps_max: i32,
        tokens_max: i64,
        tokens_used: i64,
        turn: i32,
    ) -> Self {
        Self {
            elapsed_ms,
            kind: "run_status".into(),
            outcome: None,
            pause_reason: None,
            status: status.into(),
            step,
            steps_max,
            tokens_max,
            tokens_used,
            turn,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationEventRunStatusVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("elapsed_ms")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.optional("outcome")?;
        let field_3 = fields.optional("pause_reason")?;
        let field_4 = fields.required("status")?;
        let field_5 = fields.required("step")?;
        let field_6 = fields.required("steps_max")?;
        let field_7 = fields.required("tokens_max")?;
        let field_8 = fields.required("tokens_used")?;
        let field_9 = fields.required("turn")?;
        let rest = fields.rest()?;
        Ok(Self {
            elapsed_ms: field_0,
            kind: field_1,
            outcome: field_2,
            pause_reason: field_3,
            status: field_4,
            step: field_5,
            steps_max: field_6,
            tokens_max: field_7,
            tokens_used: field_8,
            turn: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationEventRunStatusVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("elapsed_ms", &self.elapsed_ms)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "pause_reason", &self.pause_reason)?;
        out.put("status", &self.status)?;
        out.put("step", &self.step)?;
        out.put("steps_max", &self.steps_max)?;
        out.put("tokens_max", &self.tokens_max)?;
        out.put("tokens_used", &self.tokens_used)?;
        out.put("turn", &self.turn)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationEventRunStatusVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationEventRunStatusVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
