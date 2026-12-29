// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`TokenUsage::list_organization_inference_sites`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct TokenUsageListOrganizationInferenceSitesOptions {
    /// The shared model's name.
    pub model: String,
}

impl TokenUsageListOrganizationInferenceSitesOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(model: impl Into<String>) -> Self {
        Self {
            model: model.into(),
        }
    }
}

/// Query and header parameters of [`TokenUsage::retrieve_organization_inference_usage_by_site`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions {
    /// Start of the window, RFC 3339.
    pub from: chrono::DateTime<chrono::Utc>,
    /// End of the window (exclusive), RFC 3339, after `from`.
    pub to: chrono::DateTime<chrono::Utc>,
}

impl TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(
        from: impl Into<chrono::DateTime<chrono::Utc>>,
        to: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        Self {
            from: from.into(),
            to: to.into(),
        }
    }
}

/// Query and header parameters of [`TokenUsage::retrieve_organization_sapience_ai_usage_breakdown`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions {
    /// Start of the window, RFC 3339.
    pub from: chrono::DateTime<chrono::Utc>,
    /// End of the window (exclusive), RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 400 days) and echoed by the answer.
    pub to: chrono::DateTime<chrono::Utc>,
    /// Comma-separated model names, matched exactly.
    pub models: Option<String>,
    /// With `principal_id`: restrict to one principal.
    pub principal_type: Option<AiUsagePrincipalType>,
    /// The `principal_id` query parameter.
    pub principal_id: Option<String>,
    /// The `group_by` query parameter.
    pub group_by: OrgAiUsageGroupBy,
}

impl TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(
        from: impl Into<chrono::DateTime<chrono::Utc>>,
        to: impl Into<chrono::DateTime<chrono::Utc>>,
        group_by: impl Into<OrgAiUsageGroupBy>,
    ) -> Self {
        Self {
            from: from.into(),
            to: to.into(),
            models: None,
            principal_type: None,
            principal_id: None,
            group_by: group_by.into(),
        }
    }

    /// Sets the `models` query parameter.
    #[must_use]
    pub fn models(mut self, models: impl Into<String>) -> Self {
        self.models = Some(models.into());
        self
    }

    /// Sets the `models` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_models(mut self, models: Option<String>) -> Self {
        self.models = models;
        self
    }

    /// Sets the `principal_type` query parameter.
    #[must_use]
    pub fn principal_type(mut self, principal_type: impl Into<AiUsagePrincipalType>) -> Self {
        self.principal_type = Some(principal_type.into());
        self
    }

    /// Sets the `principal_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_principal_type(mut self, principal_type: Option<AiUsagePrincipalType>) -> Self {
        self.principal_type = principal_type;
        self
    }

    /// Sets the `principal_id` query parameter.
    #[must_use]
    pub fn principal_id(mut self, principal_id: impl Into<String>) -> Self {
        self.principal_id = Some(principal_id.into());
        self
    }

    /// Sets the `principal_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_principal_id(mut self, principal_id: Option<String>) -> Self {
        self.principal_id = principal_id;
        self
    }
}

/// Query and header parameters of [`TokenUsage::retrieve_organization_sapience_ai_usage_summary`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions {
    /// Start of the window, RFC 3339.
    pub from: chrono::DateTime<chrono::Utc>,
    /// End of the window (exclusive), RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 400 days) and echoed by the answer.
    pub to: chrono::DateTime<chrono::Utc>,
    /// Comma-separated model names, matched exactly.
    pub models: Option<String>,
    /// With `principal_id`: restrict to one principal.
    pub principal_type: Option<AiUsagePrincipalType>,
    /// The `principal_id` query parameter.
    pub principal_id: Option<String>,
    /// Also answer for the window of the same length ending at `from`.
    pub compare: Option<bool>,
}

impl TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(
        from: impl Into<chrono::DateTime<chrono::Utc>>,
        to: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        Self {
            from: from.into(),
            to: to.into(),
            models: None,
            principal_type: None,
            principal_id: None,
            compare: None,
        }
    }

    /// Sets the `models` query parameter.
    #[must_use]
    pub fn models(mut self, models: impl Into<String>) -> Self {
        self.models = Some(models.into());
        self
    }

    /// Sets the `models` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_models(mut self, models: Option<String>) -> Self {
        self.models = models;
        self
    }

    /// Sets the `principal_type` query parameter.
    #[must_use]
    pub fn principal_type(mut self, principal_type: impl Into<AiUsagePrincipalType>) -> Self {
        self.principal_type = Some(principal_type.into());
        self
    }

    /// Sets the `principal_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_principal_type(mut self, principal_type: Option<AiUsagePrincipalType>) -> Self {
        self.principal_type = principal_type;
        self
    }

    /// Sets the `principal_id` query parameter.
    #[must_use]
    pub fn principal_id(mut self, principal_id: impl Into<String>) -> Self {
        self.principal_id = Some(principal_id.into());
        self
    }

    /// Sets the `principal_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_principal_id(mut self, principal_id: Option<String>) -> Self {
        self.principal_id = principal_id;
        self
    }

    /// Sets the `compare` query parameter.
    #[must_use]
    pub fn compare(mut self, compare: impl Into<bool>) -> Self {
        self.compare = Some(compare.into());
        self
    }

    /// Sets the `compare` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_compare(mut self, compare: Option<bool>) -> Self {
        self.compare = compare;
        self
    }
}

/// Query and header parameters of [`TokenUsage::list_organization_sapience_ai_usage_timeseries`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions {
    /// Start of the window, RFC 3339.
    pub from: chrono::DateTime<chrono::Utc>,
    /// End of the window (exclusive), RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 400 days) and echoed by the answer.
    pub to: chrono::DateTime<chrono::Utc>,
    /// Comma-separated model names, matched exactly.
    pub models: Option<String>,
    /// With `principal_id`: restrict to one principal.
    pub principal_type: Option<AiUsagePrincipalType>,
    /// The `principal_id` query parameter.
    pub principal_id: Option<String>,
    /// The `group_by` query parameter.
    pub group_by: OrgAiUsageGroupBy,
    /// Series kept before the rest is summed into `__other__`: 1 to 20,
    /// default 8.
    pub limit: Option<i32>,
}

impl TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(
        from: impl Into<chrono::DateTime<chrono::Utc>>,
        to: impl Into<chrono::DateTime<chrono::Utc>>,
        group_by: impl Into<OrgAiUsageGroupBy>,
    ) -> Self {
        Self {
            from: from.into(),
            to: to.into(),
            models: None,
            principal_type: None,
            principal_id: None,
            group_by: group_by.into(),
            limit: None,
        }
    }

    /// Sets the `models` query parameter.
    #[must_use]
    pub fn models(mut self, models: impl Into<String>) -> Self {
        self.models = Some(models.into());
        self
    }

    /// Sets the `models` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_models(mut self, models: Option<String>) -> Self {
        self.models = models;
        self
    }

    /// Sets the `principal_type` query parameter.
    #[must_use]
    pub fn principal_type(mut self, principal_type: impl Into<AiUsagePrincipalType>) -> Self {
        self.principal_type = Some(principal_type.into());
        self
    }

    /// Sets the `principal_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_principal_type(mut self, principal_type: Option<AiUsagePrincipalType>) -> Self {
        self.principal_type = principal_type;
        self
    }

    /// Sets the `principal_id` query parameter.
    #[must_use]
    pub fn principal_id(mut self, principal_id: impl Into<String>) -> Self {
        self.principal_id = Some(principal_id.into());
        self
    }

    /// Sets the `principal_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_principal_id(mut self, principal_id: Option<String>) -> Self {
        self.principal_id = principal_id;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i32>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i32>) -> Self {
        self.limit = limit;
        self
    }
}

/// Query and header parameters of [`TokenUsage::list_by_model`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TokenUsageListByModelOptions {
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

impl TokenUsageListByModelOptions {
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

/// Query and header parameters of [`TokenUsage::list_by_principal`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TokenUsageListByPrincipalOptions {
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

impl TokenUsageListByPrincipalOptions {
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

/// Query and header parameters of [`TokenUsage::retrieve_summary`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TokenUsageRetrieveSummaryOptions {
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

impl TokenUsageRetrieveSummaryOptions {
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

    /// The sites serving a shared model, with their certifications and whether
    /// they are the organization's own.
    ///
    /// The implicit local site is listed when the model runs in the cluster and a
    /// local site name is configured. Each site says whether its engines keep the
    /// organization's prompt cache apart from other organizations'
    /// (`cache_isolated`, read from the gateway; `null` when it cannot tell).
    ///
    /// `GET /api/v1/organizations/{organization_id}/inference/sites`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 500).
    pub fn list_organization_inference_sites(
        &self,
        organization_id: uuid::Uuid,
        options: TokenUsageListOrganizationInferenceSitesOptions,
    ) -> crate::api::Call<crate::models::ModelSitesResponse> {
        let TokenUsageListOrganizationInferenceSitesOptions { model } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/inference/sites",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_query_param("model", &model)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Tokens and requests of the organization per serving site and route reason.
    ///
    /// Read from the hourly rollup, so it lags by up to an hour and covers up to
    /// the last 400 days. Usage the gateway did not attribute to a site comes back
    /// as a row with neither `site` nor `route_reason`.
    ///
    /// `GET /api/v1/organizations/{organization_id}/inference/usage-by-site`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403).
    pub fn retrieve_organization_inference_usage_by_site(
        &self,
        organization_id: uuid::Uuid,
        options: TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions,
    ) -> crate::api::Call<crate::models::UsageBySiteResponse> {
        let TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions { from, to } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/inference/usage-by-site",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_query_param("from", &from)
        .with_query_param("to", &to)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The organization's AI usage over a window, one row per model or principal.
    ///
    /// Sorted by total tokens, at most 500 rows.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/ai-usage/breakdown`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 503).
    pub fn retrieve_organization_sapience_ai_usage_breakdown(
        &self,
        organization_id: uuid::Uuid,
        options: TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions,
    ) -> crate::api::Call<crate::models::AiUsageBreakdownResponse> {
        let TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions {
            from,
            to,
            models,
            principal_type,
            principal_id,
            group_by,
        } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/ai-usage/breakdown",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_query_param("from", &from)
        .with_query_param("to", &to)
        .with_optional_query_param("models", models)
        .with_optional_query_param("principal_type", principal_type)
        .with_optional_query_param("principal_id", principal_id)
        .with_query_param("group_by", &group_by)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Totals of the organization's AI usage over a window.
    ///
    /// Answered from the live metrics store when it holds the whole window, from the
    /// hourly rollup otherwise (`source`). On the rollup the error count and the
    /// latency figures are `null`. With `compare=true`, `previous` holds the same
    /// totals for the window of equal length that ends at `from`.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/ai-usage/summary`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 503).
    pub fn retrieve_organization_sapience_ai_usage_summary(
        &self,
        organization_id: uuid::Uuid,
        options: TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions,
    ) -> crate::api::Call<crate::models::AiUsageSummaryResponse> {
        let TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions {
            from,
            to,
            models,
            principal_type,
            principal_id,
            compare,
        } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/ai-usage/summary",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_query_param("from", &from)
        .with_query_param("to", &to)
        .with_optional_query_param("models", models)
        .with_optional_query_param("principal_type", principal_type)
        .with_optional_query_param("principal_id", principal_id)
        .with_optional_query_param("compare", compare)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The organization's AI usage over time, one series per model or principal.
    ///
    /// The `limit` largest series by total tokens are returned, the rest summed into
    /// one `__other__` series. Every series has a point for every step, ascending,
    /// zero-filled. A point's `ts` is the start of its step.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/ai-usage/timeseries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 503).
    pub fn list_organization_sapience_ai_usage_timeseries(
        &self,
        organization_id: uuid::Uuid,
        options: TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions,
    ) -> crate::api::Call<crate::models::AiUsageTimeseriesResponse> {
        let TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions {
            from,
            to,
            models,
            principal_type,
            principal_id,
            group_by,
            limit,
        } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/ai-usage/timeseries",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_query_param("from", &from)
        .with_query_param("to", &to)
        .with_optional_query_param("models", models)
        .with_optional_query_param("principal_type", principal_type)
        .with_optional_query_param("principal_id", principal_id)
        .with_query_param("group_by", &group_by)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Token totals broken down by model.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/token-usage/by-model`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403).
    pub fn list_by_model(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageListByModelOptions>>,
    ) -> crate::api::Call<Vec<crate::models::ModelUsage>> {
        let TokenUsageListByModelOptions {
            range,
            from,
            to,
            source,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/by-model",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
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
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403).
    pub fn list_by_principal(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageListByPrincipalOptions>>,
    ) -> crate::api::Call<Vec<crate::models::PrincipalUsage>> {
        let TokenUsageListByPrincipalOptions {
            range,
            from,
            to,
            source,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/by-principal",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("source", source)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Org-wide token totals for the window.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/token-usage/summary`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403).
    pub fn retrieve_summary(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TokenUsageRetrieveSummaryOptions>>,
    ) -> crate::api::Call<crate::models::UsageSummary> {
        let TokenUsageRetrieveSummaryOptions {
            range,
            from,
            to,
            source,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/token-usage/summary",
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
