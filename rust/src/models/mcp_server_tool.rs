// this file is @generated
use super::mcp_tool_effect::McpToolEffect;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpServerTool {
    pub approved: bool,

    /// Enabled, and refused because the organization's `mcp_gateway_write_tools`
    /// rule is off.
    pub blocked_by_write_rule: bool,

    pub description: Option<String>,

    pub effect: Option<McpToolEffect>,

    pub enabled: bool,

    pub name: String,

    pub title: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpServerTool {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approved: bool,
        blocked_by_write_rule: bool,
        enabled: bool,
        name: impl Into<String>,
    ) -> Self {
        Self {
            approved,
            blocked_by_write_rule,
            description: None,
            effect: None,
            enabled,
            name: name.into(),
            title: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpServerTool {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approved")?;
        let field_1 = fields.required("blocked_by_write_rule")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.optional("effect")?;
        let field_4 = fields.required("enabled")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.optional("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            approved: field_0,
            blocked_by_write_rule: field_1,
            description: field_2,
            effect: field_3,
            enabled: field_4,
            name: field_5,
            title: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpServerTool {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approved", &self.approved)?;
        out.put("blocked_by_write_rule", &self.blocked_by_write_rule)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "effect", &self.effect)?;
        out.put("enabled", &self.enabled)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpServerTool {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpServerTool {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
