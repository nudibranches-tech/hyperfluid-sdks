// this file is @generated

/// A tool call: a command, a read, a search… with its input and its output.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TranscriptPartCommandVariant {
    /// When the call began and ended: the step's duration. Absent for a transcript kept before
    /// the parts carried their time, and the end while the call runs.
    pub at: Option<chrono::DateTime<chrono::Utc>>,

    pub ended_at: Option<chrono::DateTime<chrono::Utc>>,

    pub input: std::collections::HashMap<String, serde_json::Value>,

    pub kind: String,

    pub output: String,

    /// `pending`, `running`, `completed`, `error` or `refused` (the call was refused permission).
    pub status: String,

    /// The subagent session (a `task` the Builder started) the part belongs to; absent for the
    /// Builder's own session. Its tokens and time are the run's.
    pub subagent: Option<String>,

    /// The line opencode shows for it ("Read README.md").
    pub title: String,

    /// `bash`, `read`, `grep`…
    pub tool: String,

    pub truncated: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TranscriptPartCommandVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        input: std::collections::HashMap<String, serde_json::Value>,
        output: impl Into<String>,
        status: impl Into<String>,
        title: impl Into<String>,
        tool: impl Into<String>,
    ) -> Self {
        Self {
            at: None,
            ended_at: None,
            input,
            kind: "command".into(),
            output: output.into(),
            status: status.into(),
            subagent: None,
            title: title.into(),
            tool: tool.into(),
            truncated: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TranscriptPartCommandVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("at")?;
        let field_1 = fields.optional("ended_at")?;
        let field_2 = fields.required("input")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("output")?;
        let field_5 = fields.required("status")?;
        let field_6 = fields.optional("subagent")?;
        let field_7 = fields.required("title")?;
        let field_8 = fields.required("tool")?;
        let field_9 = fields.optional("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            ended_at: field_1,
            input: field_2,
            kind: field_3,
            output: field_4,
            status: field_5,
            subagent: field_6,
            title: field_7,
            tool: field_8,
            truncated: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TranscriptPartCommandVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "at", &self.at)?;
        crate::models::codec::put_some(out, "ended_at", &self.ended_at)?;
        out.put("input", &self.input)?;
        out.put("kind", &self.kind)?;
        out.put("output", &self.output)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "subagent", &self.subagent)?;
        out.put("title", &self.title)?;
        out.put("tool", &self.tool)?;
        crate::models::codec::put_some(out, "truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TranscriptPartCommandVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TranscriptPartCommandVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
