// this file is @generated

/// How a background command ended.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MessagePartCommandReportVariant {
    pub command: String,

    /// The `command_id` of the call that started it.
    pub command_id: String,

    /// How long it ran, in milliseconds.
    pub duration_ms: Option<i64>,

    /// Its exit code; absent when it did not end by itself.
    pub exit_code: Option<i64>,

    /// Id of the engine's message.
    pub id: Option<String>,

    pub kind: String,

    /// What it printed, truncated like a tool's output.
    pub output: String,

    /// completed | error | cancelled
    pub status: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartCommandReportVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        command: impl Into<String>,
        command_id: impl Into<String>,
        output: impl Into<String>,
        status: impl Into<String>,
    ) -> Self {
        Self {
            command: command.into(),
            command_id: command_id.into(),
            duration_ms: None,
            exit_code: None,
            id: None,
            kind: "command_report".into(),
            output: output.into(),
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MessagePartCommandReportVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("command")?;
        let field_1 = fields.required("command_id")?;
        let field_2 = fields.optional("duration_ms")?;
        let field_3 = fields.optional("exit_code")?;
        let field_4 = fields.optional("id")?;
        let field_5 = fields.required("kind")?;
        let field_6 = fields.required("output")?;
        let field_7 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            command: field_0,
            command_id: field_1,
            duration_ms: field_2,
            exit_code: field_3,
            id: field_4,
            kind: field_5,
            output: field_6,
            status: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MessagePartCommandReportVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("command", &self.command)?;
        out.put("command_id", &self.command_id)?;
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "exit_code", &self.exit_code)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("output", &self.output)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MessagePartCommandReportVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MessagePartCommandReportVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
