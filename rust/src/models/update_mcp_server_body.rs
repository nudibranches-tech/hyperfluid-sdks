// this file is @generated
use super::mcp_server_choices::McpServerChoices;

#[derive(Clone, Debug, PartialEq)]
pub struct UpdateMcpServerBody {
    pub choices: McpServerChoices,

    /// `generation` of the server as it was read. Another one is a 409.
    pub generation: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateMcpServerBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(choices: McpServerChoices, generation: i64) -> Self {
        Self {
            choices,
            generation,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UpdateMcpServerBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("choices")?;
        let field_1 = fields.required("generation")?;
        let rest = fields.rest()?;
        Ok(Self {
            choices: field_0,
            generation: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateMcpServerBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("choices", &self.choices)?;
        out.put("generation", &self.generation)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateMcpServerBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateMcpServerBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
