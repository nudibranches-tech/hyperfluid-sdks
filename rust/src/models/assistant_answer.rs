// this file is @generated

/// The assistant's grounded answer plus machine-usable pointers the UI turns
/// into one-click chips: `suggested_object_types`/`suggested_actions` are
/// `api_name`s that MUST exist in the model (the server drops any the LLM
/// invents before returning — same defence-in-depth posture as
/// `sanitize_proposal`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AssistantAnswer {
    pub answer: String,

    pub suggested_actions: Option<Vec<String>>,

    pub suggested_object_types: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AssistantAnswer {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(answer: impl Into<String>) -> Self {
        Self {
            answer: answer.into(),
            suggested_actions: None,
            suggested_object_types: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AssistantAnswer {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("answer")?;
        let field_1 = fields.optional("suggested_actions")?;
        let field_2 = fields.optional("suggested_object_types")?;
        let rest = fields.rest()?;
        Ok(Self {
            answer: field_0,
            suggested_actions: field_1,
            suggested_object_types: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AssistantAnswer {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("answer", &self.answer)?;
        crate::models::codec::put_some(out, "suggested_actions", &self.suggested_actions)?;
        crate::models::codec::put_some(
            out,
            "suggested_object_types",
            &self.suggested_object_types,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AssistantAnswer {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AssistantAnswer {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
