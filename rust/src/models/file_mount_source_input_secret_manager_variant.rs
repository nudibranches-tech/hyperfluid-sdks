// this file is @generated

/// Reference to a platform secret by name. Resolved at reconcile time and
/// dropped at `mount_path` inside the container.
#[derive(Clone, Debug, PartialEq)]
pub struct FileMountSourceInputSecretManagerVariant {
    pub secret_name: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileMountSourceInputSecretManagerVariant {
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

impl crate::models::codec::Decode for FileMountSourceInputSecretManagerVariant {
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

impl crate::models::codec::Encode for FileMountSourceInputSecretManagerVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("secret_name", &self.secret_name)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileMountSourceInputSecretManagerVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileMountSourceInputSecretManagerVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
