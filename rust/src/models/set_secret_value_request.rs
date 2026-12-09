// this file is @generated

/// `PUT …/environments/{environment}/secrets/{resource_id}`: the value of a `secret` resource. It
/// is written to the Secret Manager and never returned by any route nor logged.
#[derive(Clone, Debug, PartialEq)]
pub struct SetSecretValueRequest {
    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetSecretValueRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(value: impl Into<String>) -> Self {
        Self {
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetSecretValueRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            value: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetSecretValueRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetSecretValueRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetSecretValueRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
