// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`NextflowRuns::list_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct NextflowRunsListLogsOptions {
    /// Number of tail lines to start from (default: 200).
    pub tail_lines: Option<i64>,
}

impl NextflowRunsListLogsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { tail_lines: None }
    }

    /// Sets the `tail_lines` query parameter.
    #[must_use]
    pub fn tail_lines(mut self, tail_lines: impl Into<i64>) -> Self {
        self.tail_lines = Some(tail_lines.into());
        self
    }

    /// Sets the `tail_lines` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tail_lines(mut self, tail_lines: Option<i64>) -> Self {
        self.tail_lines = tail_lines;
        self
    }
}

/// The nextflow runs API, from
/// [`Nextflow::runs`](crate::api::Nextflow::runs).
#[derive(Clone)]
pub struct NextflowRuns {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for NextflowRuns {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("NextflowRuns")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl NextflowRuns {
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

    /// The tasks API, with the options of this one.
    #[must_use]
    pub fn tasks(&self) -> super::NextflowRunsTasks {
        super::NextflowRunsTasks::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::NextflowRunResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        launch_nextflow_run_request_body: crate::models::LaunchNextflowRunRequestBody,
    ) -> crate::api::Call<crate::models::NextflowRunResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_body_param(launch_nextflow_run_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::NextflowRunDetailResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_styled_path_param("run_id", &run_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_styled_path_param("run_id", &run_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn cancel(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_styled_path_param("run_id", &run_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs`, as an event stream.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn list_logs(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        run_id: uuid::Uuid,
        options: impl Into<Option<NextflowRunsListLogsOptions>>,
    ) -> crate::api::Call<crate::api::EventStream> {
        let NextflowRunsListLogsOptions { tail_lines } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_styled_path_param("run_id", &run_id, "simple", false)
        .with_optional_query_param("tail_lines", tail_lines)
        .with_options(&self.options)
        .events(&self.cfg)
    }
}
