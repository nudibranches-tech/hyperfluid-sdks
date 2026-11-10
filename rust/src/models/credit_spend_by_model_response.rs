// this file is @generated
use super::credit_spend_by_model::CreditSpendByModel;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreditSpendByModelResponse {
    pub models: Vec<CreditSpendByModel>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditSpendByModelResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(models: Vec<CreditSpendByModel>) -> Self {
        Self {
            models,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreditSpendByModelResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("models")?;
        let rest = fields.rest()?;
        Ok(Self {
            models: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreditSpendByModelResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("models", &self.models)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreditSpendByModelResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreditSpendByModelResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
