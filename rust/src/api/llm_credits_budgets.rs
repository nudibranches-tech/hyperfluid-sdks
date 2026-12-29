// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The llm credits budgets API, from
/// [`LlmCredits::budgets`](crate::api::LlmCredits::budgets).
#[derive(Clone)]
pub struct LlmCreditsBudgets {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for LlmCreditsBudgets {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("LlmCreditsBudgets")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl LlmCreditsBudgets {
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

    /// Every ceiling in force for this organization: its own, and its keys'.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/credits/budgets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CreditBudgetsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/credits/budgets",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Set a ceiling on one API key.
    ///
    /// Refused when it exceeds the organization's own ceiling for the same window. A ceiling
    /// the platform set on the key is not changed here: a higher one goes through an access
    /// request.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/sapience/credits/budgets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        set_key_budget_body: crate::models::SetKeyBudgetBody,
    ) -> crate::api::Call<crate::models::SpendBudget> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/sapience/credits/budgets",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(set_key_budget_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Remove a ceiling.
    ///
    /// Only a ceiling the organization set can be removed, not one the platform set.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/sapience/credits/budgets/{budget_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        budget_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/sapience/credits/budgets/{budget_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("budget_id", budget_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
