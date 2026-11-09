// this file is @generated

/// One selectable choice of a question.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct QuestionOption {
    /// Explanation of what choosing this option means.
    pub description: String,

    /// Display text (short, 1–5 words).
    pub label: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuestionOption {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(description: impl Into<String>, label: impl Into<String>) -> Self {
        Self {
            description: description.into(),
            label: label.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QuestionOption {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("description")?;
        let field_1 = fields.required("label")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            label: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QuestionOption {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("description", &self.description)?;
        out.put("label", &self.label)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QuestionOption {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QuestionOption {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
