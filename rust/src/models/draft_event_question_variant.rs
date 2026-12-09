// this file is @generated

/// A question the Assistant asks before it guesses (a first draft only, at most five): the
/// person picks one of the `choices` or says something else, and the answers refine the draft.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventQuestionVariant {
    pub choices: Vec<String>,

    pub id: String,

    pub text: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventQuestionVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(choices: Vec<String>, id: impl Into<String>, text: impl Into<String>) -> Self {
        Self {
            choices,
            id: id.into(),
            text: text.into(),
            r#type: "question".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventQuestionVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("choices")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("text")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            choices: field_0,
            id: field_1,
            text: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventQuestionVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("choices", &self.choices)?;
        out.put("id", &self.id)?;
        out.put("text", &self.text)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventQuestionVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventQuestionVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
