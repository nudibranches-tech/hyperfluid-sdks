// this file is @generated

/// A new credential, for the target the caller saw.
#[derive(Clone, Debug, PartialEq)]
pub struct SetMcpCredentialBody {
    /// `target_generation` of the screen the token was typed in. Another current
    /// value refuses it: the token would go to another address.
    pub target_generation: i64,

    /// Sent as `Authorization: Bearer`. Never answered back.
    pub token: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetMcpCredentialBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(target_generation: i64, token: impl Into<String>) -> Self {
        Self {
            target_generation,
            token: token.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetMcpCredentialBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("target_generation")?;
        let field_1 = fields.required("token")?;
        let rest = fields.rest()?;
        Ok(Self {
            target_generation: field_0,
            token: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetMcpCredentialBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("target_generation", &self.target_generation)?;
        out.put("token", &self.token)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetMcpCredentialBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetMcpCredentialBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
