// this file is @generated
use super::{
    instruction_choice::InstructionChoice, instruction_outcome::InstructionOutcome,
    plan_view::PlanView, proposal_view::ProposalView, run_view::RunView,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InstructionResult {
    /// The Builder's answer to a question (`answered`); its question, when it asks one with
    /// `choices`.
    pub answer: Option<String>,

    /// The Change the instruction went into: another one when the person chose a new change.
    pub change_id: uuid::Uuid,

    /// The ways the Builder offers to go, each with what it would need approved: the person picks
    /// one (`answered`). Empty otherwise.
    pub choices: Vec<InstructionChoice>,

    pub outcome: InstructionOutcome,

    pub plan: Option<PlanView>,

    pub proposal: Option<ProposalView>,

    pub run: Option<RunView>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstructionResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        change_id: uuid::Uuid,
        choices: Vec<InstructionChoice>,
        outcome: impl Into<InstructionOutcome>,
    ) -> Self {
        Self {
            answer: None,
            change_id,
            choices,
            outcome: outcome.into(),
            plan: None,
            proposal: None,
            run: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InstructionResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("answer")?;
        let field_1 = fields.required("change_id")?;
        let field_2 = fields.required("choices")?;
        let field_3 = fields.required("outcome")?;
        let field_4 = fields.optional("plan")?;
        let field_5 = fields.optional("proposal")?;
        let field_6 = fields.optional("run")?;
        let rest = fields.rest()?;
        Ok(Self {
            answer: field_0,
            change_id: field_1,
            choices: field_2,
            outcome: field_3,
            plan: field_4,
            proposal: field_5,
            run: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstructionResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "answer", &self.answer)?;
        out.put("change_id", &self.change_id)?;
        out.put("choices", &self.choices)?;
        out.put("outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "plan", &self.plan)?;
        crate::models::codec::put_some(out, "proposal", &self.proposal)?;
        crate::models::codec::put_some(out, "run", &self.run)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstructionResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstructionResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
