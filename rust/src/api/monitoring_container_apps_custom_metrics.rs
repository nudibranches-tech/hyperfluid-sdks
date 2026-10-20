// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`MonitoringContainerAppsCustomMetrics::list_names`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringContainerAppsCustomMetricsListNamesOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringContainerAppsCustomMetricsListNamesOptions {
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

/// The monitoring container apps custom metrics API, from
/// [`MonitoringContainerApps::custom_metrics`](crate::api::MonitoringContainerApps::custom_metrics).
#[derive(Clone)]
pub struct MonitoringContainerAppsCustomMetrics {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for MonitoringContainerAppsCustomMetrics {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("MonitoringContainerAppsCustomMetrics")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl MonitoringContainerAppsCustomMetrics {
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

    /// List the metric names a container app exposes.
    ///
    /// Names come from the app's own `spec.metrics` endpoint, as collected by the
    /// `tenant-apps` scrape job. Empty when the app declares no metrics endpoint or
    /// has not been scraped in the window.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/names`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_names(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        options: impl Into<Option<MonitoringContainerAppsCustomMetricsListNamesOptions>>,
    ) -> crate::api::Call<crate::models::CustomMetricNamesResponse> {
        let MonitoringContainerAppsCustomMetricsListNamesOptions { range } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/names")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("app_id", &app_id, "simple", false)
            .with_optional_query_param("range", range)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Run a PromQL query over a container app's own custom metrics.
    ///
    /// This is the one place a caller-written PromQL expression reaches the metrics
    /// store (ADR-0051). It cannot read anything but this app's series: the store
    /// applies `{job="tenant-apps",namespace=…,container_app=…}` to every selector
    /// of the query. Malformed PromQL is a 400 carrying the store's message.
    ///
    /// `POST /api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/query`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404).
    pub fn query(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        custom_metrics_query_request: crate::models::CustomMetricsQueryRequest,
    ) -> crate::api::Call<crate::models::CustomMetricsQueryResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/query")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("app_id", &app_id, "simple", false)
            .with_body_param(custom_metrics_query_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
