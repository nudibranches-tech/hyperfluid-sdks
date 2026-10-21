// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsEgressFlows::list_dev_workstation_egress_flows`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions {
    /// Lookback window in seconds. Default 900 (15 min), clamped to
    /// [`MAX_SINCE_SECS`].
    pub since_secs: Option<i64>,
    /// `all` (default) | `forwarded` | `dropped`. Any other value is a 400.
    pub verdict: Option<String>,
}

impl DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            since_secs: None,
            verdict: None,
        }
    }

    /// Sets the `since_secs` query parameter.
    #[must_use]
    pub fn since_secs(mut self, since_secs: impl Into<i64>) -> Self {
        self.since_secs = Some(since_secs.into());
        self
    }

    /// Sets the `since_secs` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_since_secs(mut self, since_secs: Option<i64>) -> Self {
        self.since_secs = since_secs;
        self
    }

    /// Sets the `verdict` query parameter.
    #[must_use]
    pub fn verdict(mut self, verdict: impl Into<String>) -> Self {
        self.verdict = Some(verdict.into());
        self
    }

    /// Sets the `verdict` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_verdict(mut self, verdict: Option<String>) -> Self {
        self.verdict = verdict;
        self
    }
}

/// The dev workstations egress flows API, from the client's
/// [`dev_workstations_egress_flows`](crate::api::Hyperfluid::dev_workstations_egress_flows).
#[derive(Clone)]
pub struct DevWorkstationsEgressFlows {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsEgressFlows {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsEgressFlows")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsEgressFlows {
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

    /// `GET /api/dev/workstations/{id}/egress/flows`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn list_dev_workstation_egress_flows(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions>>,
    ) -> crate::api::Call<crate::models::DevWorkstationEgressFlowsResponse> {
        let DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions {
            since_secs,
            verdict,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/egress/flows")
            .with_styled_path_param("id", &id, "simple", false)
            .with_optional_query_param("since_secs", since_secs)
            .with_optional_query_param("verdict", verdict)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
