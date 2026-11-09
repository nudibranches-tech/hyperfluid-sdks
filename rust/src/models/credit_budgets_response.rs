// this file is @generated
use super::spend_budget::SpendBudget;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreditBudgetsResponse {
    pub budgets: Vec<SpendBudget>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditBudgetsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(budgets: Vec<SpendBudget>) -> Self {
        Self {
            budgets,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreditBudgetsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("budgets")?;
        let rest = fields.rest()?;
        Ok(Self {
            budgets: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreditBudgetsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("budgets", &self.budgets)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreditBudgetsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreditBudgetsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
