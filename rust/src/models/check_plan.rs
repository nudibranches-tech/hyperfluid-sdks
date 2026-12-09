// this file is @generated
use super::{
    check_plan_state::CheckPlanState, planned_step::PlannedStep, unwritten_reason::UnwrittenReason,
};

/// The check a release carries for one Example of its Spec version.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CheckPlan {
    pub example: String,

    /// What the model or the Spec said, as it said it (an error, the refused fields).
    pub reason: Option<String>,

    pub reason_code: Option<UnwrittenReason>,

    pub state: CheckPlanState,

    /// The steps of a written check, in order; empty otherwise.
    pub steps: Vec<PlannedStep>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CheckPlan {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        example: impl Into<String>,
        state: impl Into<CheckPlanState>,
        steps: Vec<PlannedStep>,
    ) -> Self {
        Self {
            example: example.into(),
            reason: None,
            reason_code: None,
            state: state.into(),
            steps,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CheckPlan {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("example")?;
        let field_1 = fields.optional("reason")?;
        let field_2 = fields.optional("reason_code")?;
        let field_3 = fields.required("state")?;
        let field_4 = fields.required("steps")?;
        let rest = fields.rest()?;
        Ok(Self {
            example: field_0,
            reason: field_1,
            reason_code: field_2,
            state: field_3,
            steps: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CheckPlan {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("example", &self.example)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::put_some(out, "reason_code", &self.reason_code)?;
        out.put("state", &self.state)?;
        out.put("steps", &self.steps)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CheckPlan {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CheckPlan {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
