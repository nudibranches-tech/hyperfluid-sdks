// this file is @generated
use super::budget_window::BudgetWindow;

/// One self-limit the organization sets on itself.
#[derive(Clone, Debug, PartialEq)]
pub struct SelfLimitInput {
    /// An `api_key` limit: the key.
    pub api_key_id: Option<Option<uuid::Uuid>>,

    pub budget_window: BudgetWindow,

    /// An `environment` or `environment_model` limit; absent there it is the
    /// `unassigned` environment. Absent on every other scope.
    pub harbor_id: Option<Option<uuid::Uuid>>,

    /// Counted tokens, positive.
    pub limit_tokens: i64,

    /// A `model` or `environment_model` limit: the model's name.
    pub model: Option<Option<String>>,

    /// A `user` limit: the user's console id (`users.id`); a `service_account`
    /// limit: the account's (`service_accounts.id`).
    pub principal_id: Option<Option<uuid::Uuid>>,

    /// `organization` | `environment` | `environment_model` | `model` |
    /// `user` | `service_account` | `api_key`. Never `contract`.
    pub scope: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SelfLimitInput {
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
            harbor_id: None,
            limit_tokens,
            model: None,
            principal_id: None,
            scope: scope.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `api_key_id`.
    #[must_use]
    pub fn api_key_id(mut self, api_key_id: impl Into<uuid::Uuid>) -> Self {
        self.api_key_id = Some(Some(api_key_id.into()));
        self
    }

    /// Sends `api_key_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_api_key_id(mut self) -> Self {
        self.api_key_id = Some(None);
        self
    }

    /// Sets `harbor_id`.
    #[must_use]
    pub fn harbor_id(mut self, harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.harbor_id = Some(Some(harbor_id.into()));
        self
    }

    /// Sends `harbor_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_harbor_id(mut self) -> Self {
        self.harbor_id = Some(None);
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(Some(model.into()));
        self
    }

    /// Sends `model` as `null`, clearing it.
    #[must_use]
    pub fn clear_model(mut self) -> Self {
        self.model = Some(None);
        self
    }

    /// Sets `principal_id`.
    #[must_use]
    pub fn principal_id(mut self, principal_id: impl Into<uuid::Uuid>) -> Self {
        self.principal_id = Some(Some(principal_id.into()));
        self
    }

    /// Sends `principal_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_principal_id(mut self) -> Self {
        self.principal_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SelfLimitInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("api_key_id")?;
        let field_1 = fields.required("budget_window")?;
        let field_2 = fields.nullable("harbor_id")?;
        let field_3 = fields.required("limit_tokens")?;
        let field_4 = fields.nullable("model")?;
        let field_5 = fields.nullable("principal_id")?;
        let field_6 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key_id: field_0,
            budget_window: field_1,
            harbor_id: field_2,
            limit_tokens: field_3,
            model: field_4,
            principal_id: field_5,
            scope: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SelfLimitInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "api_key_id", &self.api_key_id)?;
        out.put("budget_window", &self.budget_window)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("limit_tokens", &self.limit_tokens)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "principal_id", &self.principal_id)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SelfLimitInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SelfLimitInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
