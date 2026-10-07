// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`LlmCredits::retrieve_organization_sapience_credits_ledger`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions {
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `offset` query parameter.
    pub offset: Option<i64>,
}

impl LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            offset: None,
        }
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }
}

/// The llm credits API, from the client's
/// [`llm_credits`](crate::api::Hyperfluid::llm_credits).
#[derive(Clone)]
pub struct LlmCredits {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for LlmCredits {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("LlmCredits")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl LlmCredits {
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

    /// What the organization holds.
    ///
    /// An organization that has never been granted anything gets a zero balance
    /// rather than a 404: holding nothing is a state, not an absence.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/credits`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_sapience_credits(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CreditBalance> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/credits",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every ceiling in force for this organization: its own, and its keys'.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/credits/budgets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_sapience_credits_budgets(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CreditBudgetsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/credits/budgets",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Set a ceiling on one API key.
    ///
    /// Refused when it exceeds the organization's own ceiling for the same window:
    /// a key that could out-spend its organization would make the platform's
    /// ceiling a suggestion.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/sapience/credits/budgets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn update_organization_sapience_credits_budgets(
        &self,
        organization_id: uuid::Uuid,
        set_key_budget_body: crate::models::SetKeyBudgetBody,
    ) -> crate::api::Call<crate::models::SpendBudget> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/sapience/credits/budgets",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(set_key_budget_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Remove a ceiling.
    ///
    /// Only the organization's own rows: a platform-set ceiling bounds our
    /// exposure and is not the tenant's to delete.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/sapience/credits/budgets/{budget_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_organization_sapience_credit_budget(
        &self,
        organization_id: uuid::Uuid,
        budget_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/sapience/credits/budgets/{budget_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("budget_id", &budget_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Where the credits went, by model.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/credits/by-model`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_organization_sapience_credits_by_model(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CreditSpendByModelResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/credits/by-model",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The statement, newest first.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/credits/ledger`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_organization_sapience_credits_ledger(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions>>,
    ) -> crate::api::Call<crate::models::CreditLedgerResponse> {
        let LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions { limit, offset } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/credits/ledger",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every item of [`Self::retrieve_organization_sapience_credits_ledger`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn retrieve_organization_sapience_credits_ledger_iter(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions>>,
    ) -> crate::api::Paginator<crate::models::CreditLedgerResponse, crate::models::CreditLedgerLine>
    {
        static WALK: crate::api::pagination::Walk<
            LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions,
        > = crate::api::pagination::Walk::Offset {
            get: |options| options.offset,
            set: |options, position| options.offset = Some(position),
        };
        let this = self.clone();
        let call = move |options: LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions| {
            this.retrieve_organization_sapience_credits_ledger(organization_id.clone(), options)
        };
        crate::api::Paginator::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::LLM_CREDITS_RETRIEVE_ORGANIZATION_SAPIENCE_CREDITS_LEDGER,
            call,
        )
    }
}
