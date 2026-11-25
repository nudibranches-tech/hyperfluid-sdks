// this file is @generated

/// One tool call of an audit agent. Tokens only: an agent label of the
/// runner's (`coordinator`, `agent-<n>`), a tool, and what it worked on (a path
/// in the audited repository, or under `out/`, `prior/`, `skill/`; a search
/// pattern; the kind of agent a `task` delegated to). Never the model's prose.
/// Render it as text.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamActivityEventResponse {
    pub agent: String,

    pub at: chrono::DateTime<chrono::Utc>,

    pub target: Option<String>,

    /// `read`, `grep`, `glob`, `list`, `task`, `write`, `edit`, `todowrite`
    /// or `hf_validate`.
    pub tool: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamActivityEventResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        agent: impl Into<String>,
        at: chrono::DateTime<chrono::Utc>,
        tool: impl Into<String>,
    ) -> Self {
        Self {
            agent: agent.into(),
            at,
            target: None,
            tool: tool.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamActivityEventResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("agent")?;
        let field_1 = fields.required("at")?;
        let field_2 = fields.optional("target")?;
        let field_3 = fields.required("tool")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent: field_0,
            at: field_1,
            target: field_2,
            tool: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamActivityEventResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("agent", &self.agent)?;
        out.put("at", &self.at)?;
        crate::models::codec::put_some(out, "target", &self.target)?;
        out.put("tool", &self.tool)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamActivityEventResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamActivityEventResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
