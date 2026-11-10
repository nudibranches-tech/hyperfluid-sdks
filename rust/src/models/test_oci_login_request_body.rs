// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct TestOciLoginRequestBody {
    pub password: String,

    /// Registry URL, e.g. `https://ghcr.io` or `registry.example.com:5000`.
    pub registry_url: String,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestOciLoginRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        password: impl Into<String>,
        registry_url: impl Into<String>,
        username: impl Into<String>,
    ) -> Self {
        Self {
            password: password.into(),
            registry_url: registry_url.into(),
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TestOciLoginRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("password")?;
        let field_1 = fields.required("registry_url")?;
        let field_2 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            password: field_0,
            registry_url: field_1,
            username: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestOciLoginRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("password", &self.password)?;
        out.put("registry_url", &self.registry_url)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestOciLoginRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestOciLoginRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
