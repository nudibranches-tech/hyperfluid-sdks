// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The llm token budgets budgets limits API, from
/// [`LlmTokenBudgetsBudgets::limits`](crate::api::LlmTokenBudgetsBudgets::limits).
#[derive(Clone)]
pub struct LlmTokenBudgetsBudgetsLimits {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for LlmTokenBudgetsBudgetsLimits {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("LlmTokenBudgetsBudgetsLimits")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl LlmTokenBudgetsBudgetsLimits {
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

    /// The limits the organization set on itself.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/budgets/limits`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::SelfLimits> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/budgets/limits",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Replace the limits the organization set on itself.
    ///
    /// The body is the WHOLE list: a row absent from it is lifted, and sending the
    /// same list twice changes nothing. A limit can only tighten what the contract
    /// gives: above the contract's value for the same target, or zero, it is
    /// refused with 422. The platform's own rows are never touched. Requires
    /// `organization:update`. `api_key` rows are refused with 422 and never
    /// deleted by this write: a key's budget is set on
    /// `PUT .../api-keys/{key_id}/rate-limits`.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/sapience/budgets/limits`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 422).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        set_self_limits_request: crate::models::SetSelfLimitsRequest,
    ) -> crate::api::Call<crate::models::SelfLimits> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/sapience/budgets/limits",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(set_self_limits_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
