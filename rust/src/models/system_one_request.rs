// this file is @generated
use super::system_one_question::SystemOneQuestion;

/// TypeSafe's `SystemOneRequest`: named questions about one state.
#[derive(Clone, Debug, PartialEq)]
pub struct SystemOneRequest {
    /// Not supported: a request carrying assets is refused.
    pub assets: Option<serde_json::Value>,

    /// Required on the org-scoped surface; ignored on per-model routes.
    pub model: Option<Option<String>>,

    /// Question name → question, asked and answered in this order.
    pub questions: std::collections::HashMap<String, SystemOneQuestion>,

    /// A string, or an object or array sent to the model as its JSON text.
    pub state: serde_json::Value,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SystemOneRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        questions: std::collections::HashMap<String, SystemOneQuestion>,
        state: serde_json::Value,
    ) -> Self {
        Self {
            assets: None,
            model: None,
            questions,
            state,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `assets`.
    #[must_use]
    pub fn assets(mut self, assets: impl Into<serde_json::Value>) -> Self {
        self.assets = Some(assets.into());
        self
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

impl crate::models::codec::Decode for SystemOneRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("assets")?;
        let field_1 = fields.nullable("model")?;
        let field_2 = fields.required("questions")?;
        let field_3 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            assets: field_0,
            model: field_1,
            questions: field_2,
            state: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SystemOneRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "assets", &self.assets)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("questions", &self.questions)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SystemOneRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SystemOneRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
