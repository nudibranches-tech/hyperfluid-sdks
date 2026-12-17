// this file is @generated
use super::{budget_window::BudgetWindow, limit_source::LimitSource};

/// One budget of one scope target in one window, with what has been counted.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScopeBudget {
    pub api_key_id: Option<uuid::Uuid>,

    pub budget_window: BudgetWindow,

    /// What the contract allows on this target (the plan, or a cap the
    /// platform set), when it sets something.
    pub contract_limit_tokens: Option<i64>,

    /// The environment of an `environment` or `environment_model` budget;
    /// absent there it is the `unassigned` environment.
    pub harbor_id: Option<uuid::Uuid>,

    pub limit_source: Option<LimitSource>,

    /// The effective limit: the tighter of the contract's and the
    /// organization's. Absent when this scope carries no limit.
    pub limit_tokens: Option<i64>,

    pub model: Option<String>,

    /// What the organization set on this target, when it did.
    pub organization_limit_tokens: Option<i64>,

    /// The `users.id` or `service_accounts.id` of a principal budget.
    pub principal_id: Option<uuid::Uuid>,

    /// What is left of the limit, zero at the earliest. Absent without a limit.
    pub remaining_tokens: Option<i64>,

    /// `api_key` | `user` | `service_account` | `environment_model` |
    /// `environment` | `model` | `organization` | `contract`.
    pub scope: String,

    /// Tokens actually consumed in this window.
    pub used_consumed: i64,

    /// Tokens counted against the budget in this window (after the off-peak
    /// discount).
    pub used_counted: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScopeBudget {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        budget_window: impl Into<BudgetWindow>,
        scope: impl Into<String>,
        used_consumed: i64,
        used_counted: i64,
    ) -> Self {
        Self {
            api_key_id: None,
            budget_window: budget_window.into(),
            contract_limit_tokens: None,
            harbor_id: None,
            limit_source: None,
            limit_tokens: None,
            model: None,
            organization_limit_tokens: None,
            principal_id: None,
            remaining_tokens: None,
            scope: scope.into(),
            used_consumed,
            used_counted,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScopeBudget {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("api_key_id")?;
        let field_1 = fields.required("budget_window")?;
        let field_2 = fields.optional("contract_limit_tokens")?;
        let field_3 = fields.optional("harbor_id")?;
        let field_4 = fields.optional("limit_source")?;
        let field_5 = fields.optional("limit_tokens")?;
        let field_6 = fields.optional("model")?;
        let field_7 = fields.optional("organization_limit_tokens")?;
        let field_8 = fields.optional("principal_id")?;
        let field_9 = fields.optional("remaining_tokens")?;
        let field_10 = fields.required("scope")?;
        let field_11 = fields.required("used_consumed")?;
        let field_12 = fields.required("used_counted")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key_id: field_0,
            budget_window: field_1,
            contract_limit_tokens: field_2,
            harbor_id: field_3,
            limit_source: field_4,
            limit_tokens: field_5,
            model: field_6,
            organization_limit_tokens: field_7,
            principal_id: field_8,
            remaining_tokens: field_9,
            scope: field_10,
            used_consumed: field_11,
            used_counted: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScopeBudget {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "api_key_id", &self.api_key_id)?;
        out.put("budget_window", &self.budget_window)?;
        crate::models::codec::put_some(out, "contract_limit_tokens", &self.contract_limit_tokens)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "limit_source", &self.limit_source)?;
        crate::models::codec::put_some(out, "limit_tokens", &self.limit_tokens)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(
            out,
            "organization_limit_tokens",
            &self.organization_limit_tokens,
        )?;
        crate::models::codec::put_some(out, "principal_id", &self.principal_id)?;
        crate::models::codec::put_some(out, "remaining_tokens", &self.remaining_tokens)?;
        out.put("scope", &self.scope)?;
        out.put("used_consumed", &self.used_consumed)?;
        out.put("used_counted", &self.used_counted)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScopeBudget {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScopeBudget {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
