// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UserPoolClientCredentials {
    pub client_id: String,

    pub client_secret: Option<String>,

    pub issuer: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserPoolClientCredentials {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(client_id: impl Into<String>) -> Self {
        Self {
            client_id: client_id.into(),
            client_secret: None,
            issuer: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UserPoolClientCredentials {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("client_id")?;
        let field_1 = fields.optional("client_secret")?;
        let field_2 = fields.optional("issuer")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            client_secret: field_1,
            issuer: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserPoolClientCredentials {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("client_id", &self.client_id)?;
        crate::models::codec::put_some(out, "client_secret", &self.client_secret)?;
        crate::models::codec::put_some(out, "issuer", &self.issuer)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserPoolClientCredentials {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserPoolClientCredentials {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
