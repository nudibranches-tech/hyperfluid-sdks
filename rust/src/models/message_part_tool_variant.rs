// this file is @generated

/// A tool invocation: read / edit / write / bash / grep / glob / list / ...
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MessagePartToolVariant {
    /// opencode tool-call id (`call_...`, `part.callID`). Lets a pending
    /// interactive request (e.g. the `question` tool) be matched back to
    /// the message part it came from, so the UI can render the prompt
    /// inline in the thread.
    pub call_id: Option<String>,

    /// opencode part id (`prt_...`); see `Text::id`.
    pub id: Option<String>,

    /// Tool input args, verbatim (e.g. `{ "filePath": "src/main.rs" }`).
    pub input: std::collections::HashMap<String, serde_json::Value>,

    pub kind: String,

    /// Tool output text, truncated to keep payloads sane.
    pub output: String,

    /// pending | running | completed | error
    pub status: String,

    /// One line saying what the call does (the command, the file, the
    /// pattern), for a row's label.
    pub summary: Option<String>,

    /// Human title opencode renders (e.g. "Read README.md").
    pub title: String,

    /// Tool name (e.g. "read", "edit", "bash").
    pub tool: String,

    /// What the tool does, whatever the engine names it: `shell`, `read`,
    /// `edit`, `write`, `grep`, `glob`, `fetch`, `search`, `subagent`,
    /// `question`, `skill`, `execute` or `other`. Absent on engines that
    /// do not say; the UI then reads `tool`.
    pub tool_kind: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartToolVariant {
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
            call_id: None,
            id: None,
            input,
            kind: "tool".into(),
            output: output.into(),
            status: status.into(),
            summary: None,
            title: title.into(),
            tool: tool.into(),
            tool_kind: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MessagePartToolVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("call_id")?;
        let field_1 = fields.optional("id")?;
        let field_2 = fields.required("input")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("output")?;
        let field_5 = fields.required("status")?;
        let field_6 = fields.optional("summary")?;
        let field_7 = fields.required("title")?;
        let field_8 = fields.required("tool")?;
        let field_9 = fields.optional("tool_kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            call_id: field_0,
            id: field_1,
            input: field_2,
            kind: field_3,
            output: field_4,
            status: field_5,
            summary: field_6,
            title: field_7,
            tool: field_8,
            tool_kind: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MessagePartToolVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "call_id", &self.call_id)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("input", &self.input)?;
        out.put("kind", &self.kind)?;
        out.put("output", &self.output)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "summary", &self.summary)?;
        out.put("title", &self.title)?;
        out.put("tool", &self.tool)?;
        crate::models::codec::put_some(out, "tool_kind", &self.tool_kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MessagePartToolVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MessagePartToolVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
