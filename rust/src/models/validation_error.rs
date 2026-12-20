// this file is @generated

/// One line-level error of a rejected batch (at most `VALIDATION_ERRORS_MAX`). `line` is 0-based;
/// `None` for a file-level error.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ValidationError {
    pub code: String,

    pub line: Option<i32>,

    pub message: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ValidationError {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(code: impl Into<String>, message: impl Into<String>) -> Self {
        Self {
            code: code.into(),
            line: None,
            message: message.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ValidationError {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("code")?;
        let field_1 = fields.optional("line")?;
        let field_2 = fields.required("message")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            line: field_1,
            message: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ValidationError {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("code", &self.code)?;
        crate::models::codec::put_some(out, "line", &self.line)?;
        out.put("message", &self.message)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ValidationError {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ValidationError {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
