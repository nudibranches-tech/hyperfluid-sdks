// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`LlmTokenBudgets::retrieve_organization_sapience_availability`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions {
    /// A shared model, or one of the organization's own servings.
    pub model: String,
}

impl LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(model: impl Into<String>) -> Self {
        Self {
            model: model.into(),
        }
    }
}

/// The llm token budgets API, from the client's
/// [`llm_token_budgets`](crate::api::Hyperfluid::llm_token_budgets).
#[derive(Clone)]
pub struct LlmTokenBudgets {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for LlmTokenBudgets {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("LlmTokenBudgets")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl LlmTokenBudgets {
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

    /// The budgets API, with the options of this one.
    #[must_use]
    pub fn budgets(&self) -> super::LlmTokenBudgetsBudgets {
        super::LlmTokenBudgetsBudgets::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// Typical load of a model per hour of the week, off-peak windows, own use.
    ///
    /// The load is in-flight over capacity of the gateway, over 28 days, with no
    /// trace of any organization. A model with no bounded capacity answers
    /// `state: no_capacity_data` and no chart. A model that is not a shared model
    /// or one of the organization's own servings is a 404.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/availability`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 503).
    pub fn retrieve_organization_sapience_availability(
        &self,
        organization_id: uuid::Uuid,
        options: LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions,
    ) -> crate::api::Call<crate::models::Availability> {
        let LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions { model } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/availability",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_query_param("model", &model)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
