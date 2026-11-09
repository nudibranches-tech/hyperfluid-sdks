// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ObjectDeleteFailure {
    /// The S3 error code, e.g. `AccessDenied`.
    pub code: Option<String>,

    pub key: String,

    pub message: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectDeleteFailure {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>) -> Self {
        Self {
            code: None,
            key: key.into(),
            message: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ObjectDeleteFailure {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("code")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.optional("message")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            key: field_1,
            message: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ObjectDeleteFailure {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "code", &self.code)?;
        out.put("key", &self.key)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ObjectDeleteFailure {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ObjectDeleteFailure {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
