// this file is @generated
use super::{
    instruct_target::InstructTarget, instruction_choice::InstructionChoice,
    instruction_refusal::InstructionRefusal, instruction_run::InstructionRun,
    instruction_state::InstructionState, proposal_kind::ProposalKind,
    proposed_item_ref::ProposedItemRef,
};

/// One instruction to the Builder and what came of it, the oldest first.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InstructionEntry {
    /// The Builder's answer, when it was a question (`answered`); its question when it offers
    /// `choices`.
    pub answer: Option<String>,

    /// When it was given.
    pub at: chrono::DateTime<chrono::Utc>,

    /// Who gave it.
    pub by: Option<uuid::Uuid>,

    /// The ways the Builder offers to go, each with what it would need approved; the person picks
    /// one (`POST …/instructions/{id}/choose`).
    pub choices: Vec<InstructionChoice>,

    /// The choice the person picked, 0-based.
    pub chosen: Option<i32>,

    /// How many proposed edits were dropped.
    pub dropped: i32,

    pub error: Option<InstructionRefusal>,

    /// The run whose gaps these Spec edits are: no person gave this instruction, the Builder
    /// proposed what the Spec lacked for that run's Tasks.
    pub from_run: Option<uuid::Uuid>,

    /// The kept instruction (W4-E1); absent for one given before instructions were kept, or for a
    /// run started without one.
    pub id: Option<uuid::Uuid>,

    /// The items written to the branch for it, by key.
    pub kept: Vec<String>,

    /// The new Change its edits went into, when the person chose a new change.
    pub moved_to: Option<uuid::Uuid>,

    /// It is the proposal that waits on the Change now.
    pub pending: bool,

    pub proposal_kind: Option<ProposalKind>,

    /// The Spec edits the Builder proposed for it.
    pub proposed: Vec<ProposedItemRef>,

    pub run: Option<InstructionRun>,

    pub state: InstructionState,

    pub target: Option<InstructTarget>,

    /// The person's words; absent for a run started without one (Build it).
    pub text: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstructionEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        at: chrono::DateTime<chrono::Utc>,
        choices: Vec<InstructionChoice>,
        dropped: i32,
        kept: Vec<String>,
        pending: bool,
        proposed: Vec<ProposedItemRef>,
        state: impl Into<InstructionState>,
    ) -> Self {
        Self {
            answer: None,
            at,
            by: None,
            choices,
            chosen: None,
            dropped,
            error: None,
            from_run: None,
            id: None,
            kept,
            moved_to: None,
            pending,
            proposal_kind: None,
            proposed,
            run: None,
            state: state.into(),
            target: None,
            text: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InstructionEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("answer")?;
        let field_1 = fields.required("at")?;
        let field_2 = fields.optional("by")?;
        let field_3 = fields.required("choices")?;
        let field_4 = fields.optional("chosen")?;
        let field_5 = fields.required("dropped")?;
        let field_6 = fields.optional("error")?;
        let field_7 = fields.optional("from_run")?;
        let field_8 = fields.optional("id")?;
        let field_9 = fields.required("kept")?;
        let field_10 = fields.optional("moved_to")?;
        let field_11 = fields.required("pending")?;
        let field_12 = fields.optional("proposal_kind")?;
        let field_13 = fields.required("proposed")?;
        let field_14 = fields.optional("run")?;
        let field_15 = fields.required("state")?;
        let field_16 = fields.optional("target")?;
        let field_17 = fields.optional("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            answer: field_0,
            at: field_1,
            by: field_2,
            choices: field_3,
            chosen: field_4,
            dropped: field_5,
            error: field_6,
            from_run: field_7,
            id: field_8,
            kept: field_9,
            moved_to: field_10,
            pending: field_11,
            proposal_kind: field_12,
            proposed: field_13,
            run: field_14,
            state: field_15,
            target: field_16,
            text: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstructionEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "answer", &self.answer)?;
        out.put("at", &self.at)?;
        crate::models::codec::put_some(out, "by", &self.by)?;
        out.put("choices", &self.choices)?;
        crate::models::codec::put_some(out, "chosen", &self.chosen)?;
        out.put("dropped", &self.dropped)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "from_run", &self.from_run)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("kept", &self.kept)?;
        crate::models::codec::put_some(out, "moved_to", &self.moved_to)?;
        out.put("pending", &self.pending)?;
        crate::models::codec::put_some(out, "proposal_kind", &self.proposal_kind)?;
        out.put("proposed", &self.proposed)?;
        crate::models::codec::put_some(out, "run", &self.run)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "target", &self.target)?;
        crate::models::codec::put_some(out, "text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstructionEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstructionEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
