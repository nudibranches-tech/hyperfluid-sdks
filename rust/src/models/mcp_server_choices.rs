// this file is @generated
use super::mcp_limits::McpLimits;

/// What a server offers to the organization's agents. Neither field set means
/// no tool.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct McpServerChoices {
    /// Every approved tool, those approved later too. Not together with `tools`.
    pub all_approved_tools: Option<bool>,

    pub limits: Option<Option<McpLimits>>,

    /// Names of approved tools.
    pub tools: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpServerChoices {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            all_approved_tools: None,
            limits: None,
            tools: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `all_approved_tools`.
    #[must_use]
    pub fn all_approved_tools(mut self, all_approved_tools: impl Into<bool>) -> Self {
        self.all_approved_tools = Some(all_approved_tools.into());
        self
    }

    /// Sets `limits`.
    #[must_use]
    pub fn limits(mut self, limits: impl Into<McpLimits>) -> Self {
        self.limits = Some(Some(limits.into()));
        self
    }

    /// Sends `limits` as `null`, clearing it.
    #[must_use]
    pub fn clear_limits(mut self) -> Self {
        self.limits = Some(None);
        self
    }

    /// Sets `tools`.
    #[must_use]
    pub fn tools(mut self, tools: impl Into<Vec<String>>) -> Self {
        self.tools = Some(tools.into());
        self
    }
}

impl crate::models::codec::Decode for McpServerChoices {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("all_approved_tools")?;
        let field_1 = fields.nullable("limits")?;
        let field_2 = fields.optional("tools")?;
        let rest = fields.rest()?;
        Ok(Self {
            all_approved_tools: field_0,
            limits: field_1,
            tools: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpServerChoices {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "all_approved_tools", &self.all_approved_tools)?;
        crate::models::codec::put_some(out, "limits", &self.limits)?;
        crate::models::codec::put_some(out, "tools", &self.tools)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpServerChoices {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpServerChoices {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
