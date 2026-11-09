// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SecretRefSpecResponse {
    pub env_var_name: String,

    pub secret_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecretRefSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(env_var_name: impl Into<String>, secret_name: impl Into<String>) -> Self {
        Self {
            env_var_name: env_var_name.into(),
            secret_name: secret_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SecretRefSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("env_var_name")?;
        let field_1 = fields.required("secret_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            env_var_name: field_0,
            secret_name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SecretRefSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("env_var_name", &self.env_var_name)?;
        out.put("secret_name", &self.secret_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SecretRefSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SecretRefSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
