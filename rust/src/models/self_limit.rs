// this file is @generated
use super::budget_window::BudgetWindow;

/// A stored self-limit, with the most it may be raised to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SelfLimit {
    pub api_key_id: Option<uuid::Uuid>,

    pub budget_window: BudgetWindow,

    /// The highest value the contract (the plan, or a cap the platform set on
    /// this target) lets the organization set. Absent: no ceiling.
    pub ceiling_tokens: Option<i64>,

    pub harbor_id: Option<uuid::Uuid>,

    pub limit_tokens: i64,

    pub model: Option<String>,

    pub principal_id: Option<uuid::Uuid>,

    pub scope: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SelfLimit {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        budget_window: impl Into<BudgetWindow>,
        limit_tokens: i64,
        scope: impl Into<String>,
    ) -> Self {
        Self {
            api_key_id: None,
            budget_window: budget_window.into(),
            ceiling_tokens: None,
            harbor_id: None,
            limit_tokens,
            model: None,
            principal_id: None,
            scope: scope.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SelfLimit {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("api_key_id")?;
        let field_1 = fields.required("budget_window")?;
        let field_2 = fields.optional("ceiling_tokens")?;
        let field_3 = fields.optional("harbor_id")?;
        let field_4 = fields.required("limit_tokens")?;
        let field_5 = fields.optional("model")?;
        let field_6 = fields.optional("principal_id")?;
        let field_7 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key_id: field_0,
            budget_window: field_1,
            ceiling_tokens: field_2,
            harbor_id: field_3,
            limit_tokens: field_4,
            model: field_5,
            principal_id: field_6,
            scope: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SelfLimit {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "api_key_id", &self.api_key_id)?;
        out.put("budget_window", &self.budget_window)?;
        crate::models::codec::put_some(out, "ceiling_tokens", &self.ceiling_tokens)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("limit_tokens", &self.limit_tokens)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "principal_id", &self.principal_id)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SelfLimit {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SelfLimit {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
