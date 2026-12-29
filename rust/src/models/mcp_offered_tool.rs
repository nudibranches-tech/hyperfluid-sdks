// this file is @generated
use super::mcp_tool_effect::McpToolEffect;

/// A tool as its approved definition describes it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpOfferedTool {
    pub description: Option<String>,

    pub effect: McpToolEffect,

    pub name: String,

    pub title: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpOfferedTool {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(effect: impl Into<McpToolEffect>, name: impl Into<String>) -> Self {
        Self {
            description: None,
            effect: effect.into(),
            name: name.into(),
            title: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpOfferedTool {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("description")?;
        let field_1 = fields.required("effect")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.optional("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            effect: field_1,
            name: field_2,
            title: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpOfferedTool {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("effect", &self.effect)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpOfferedTool {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpOfferedTool {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
