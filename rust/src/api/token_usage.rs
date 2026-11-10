// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`TokenUsage::list_by_model`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TokenUsageListByModelOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// The `source` query parameter.
    pub source: Option<UsageSource>,
}

impl TokenUsageListByModelOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            source: None,
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
    }

    /// Sets the `source` query parameter.
    #[must_use]
    pub fn source(mut self, source: impl Into<UsageSource>) -> Self {
        self.source = Some(source.into());
        self
    }

    /// Sets the `source` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_source(mut self, source: Option<UsageSource>) -> Self {
        self.source = source;
        self
    }
}

/// Query and header parameters of [`TokenUsage::list_by_principal`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TokenUsageListByPrincipalOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// The `source` query parameter.
    pub source: Option<UsageSource>,
}

impl TokenUsageListByPrincipalOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            source: None,
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
    }

    /// Sets the `source` query parameter.
    #[must_use]
    pub fn source(mut self, source: impl Into<UsageSource>) -> Self {
        self.source = Some(source.into());
        self
    }

    /// Sets the `source` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_source(mut self, source: Option<UsageSource>) -> Self {
        self.source = source;
        self
    }
}

/// Query and header parameters of [`TokenUsage::retrieve_report`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TokenUsageRetrieveReportOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl TokenUsageRetrieveReportOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
    }
}

/// Query and header parameters of [`TokenUsage::retrieve_summary`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TokenUsageRetrieveSummaryOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// The `source` query parameter.
    pub source: Option<UsageSource>,
}

impl TokenUsageRetrieveSummaryOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            source: None,
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
    }

    /// Sets the `source` query parameter.
    #[must_use]
    pub fn source(mut self, source: impl Into<UsageSource>) -> Self {
        self.source = Some(source.into());
        self
    }

    /// Sets the `source` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_source(mut self, source: Option<UsageSource>) -> Self {
        self.source = source;
        self
    }
}

/// The token usage API, from the client's
/// [`token_usage`](crate::api::Hyperfluid::token_usage).
#[derive(Clone)]
pub struct TokenUsage {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for TokenUsage {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("TokenUsage")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl TokenUsage {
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

    /// The timeseries API, with the options of this one.
    #[must_use]
    pub fn timeseries(&self) -> super::TokenUsageTimeseries {
        super::TokenUsageTimeseries::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// Token totals broken down by model.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/token-usage/by-model`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403).
    pub fn list_by_model(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageListByModelOptions>>,
    ) -> crate::api::Call<Vec<crate::models::ModelUsage>> {
        let TokenUsageListByModelOptions { range, source } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/by-model",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("source", source)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Token totals broken down by principal (api key / service account / user).
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/token-usage/by-principal`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403).
    pub fn list_by_principal(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageListByPrincipalOptions>>,
    ) -> crate::api::Call<Vec<crate::models::PrincipalUsage>> {
        let TokenUsageListByPrincipalOptions { range, source } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/by-principal",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("source", source)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Accounting report as a downloadable PDF (totals + by-model + by-principal
    /// tables) for the range.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/token-usage/report.pdf`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403).
    pub fn retrieve_report(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageRetrieveReportOptions>>,
    ) -> crate::api::Call<crate::api::BinaryResponse> {
        let TokenUsageRetrieveReportOptions { range } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/report.pdf",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_options(&self.options)
        .binary(&self.cfg)
    }

    /// Org-wide token totals for the range.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/token-usage/summary`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403).
    pub fn retrieve_summary(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageRetrieveSummaryOptions>>,
    ) -> crate::api::Call<crate::models::UsageSummary> {
        let TokenUsageRetrieveSummaryOptions { range, source } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/summary",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("source", source)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
