// this file is @generated

/// What `RunView.transcript` says of the kept transcript, without its parts.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TranscriptMeta {
    pub bytes: i32,

    pub complete: bool,

    pub kept_at: chrono::DateTime<chrono::Utc>,

    pub parts: i32,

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
    ) -> Self {
        Self {
            bytes,
            complete,
            kept_at,
            parts,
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
        let field_3 = fields.required("parts")?;
        let rest = fields.rest()?;
        Ok(Self {
            bytes: field_0,
            complete: field_1,
            kept_at: field_2,
            parts: field_3,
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
        out.put("parts", &self.parts)?;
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
