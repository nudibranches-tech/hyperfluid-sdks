// this file is @generated

/// A natural-language question about the org's ontology. The assistant is
/// grounded ONLY on the semantic definitions (object types, properties, links,
/// actions) — pure console-DB metadata, no Trino — so it can answer "how do
/// Patient and Encounter relate?" or "what can I do to an Encounter?" and point
/// the user at the right object type / action to open next. It resolves no
/// instances itself; navigating to real rows stays the (JWT-governed) instance
/// layer's job.
#[derive(Clone, Debug, PartialEq)]
pub struct AssistantRequest {
    /// Model override, same contract as [`GenerateOntologyRequest::model`];
    /// `None` uses the deployment's configured copilot model.
    pub model: Option<Option<String>>,

    pub question: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AssistantRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(question: impl Into<String>) -> Self {
        Self {
            model: None,
            question: question.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(Some(model.into()));
        self
    }

    /// Sends `model` as `null`, clearing it.
    #[must_use]
    pub fn clear_model(mut self) -> Self {
        self.model = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AssistantRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("model")?;
        let field_1 = fields.required("question")?;
        let rest = fields.rest()?;
        Ok(Self {
            model: field_0,
            question: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AssistantRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("question", &self.question)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AssistantRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AssistantRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
