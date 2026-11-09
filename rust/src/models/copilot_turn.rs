// this file is @generated

/// One prior exchange, replayed to the model so iteration has context
/// ("add the same for 2025") without the client resending full widgets
/// (issue #2955).
#[derive(Clone, Debug, PartialEq)]
pub struct CopilotTurn {
    pub content: String,

    /// "user" or "assistant".
    pub role: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopilotTurn {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, role: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            role: role.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CopilotTurn {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let field_1 = fields.required("role")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            role: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CopilotTurn {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        out.put("role", &self.role)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CopilotTurn {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CopilotTurn {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
