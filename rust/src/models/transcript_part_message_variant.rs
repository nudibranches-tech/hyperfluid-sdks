// this file is @generated
use super::transcript_role::TranscriptRole;

/// A message: the prompt, or the Builder's words (markdown).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TranscriptPartMessageVariant {
    /// When the part began.
    pub at: Option<chrono::DateTime<chrono::Utc>>,

    /// When it ended, when the Builder's session says.
    pub ended_at: Option<chrono::DateTime<chrono::Utc>>,

    pub kind: String,

    pub role: TranscriptRole,

    /// The subagent session (a `task` the Builder started) the part belongs to; absent for the
    /// Builder's own session. Its tokens and time are the run's.
    pub subagent: Option<String>,

    pub text: String,

    pub truncated: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TranscriptPartMessageVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(role: impl Into<TranscriptRole>, text: impl Into<String>) -> Self {
        Self {
            at: None,
            ended_at: None,
            kind: "message".into(),
            role: role.into(),
            subagent: None,
            text: text.into(),
            truncated: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TranscriptPartMessageVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("at")?;
        let field_1 = fields.optional("ended_at")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("role")?;
        let field_4 = fields.optional("subagent")?;
        let field_5 = fields.required("text")?;
        let field_6 = fields.optional("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            ended_at: field_1,
            kind: field_2,
            role: field_3,
            subagent: field_4,
            text: field_5,
            truncated: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TranscriptPartMessageVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "at", &self.at)?;
        crate::models::codec::put_some(out, "ended_at", &self.ended_at)?;
        out.put("kind", &self.kind)?;
        out.put("role", &self.role)?;
        crate::models::codec::put_some(out, "subagent", &self.subagent)?;
        out.put("text", &self.text)?;
        crate::models::codec::put_some(out, "truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TranscriptPartMessageVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TranscriptPartMessageVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
