// this file is @generated

/// A file the Builder edited, with its unified diff.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TranscriptPartEditVariant {
    pub at: Option<chrono::DateTime<chrono::Utc>>,

    pub diff: String,

    pub ended_at: Option<chrono::DateTime<chrono::Utc>>,

    pub kind: String,

    pub path: String,

    /// The subagent session (a `task` the Builder started) the part belongs to; absent for the
    /// Builder's own session. Its tokens and time are the run's.
    pub subagent: Option<String>,

    pub truncated: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TranscriptPartEditVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(diff: impl Into<String>, path: impl Into<String>) -> Self {
        Self {
            at: None,
            diff: diff.into(),
            ended_at: None,
            kind: "edit".into(),
            path: path.into(),
            subagent: None,
            truncated: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TranscriptPartEditVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("at")?;
        let field_1 = fields.required("diff")?;
        let field_2 = fields.optional("ended_at")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("path")?;
        let field_5 = fields.optional("subagent")?;
        let field_6 = fields.optional("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            diff: field_1,
            ended_at: field_2,
            kind: field_3,
            path: field_4,
            subagent: field_5,
            truncated: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TranscriptPartEditVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "at", &self.at)?;
        out.put("diff", &self.diff)?;
        crate::models::codec::put_some(out, "ended_at", &self.ended_at)?;
        out.put("kind", &self.kind)?;
        out.put("path", &self.path)?;
        crate::models::codec::put_some(out, "subagent", &self.subagent)?;
        crate::models::codec::put_some(out, "truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TranscriptPartEditVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TranscriptPartEditVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
