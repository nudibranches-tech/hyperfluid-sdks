// this file is @generated

/// Consumption grouped by model, for the credits panel.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreditSpendByModel {
    pub calls: i64,

    pub model_id: String,

    pub spent_micro_credits: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditSpendByModel {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(calls: i64, model_id: impl Into<String>, spent_micro_credits: i64) -> Self {
        Self {
            calls,
            model_id: model_id.into(),
            spent_micro_credits,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreditSpendByModel {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("calls")?;
        let field_1 = fields.required("model_id")?;
        let field_2 = fields.required("spent_micro_credits")?;
        let rest = fields.rest()?;
        Ok(Self {
            calls: field_0,
            model_id: field_1,
            spent_micro_credits: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreditSpendByModel {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("calls", &self.calls)?;
        out.put("model_id", &self.model_id)?;
        out.put("spent_micro_credits", &self.spent_micro_credits)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreditSpendByModel {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreditSpendByModel {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
