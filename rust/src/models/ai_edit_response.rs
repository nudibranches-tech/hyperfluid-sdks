// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiEditResponse {
    /// The rewritten selection — what the editor diffs against the original.
    pub edited_code: String,

    /// The model that produced it.
    pub model: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiEditResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(edited_code: impl Into<String>, model: impl Into<String>) -> Self {
        Self {
            edited_code: edited_code.into(),
            model: model.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiEditResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("edited_code")?;
        let field_1 = fields.required("model")?;
        let rest = fields.rest()?;
        Ok(Self {
            edited_code: field_0,
            model: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiEditResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("edited_code", &self.edited_code)?;
        out.put("model", &self.model)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiEditResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiEditResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
