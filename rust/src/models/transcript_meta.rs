// this file is @generated
use super::transcript_shape::TranscriptShape;

/// What `RunView.transcript` says of the kept transcript, without its messages.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TranscriptMeta {
    pub bytes: i32,

    pub complete: bool,

    pub kept_at: chrono::DateTime<chrono::Utc>,

    /// Why there is none, or part of it is left out.
    pub note: Option<String>,

    /// How many messages (or, for `parts`, parts) it holds.
    pub parts: i32,

    pub shape: TranscriptShape,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TranscriptMeta {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bytes: i32,
        complete: bool,
        kept_at: chrono::DateTime<chrono::Utc>,
        parts: i32,
        shape: impl Into<TranscriptShape>,
    ) -> Self {
        Self {
            bytes,
            complete,
            kept_at,
            note: None,
            parts,
            shape: shape.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TranscriptMeta {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bytes")?;
        let field_1 = fields.required("complete")?;
        let field_2 = fields.required("kept_at")?;
        let field_3 = fields.optional("note")?;
        let field_4 = fields.required("parts")?;
        let field_5 = fields.required("shape")?;
        let rest = fields.rest()?;
        Ok(Self {
            bytes: field_0,
            complete: field_1,
            kept_at: field_2,
            note: field_3,
            parts: field_4,
            shape: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TranscriptMeta {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bytes", &self.bytes)?;
        out.put("complete", &self.complete)?;
        out.put("kept_at", &self.kept_at)?;
        crate::models::codec::put_some(out, "note", &self.note)?;
        out.put("parts", &self.parts)?;
        out.put("shape", &self.shape)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TranscriptMeta {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TranscriptMeta {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
