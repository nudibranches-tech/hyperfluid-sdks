// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`LlmTokenBudgetsBudgets::list_slots`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct LlmTokenBudgetsBudgetsListSlotsOptions {
    /// Start of the window, RFC 3339 (inclusive).
    pub from: chrono::DateTime<chrono::Utc>,
    /// End of the window, RFC 3339 (exclusive), after `from` and at most 31
    /// days later.
    pub to: chrono::DateTime<chrono::Utc>,
    /// Only this scope (`api_key`, `environment_model`, `environment`,
    /// `model`, `organization`).
    pub scope: Option<String>,
}

impl LlmTokenBudgetsBudgetsListSlotsOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(
        from: impl Into<chrono::DateTime<chrono::Utc>>,
        to: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        Self {
            from: from.into(),
            to: to.into(),
            scope: None,
        }
    }

    /// Sets the `scope` query parameter.
    #[must_use]
    pub fn scope(mut self, scope: impl Into<String>) -> Self {
        self.scope = Some(scope.into());
        self
    }

    /// Sets the `scope` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scope(mut self, scope: Option<String>) -> Self {
        self.scope = scope;
        self
    }
}

/// The llm token budgets budgets API, from
/// [`LlmTokenBudgets::budgets`](crate::api::LlmTokenBudgets::budgets).
#[derive(Clone)]
pub struct LlmTokenBudgetsBudgets {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for LlmTokenBudgetsBudgets {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("LlmTokenBudgetsBudgets")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl LlmTokenBudgetsBudgets {
    pub(super) fn new(cfg: std::sync::Arc<Configuration>) -> Self {
        Self {
            cfg,
            options: crate::api::RequestOptions::default(),
        }
    }

    /// Applies `options` (headers, timeout, retries, idempotency key) to the calls made
    /// through the returned value.
    #[must_use]
    pub fn with_options(mut self, options: crate::api::RequestOptions) -> Self {
        self.options = options;
        self
    }

    /// The limits API, with the options of this one.
    #[must_use]
    pub fn limits(&self) -> super::LlmTokenBudgetsBudgetsLimits {
        super::LlmTokenBudgetsBudgetsLimits::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// Limits, live counters, class per model and off-peak state.
    ///
    /// One entry per budget that carries a limit (the plan's contract numbers, the
    /// platform's caps, the organization's own), plus the organization's headline
    /// slot and month. `limit_source` says who set the effective limit.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/budgets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::BudgetsOverview> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/budgets",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Counted and consumed tokens per 2h slot, for the heatmap.
    ///
    /// Oldest first, at most 31 days per read and 20 000 rows (`truncated` says
    /// when the answer was cut; narrow it with `scope`).
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/budgets/slots`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn list_slots(
        &self,
        organization_id: uuid::Uuid,
        options: LlmTokenBudgetsBudgetsListSlotsOptions,
    ) -> crate::api::Call<crate::models::SlotHistory> {
        let LlmTokenBudgetsBudgetsListSlotsOptions { from, to, scope } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/budgets/slots",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_query_param("from", &from)
        .with_query_param("to", &to)
        .with_optional_query_param("scope", scope)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
