// this file is @generated
use super::{
    normalized_message::NormalizedMessage, transcript_part::TranscriptPart,
    transcript_shape::TranscriptShape,
};

/// `GET …/runs/{id}/transcript`: the snapshot of the Builder's Code session, taken when the run
/// ended. It is rendered with the Code session pane's snapshot view.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunTranscriptView {
    pub bytes: i32,

    /// Kept at the run's end. Always true for a `code` snapshot, which is only taken then.
    pub complete: bool,

    /// When it was kept; absent while nothing was kept yet.
    pub kept_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Code's normalized messages of the conversation and its sub-agents' (`session_id` tells
    /// them apart), oldest first. Empty for a `parts` transcript.
    pub messages: Vec<NormalizedMessage>,

    /// Why the transcript is empty ("the session could not be read") or cut.
    pub note: Option<String>,

    /// The Builder's own parts, for a transcript kept before it ran in Code. Empty otherwise.
    pub parts: Vec<TranscriptPart>,

    pub run_id: uuid::Uuid,

    pub shape: TranscriptShape,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunTranscriptView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bytes: i32,
        complete: bool,
        messages: Vec<NormalizedMessage>,
        parts: Vec<TranscriptPart>,
        run_id: uuid::Uuid,
        shape: impl Into<TranscriptShape>,
    ) -> Self {
        Self {
            bytes,
            complete,
            kept_at: None,
            messages,
            note: None,
            parts,
            run_id,
            shape: shape.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunTranscriptView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bytes")?;
        let field_1 = fields.required("complete")?;
        let field_2 = fields.optional("kept_at")?;
        let field_3 = fields.required("messages")?;
        let field_4 = fields.optional("note")?;
        let field_5 = fields.required("parts")?;
        let field_6 = fields.required("run_id")?;
        let field_7 = fields.required("shape")?;
        let rest = fields.rest()?;
        Ok(Self {
            bytes: field_0,
            complete: field_1,
            kept_at: field_2,
            messages: field_3,
            note: field_4,
            parts: field_5,
            run_id: field_6,
            shape: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunTranscriptView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bytes", &self.bytes)?;
        out.put("complete", &self.complete)?;
        crate::models::codec::put_some(out, "kept_at", &self.kept_at)?;
        out.put("messages", &self.messages)?;
        crate::models::codec::put_some(out, "note", &self.note)?;
        out.put("parts", &self.parts)?;
        out.put("run_id", &self.run_id)?;
        out.put("shape", &self.shape)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunTranscriptView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunTranscriptView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
