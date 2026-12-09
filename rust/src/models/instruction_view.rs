// this file is @generated
use super::{
    instruct_target::InstructTarget, instruction_choice::InstructionChoice,
    instruction_kind::InstructionKind, instruction_refusal::InstructionRefusal,
    instruction_row_state::InstructionRowState,
};

/// `POST …/instructions` (202): the instruction, kept, in `reading`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InstructionView {
    /// The Builder's answer, when it was a question (`answered`); its question when it offers
    /// `choices`.
    pub answer: Option<String>,

    pub at: chrono::DateTime<chrono::Utc>,

    /// Who gave it.
    pub by: uuid::Uuid,

    pub change_id: uuid::Uuid,

    /// The ways the Builder offers to go, each with what it would need approved.
    pub choices: Vec<InstructionChoice>,

    /// The choice the person picked, 0-based.
    pub chosen: Option<i32>,

    /// How many edits wait for the person (`proposed`, `needs_choice`).
    pub edits: i32,

    pub error: Option<InstructionRefusal>,

    pub id: uuid::Uuid,

    pub kind: Option<InstructionKind>,

    /// The new Change the edits went into, when the person chose a new change.
    pub moved_to: Option<uuid::Uuid>,

    /// The run it started (`building`).
    pub run_id: Option<uuid::Uuid>,

    pub state: InstructionRowState,

    pub target: Option<InstructTarget>,

    /// The Tasks of that run, by key (`t1`).
    pub task_keys: Vec<String>,

    pub text: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstructionView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        at: chrono::DateTime<chrono::Utc>,
        by: uuid::Uuid,
        change_id: uuid::Uuid,
        choices: Vec<InstructionChoice>,
        edits: i32,
        id: uuid::Uuid,
        state: impl Into<InstructionRowState>,
        task_keys: Vec<String>,
        text: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            answer: None,
            at,
            by,
            change_id,
            choices,
            chosen: None,
            edits,
            error: None,
            id,
            kind: None,
            moved_to: None,
            run_id: None,
            state: state.into(),
            target: None,
            task_keys,
            text: text.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InstructionView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("answer")?;
        let field_1 = fields.required("at")?;
        let field_2 = fields.required("by")?;
        let field_3 = fields.required("change_id")?;
        let field_4 = fields.required("choices")?;
        let field_5 = fields.optional("chosen")?;
        let field_6 = fields.required("edits")?;
        let field_7 = fields.optional("error")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.optional("kind")?;
        let field_10 = fields.optional("moved_to")?;
        let field_11 = fields.optional("run_id")?;
        let field_12 = fields.required("state")?;
        let field_13 = fields.optional("target")?;
        let field_14 = fields.required("task_keys")?;
        let field_15 = fields.required("text")?;
        let field_16 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            answer: field_0,
            at: field_1,
            by: field_2,
            change_id: field_3,
            choices: field_4,
            chosen: field_5,
            edits: field_6,
            error: field_7,
            id: field_8,
            kind: field_9,
            moved_to: field_10,
            run_id: field_11,
            state: field_12,
            target: field_13,
            task_keys: field_14,
            text: field_15,
            updated_at: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstructionView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "answer", &self.answer)?;
        out.put("at", &self.at)?;
        out.put("by", &self.by)?;
        out.put("change_id", &self.change_id)?;
        out.put("choices", &self.choices)?;
        crate::models::codec::put_some(out, "chosen", &self.chosen)?;
        out.put("edits", &self.edits)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        crate::models::codec::put_some(out, "moved_to", &self.moved_to)?;
        crate::models::codec::put_some(out, "run_id", &self.run_id)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "target", &self.target)?;
        out.put("task_keys", &self.task_keys)?;
        out.put("text", &self.text)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstructionView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstructionView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
