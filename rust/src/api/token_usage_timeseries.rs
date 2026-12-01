// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`TokenUsageTimeseries::list_by_model`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TokenUsageTimeseriesListByModelOptions {
    /// Trailing window ending now. Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of the window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of the window (exclusive), RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 400 days) and echoed by the answer.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
    /// Force a store. Without it, the live one answers when it still holds the
    /// whole window, the hourly rollup otherwise.
    pub source: Option<UsageSource>,
}

impl TokenUsageTimeseriesListByModelOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            from: None,
            to: None,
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

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `from` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_from(mut self, from: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = from;
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `to` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_to(mut self, to: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = to;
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
    /// Trailing window ending now. Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of the window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of the window (exclusive), RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 400 days) and echoed by the answer.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
    /// Force a store. Without it, the live one answers when it still holds the
    /// whole window, the hourly rollup otherwise.
    pub source: Option<UsageSource>,
}

impl TokenUsageTimeseriesListByPrincipalOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            from: None,
            to: None,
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

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `from` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_from(mut self, from: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = from;
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `to` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_to(mut self, to: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = to;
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

    /// Token consumption over the window, one point per (bucket, model) — the
    /// trend chart draws a series per model.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-model`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403).
    pub fn list_by_model(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageTimeseriesListByModelOptions>>,
    ) -> crate::api::Call<Vec<crate::models::ModelUsageTimePoint>> {
        let TokenUsageTimeseriesListByModelOptions {
            range,
            from,
            to,
            source,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-model",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("source", source)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Token consumption over the window, one point per (bucket, principal) — the
    /// trend chart draws a series per api key / service account / user.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-principal`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403).
    pub fn list_by_principal(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageTimeseriesListByPrincipalOptions>>,
    ) -> crate::api::Call<Vec<crate::models::PrincipalUsageTimePoint>> {
        let TokenUsageTimeseriesListByPrincipalOptions {
            range,
            from,
            to,
            source,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-principal",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("source", source)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
