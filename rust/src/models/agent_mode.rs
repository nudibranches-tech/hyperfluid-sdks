// this file is @generated

/// An opencode agent/mode the user can switch between (Build, Plan, ...). The
/// chat toolbar renders one toggle per primary agent.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AgentMode {
    /// One-line description from opencode.
    pub description: String,

    /// "primary" (user-launchable) or "subagent" (callable by others).
    pub mode: String,

    /// opencode agent name (e.g. "build", "plan").
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AgentMode {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        mode: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            description: description.into(),
            mode: mode.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AgentMode {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("description")?;
        let field_1 = fields.required("mode")?;
        let field_2 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            mode: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AgentMode {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("description", &self.description)?;
        out.put("mode", &self.mode)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AgentMode {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AgentMode {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
