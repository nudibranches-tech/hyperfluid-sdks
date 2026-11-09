// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OciRegistryAuth {
    pub auth: String,

    pub password: String,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OciRegistryAuth {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        auth: impl Into<String>,
        password: impl Into<String>,
        username: impl Into<String>,
    ) -> Self {
        Self {
            auth: auth.into(),
            password: password.into(),
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OciRegistryAuth {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("auth")?;
        let field_1 = fields.required("password")?;
        let field_2 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            auth: field_0,
            password: field_1,
            username: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OciRegistryAuth {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("auth", &self.auth)?;
        out.put("password", &self.password)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OciRegistryAuth {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OciRegistryAuth {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
