// this file is @generated

/// Content comes from a platform secret manager entry.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FileMountSourceResponseSecretManagerVariant {
    /// Name of the secret in the control-plane secret store.
    pub secret_name: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileMountSourceResponseSecretManagerVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(secret_name: impl Into<String>) -> Self {
        Self {
            secret_name: secret_name.into(),
            r#type: "SecretManager".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FileMountSourceResponseSecretManagerVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("secret_name")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            secret_name: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileMountSourceResponseSecretManagerVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("secret_name", &self.secret_name)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileMountSourceResponseSecretManagerVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileMountSourceResponseSecretManagerVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
