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

    /// The background command a shell call started, or was moved to while
    /// the agent waited for it. Such a call runs until the command ends.
    pub command_id: Option<String>,

    /// How long it took, in milliseconds; absent while it runs and on
    /// engines that do not say.
    pub duration_ms: Option<i64>,

    /// The exit code of a shell command, once it ended.
    pub exit_code: Option<i64>,

    /// Id of the part (`prt_...`).
    pub id: Option<String>,

    /// Tool input args, verbatim (e.g. `{ "filePath": "src/main.ts" }`).
    pub input: std::collections::HashMap<String, serde_json::Value>,

    pub kind: String,

    /// Tool output text, truncated to keep payloads sane.
    pub output: String,

    /// The command the agent waits for, on a shell call that runs in the
    /// foreground: what it has printed so far is read by that id.
    pub shell_id: Option<String>,

    /// When a sub-agent or a background command was launched (RFC 3339);
    /// absent on other calls.
    pub started_at: Option<String>,

    /// pending | running | completed | error, or `cancelled` for a
    /// sub-agent or a background command stopped before it ended.
    pub status: String,

    /// The agent session a sub-agent works in: its own conversation is
    /// read by that id. Such a call runs until the sub-agent reports back.
    pub subagent_id: Option<String>,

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
            command_id: None,
            duration_ms: None,
            exit_code: None,
            id: None,
            input,
            kind: "tool".into(),
            output: output.into(),
            shell_id: None,
            started_at: None,
            status: status.into(),
            subagent_id: None,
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
        let field_1 = fields.optional("command_id")?;
        let field_2 = fields.optional("duration_ms")?;
        let field_3 = fields.optional("exit_code")?;
        let field_4 = fields.optional("id")?;
        let field_5 = fields.required("input")?;
        let field_6 = fields.required("kind")?;
        let field_7 = fields.required("output")?;
        let field_8 = fields.optional("shell_id")?;
        let field_9 = fields.optional("started_at")?;
        let field_10 = fields.required("status")?;
        let field_11 = fields.optional("subagent_id")?;
        let field_12 = fields.optional("summary")?;
        let field_13 = fields.required("title")?;
        let field_14 = fields.required("tool")?;
        let field_15 = fields.optional("tool_kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            call_id: field_0,
            command_id: field_1,
            duration_ms: field_2,
            exit_code: field_3,
            id: field_4,
            input: field_5,
            kind: field_6,
            output: field_7,
            shell_id: field_8,
            started_at: field_9,
            status: field_10,
            subagent_id: field_11,
            summary: field_12,
            title: field_13,
            tool: field_14,
            tool_kind: field_15,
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
        crate::models::codec::put_some(out, "command_id", &self.command_id)?;
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "exit_code", &self.exit_code)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("input", &self.input)?;
        out.put("kind", &self.kind)?;
        out.put("output", &self.output)?;
        crate::models::codec::put_some(out, "shell_id", &self.shell_id)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "subagent_id", &self.subagent_id)?;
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
