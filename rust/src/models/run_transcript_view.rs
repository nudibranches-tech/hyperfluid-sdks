// this file is @generated
use super::transcript_part::TranscriptPart;

/// `GET …/runs/{id}/transcript`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunTranscriptView {
    pub bytes: i32,

    /// Kept at the run's end. A transcript kept while the run worked may lack its last minute.
    pub complete: bool,

    /// When it was kept; absent while nothing was kept yet.
    pub kept_at: Option<chrono::DateTime<chrono::Utc>>,

    pub parts: Vec<TranscriptPart>,

    pub run_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunTranscriptView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bytes: i32, complete: bool, parts: Vec<TranscriptPart>, run_id: uuid::Uuid) -> Self {
        Self {
            bytes,
            complete,
            kept_at: None,
            parts,
            run_id,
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
        let field_3 = fields.required("parts")?;
        let field_4 = fields.required("run_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            bytes: field_0,
            complete: field_1,
            kept_at: field_2,
            parts: field_3,
            run_id: field_4,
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
        out.put("parts", &self.parts)?;
        out.put("run_id", &self.run_id)?;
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
