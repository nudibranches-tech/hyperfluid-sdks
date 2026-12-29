// this file is @generated

/// What a sub-agent reported back at the end of a round of work.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MessagePartSubagentReportVariant {
    /// The agent that ran, e.g. `Explore`.
    pub agent: String,

    /// The few words the task was given.
    pub description: String,

    /// How long it took since it was asked, in milliseconds.
    pub duration_ms: Option<i64>,

    /// Id of the engine's message.
    pub id: Option<String>,

    pub kind: String,

    /// completed | error | cancelled
    pub status: String,

    /// The agent session it worked in.
    pub subagent_id: String,

    /// Its answer (markdown) or why it failed; empty when it said nothing.
    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartSubagentReportVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        agent: impl Into<String>,
        description: impl Into<String>,
        status: impl Into<String>,
        subagent_id: impl Into<String>,
        text: impl Into<String>,
    ) -> Self {
        Self {
            agent: agent.into(),
            description: description.into(),
            duration_ms: None,
            id: None,
            kind: "subagent_report".into(),
            status: status.into(),
            subagent_id: subagent_id.into(),
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MessagePartSubagentReportVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("agent")?;
        let field_1 = fields.required("description")?;
        let field_2 = fields.optional("duration_ms")?;
        let field_3 = fields.optional("id")?;
        let field_4 = fields.required("kind")?;
        let field_5 = fields.required("status")?;
        let field_6 = fields.required("subagent_id")?;
        let field_7 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent: field_0,
            description: field_1,
            duration_ms: field_2,
            id: field_3,
            kind: field_4,
            status: field_5,
            subagent_id: field_6,
            text: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MessagePartSubagentReportVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("agent", &self.agent)?;
        out.put("description", &self.description)?;
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("status", &self.status)?;
        out.put("subagent_id", &self.subagent_id)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MessagePartSubagentReportVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MessagePartSubagentReportVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
