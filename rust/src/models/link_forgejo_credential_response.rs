// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LinkForgejoCredentialResponse {
    /// Name of the Git Credential secret that holds the token.
    pub credential: String,

    /// An existing secret of that name was given the new token.
    pub replaced: bool,

    /// Forgejo login the token acts as: the caller's own.
    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LinkForgejoCredentialResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(credential: impl Into<String>, replaced: bool, username: impl Into<String>) -> Self {
        Self {
            credential: credential.into(),
            replaced,
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LinkForgejoCredentialResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("credential")?;
        let field_1 = fields.required("replaced")?;
        let field_2 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            credential: field_0,
            replaced: field_1,
            username: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LinkForgejoCredentialResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("credential", &self.credential)?;
        out.put("replaced", &self.replaced)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LinkForgejoCredentialResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LinkForgejoCredentialResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
