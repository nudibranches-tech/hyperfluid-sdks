// this file is @generated
use super::mcp_server_choices::McpServerChoices;

#[derive(Clone, Debug, PartialEq)]
pub struct EnableMcpServerBody {
    pub choices: Option<McpServerChoices>,

    /// The catalog entry.
    pub entry: String,

    /// The server's name, for good: it is in its address and in key scopes. The
    /// entry's when absent.
    pub name: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnableMcpServerBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(entry: impl Into<String>) -> Self {
        Self {
            choices: None,
            entry: entry.into(),
            name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `choices`.
    #[must_use]
    pub fn choices(mut self, choices: impl Into<McpServerChoices>) -> Self {
        self.choices = Some(choices.into());
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
        self
    }
}

impl crate::models::codec::Decode for EnableMcpServerBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("choices")?;
        let field_1 = fields.required("entry")?;
        let field_2 = fields.nullable("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            choices: field_0,
            entry: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EnableMcpServerBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "choices", &self.choices)?;
        out.put("entry", &self.entry)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EnableMcpServerBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EnableMcpServerBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
