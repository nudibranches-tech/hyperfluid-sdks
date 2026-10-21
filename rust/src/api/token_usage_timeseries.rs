// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`TokenUsageTimeseries::list_by_model`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TokenUsageTimeseriesListByModelOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// The `source` query parameter.
    pub source: Option<UsageSource>,
}

impl TokenUsageTimeseriesListByModelOptions {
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

/// Query and header parameters of [`TokenUsageTimeseries::list_by_principal`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TokenUsageTimeseriesListByPrincipalOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// The `source` query parameter.
    pub source: Option<UsageSource>,
}

impl TokenUsageTimeseriesListByPrincipalOptions {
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

/// The token usage timeseries API, from
/// [`TokenUsage::timeseries`](crate::api::TokenUsage::timeseries).
#[derive(Clone)]
pub struct TokenUsageTimeseries {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for TokenUsageTimeseries {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("TokenUsageTimeseries")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl TokenUsageTimeseries {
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

    /// Token consumption over the range, one point per (bucket, model) — the trend
    /// chart draws a series per model.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-model`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403).
    pub fn list_by_model(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageTimeseriesListByModelOptions>>,
    ) -> crate::api::Call<Vec<crate::models::ModelUsageTimePoint>> {
        let TokenUsageTimeseriesListByModelOptions { range, source } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-model",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("source", source)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Token consumption over the range, one point per (bucket, principal) — the
    /// trend chart draws a series per api key / service account / user.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-principal`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403).
    pub fn list_by_principal(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageTimeseriesListByPrincipalOptions>>,
    ) -> crate::api::Call<Vec<crate::models::PrincipalUsageTimePoint>> {
        let TokenUsageTimeseriesListByPrincipalOptions { range, source } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-principal",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("source", source)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
