// this file is @generated
use super::spend_window::SpendWindow;

/// A spend budget of the key over one window.
#[derive(Clone, Debug, PartialEq)]
pub struct LlmKeyLimitBudgetVariant {
    /// Whole credits, as the budget is typed in the console.
    pub credits: i64,

    pub r#type: String,

    pub window: SpendWindow,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LlmKeyLimitBudgetVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(credits: i64, window: impl Into<SpendWindow>) -> Self {
        Self {
            credits,
            r#type: "budget".into(),
            window: window.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LlmKeyLimitBudgetVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("credits")?;
        let field_1 = fields.required("type")?;
        let field_2 = fields.required("window")?;
        let rest = fields.rest()?;
        Ok(Self {
            credits: field_0,
            r#type: field_1,
            window: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LlmKeyLimitBudgetVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("credits", &self.credits)?;
        out.put("type", &self.r#type)?;
        out.put("window", &self.window)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LlmKeyLimitBudgetVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LlmKeyLimitBudgetVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
