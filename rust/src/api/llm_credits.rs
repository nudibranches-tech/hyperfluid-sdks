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
    /// Column to order by. Absent keeps the default, newest line first
    /// (`created_at` descending).
    pub sort: Option<CreditLedgerSort>,
    /// Sort direction; ignored when `sort` is absent. Defaults to `asc`.
    pub dir: Option<SortDir>,
}

impl LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            offset: None,
            sort: None,
            dir: None,
        }
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }

    /// Sets the `offset` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_offset(mut self, offset: Option<i64>) -> Self {
        self.offset = offset;
        self
    }

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<CreditLedgerSort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<CreditLedgerSort>) -> Self {
        self.sort = sort;
        self
    }

    /// Sets the `dir` query parameter.
    #[must_use]
    pub fn dir(mut self, dir: impl Into<SortDir>) -> Self {
        self.dir = Some(dir.into());
        self
    }

    /// Sets the `dir` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_dir(mut self, dir: Option<SortDir>) -> Self {
        self.dir = dir;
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

    /// The budgets API, with the options of this one.
    #[must_use]
    pub fn budgets(&self) -> super::LlmCreditsBudgets {
        super::LlmCreditsBudgets::new(self.cfg.clone()).with_options(self.options.clone())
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn retrieve_organization_sapience_credits_ledger_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions>>,
    ) -> crate::api::Call<crate::models::CreditLedgerResponse> {
        let LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions {
            limit,
            offset,
            sort,
            dir,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/credits/ledger",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_optional_query_param("sort", sort)
        .with_optional_query_param("dir", dir)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The statement, newest first unless `sort` asks otherwise.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/credits/ledger`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`CreditLedgerLine`](crate::models::CreditLedgerLine) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_organization_sapience_credits_ledger(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions>>,
    ) -> crate::api::PageCall<crate::models::CreditLedgerResponse, crate::models::CreditLedgerLine>
    {
        static WALK: crate::api::pagination::Walk<
            LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions,
        > = crate::api::pagination::Walk::Offset {
            get: |options| options.offset,
            set: |options, position| options.offset = Some(position),
        };
        let this = self.clone();
        let call = move |options: LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions| {
            this.retrieve_organization_sapience_credits_ledger_request(
                organization_id.clone(),
                options,
            )
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::LLM_CREDITS_RETRIEVE_ORGANIZATION_SAPIENCE_CREDITS_LEDGER,
            call,
        )
    }
}
