// this file is @generated
use super::harbor_storage_budget::HarborStorageBudget;

/// A harbor's storage budget.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HarborBudgetResponse {
    pub budget: HarborStorageBudget,

    pub harbor_id: uuid::Uuid,

    /// The environment's slug.
    pub harbor_slug: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Who wrote the budget last (`user:<id>` or `serviceaccount:<id>`).
    pub updated_by: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborBudgetResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        budget: HarborStorageBudget,
        harbor_id: uuid::Uuid,
        harbor_slug: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        updated_by: impl Into<String>,
    ) -> Self {
        Self {
            budget,
            harbor_id,
            harbor_slug: harbor_slug.into(),
            updated_at,
            updated_by: updated_by.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HarborBudgetResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("budget")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("harbor_slug")?;
        let field_3 = fields.required("updated_at")?;
        let field_4 = fields.required("updated_by")?;
        let rest = fields.rest()?;
        Ok(Self {
            budget: field_0,
            harbor_id: field_1,
            harbor_slug: field_2,
            updated_at: field_3,
            updated_by: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HarborBudgetResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("budget", &self.budget)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("harbor_slug", &self.harbor_slug)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("updated_by", &self.updated_by)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HarborBudgetResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HarborBudgetResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
