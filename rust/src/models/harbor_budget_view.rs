// this file is @generated
use super::{harbor_budget_cell::HarborBudgetCell, harbor_storage_budget::HarborStorageBudget};

/// A harbor's budget with its usage.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HarborBudgetView {
    pub budget: HarborStorageBudget,

    pub cells: Vec<HarborBudgetCell>,

    pub harbor_id: uuid::Uuid,

    pub harbor_slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborBudgetView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        budget: HarborStorageBudget,
        cells: Vec<HarborBudgetCell>,
        harbor_id: uuid::Uuid,
        harbor_slug: impl Into<String>,
    ) -> Self {
        Self {
            budget,
            cells,
            harbor_id,
            harbor_slug: harbor_slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HarborBudgetView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("budget")?;
        let field_1 = fields.required("cells")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("harbor_slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            budget: field_0,
            cells: field_1,
            harbor_id: field_2,
            harbor_slug: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HarborBudgetView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("budget", &self.budget)?;
        out.put("cells", &self.cells)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("harbor_slug", &self.harbor_slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HarborBudgetView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HarborBudgetView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
