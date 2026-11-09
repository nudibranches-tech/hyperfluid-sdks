// this file is @generated

/// One message of a transcript.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentSessionTurn {
    pub content: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// `user` or `assistant`.
    pub role: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentSessionTurn {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        content: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        role: impl Into<String>,
    ) -> Self {
        Self {
            content: content.into(),
            created_at,
            role: role.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentSessionTurn {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("role")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            created_at: field_1,
            role: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentSessionTurn {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        out.put("created_at", &self.created_at)?;
        out.put("role", &self.role)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentSessionTurn {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentSessionTurn {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
