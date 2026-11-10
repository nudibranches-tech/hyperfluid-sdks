// this file is @generated
use super::{budget_author::BudgetAuthor, spend_window::SpendWindow};

/// One ceiling.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SpendBudget {
    /// `None` for the organization-wide ceiling.
    pub api_key_id: Option<uuid::Uuid>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    pub limit_micro_credits: i64,

    pub organization_id: uuid::Uuid,

    pub set_by: BudgetAuthor,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub window: SpendWindow,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SpendBudget {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        limit_micro_credits: i64,
        organization_id: uuid::Uuid,
        set_by: impl Into<BudgetAuthor>,
        updated_at: chrono::DateTime<chrono::Utc>,
        window: impl Into<SpendWindow>,
    ) -> Self {
        Self {
            api_key_id: None,
            created_at,
            id,
            limit_micro_credits,
            organization_id,
            set_by: set_by.into(),
            updated_at,
            window: window.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SpendBudget {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("api_key_id")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("limit_micro_credits")?;
        let field_4 = fields.required("organization_id")?;
        let field_5 = fields.required("set_by")?;
        let field_6 = fields.required("updated_at")?;
        let field_7 = fields.required("window")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key_id: field_0,
            created_at: field_1,
            id: field_2,
            limit_micro_credits: field_3,
            organization_id: field_4,
            set_by: field_5,
            updated_at: field_6,
            window: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SpendBudget {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "api_key_id", &self.api_key_id)?;
        out.put("created_at", &self.created_at)?;
        out.put("id", &self.id)?;
        out.put("limit_micro_credits", &self.limit_micro_credits)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("set_by", &self.set_by)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("window", &self.window)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SpendBudget {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SpendBudget {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
