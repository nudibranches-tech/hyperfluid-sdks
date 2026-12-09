// this file is @generated

/// What a place's model key is: its purpose, its model, its budget (in credits) and what it
/// spent this month when the gateway says it.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct PlaceModelView {
    /// The monthly ceiling, in platform credits (1 credit = 1 USD of upstream cost).
    pub budget_credits: Option<f64>,

    pub model: Option<String>,

    pub purpose: Option<String>,

    /// Spent this month, in credits, as the gateway last said; absent when unread.
    pub spent_credits: Option<f64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlaceModelView {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            budget_credits: None,
            model: None,
            purpose: None,
            spent_credits: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlaceModelView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("budget_credits")?;
        let field_1 = fields.optional("model")?;
        let field_2 = fields.optional("purpose")?;
        let field_3 = fields.optional("spent_credits")?;
        let rest = fields.rest()?;
        Ok(Self {
            budget_credits: field_0,
            model: field_1,
            purpose: field_2,
            spent_credits: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlaceModelView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "budget_credits", &self.budget_credits)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "purpose", &self.purpose)?;
        crate::models::codec::put_some(out, "spent_credits", &self.spent_credits)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlaceModelView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlaceModelView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
