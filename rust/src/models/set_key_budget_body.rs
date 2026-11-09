// this file is @generated
use super::spend_window::SpendWindow;

/// Set one ceiling on one API key.
///
/// Organization-wide ceilings are deliberately NOT settable here: they bound
/// the platform's exposure and are the cockpit's to set. An org admin
/// allocates inside what was sold.
#[derive(Clone, Debug, PartialEq)]
pub struct SetKeyBudgetBody {
    pub api_key_id: uuid::Uuid,

    /// Whole credits, as a human types them.
    pub credits: i64,

    pub window: SpendWindow,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetKeyBudgetBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(api_key_id: uuid::Uuid, credits: i64, window: impl Into<SpendWindow>) -> Self {
        Self {
            api_key_id,
            credits,
            window: window.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetKeyBudgetBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_key_id")?;
        let field_1 = fields.required("credits")?;
        let field_2 = fields.required("window")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key_id: field_0,
            credits: field_1,
            window: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetKeyBudgetBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_key_id", &self.api_key_id)?;
        out.put("credits", &self.credits)?;
        out.put("window", &self.window)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetKeyBudgetBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetKeyBudgetBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
