// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`NextflowRunsTasks::list_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct NextflowRunsTasksListLogsOptions {
    /// Number of tail lines to start from (default: 200).
    pub tail_lines: Option<i64>,
}

impl NextflowRunsTasksListLogsOptions {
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

/// The nextflow runs tasks API, from
/// [`NextflowRuns::tasks`](crate::api::NextflowRuns::tasks).
#[derive(Clone)]
pub struct NextflowRunsTasks {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for NextflowRunsTasks {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("NextflowRunsTasks")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl NextflowRunsTasks {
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

    /// `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::NextflowRunTaskResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_styled_path_param("run_id", &run_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs`, as an event stream.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn list_logs(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        run_id: uuid::Uuid,
        pod_name: &str,
        options: impl Into<Option<NextflowRunsTasksListLogsOptions>>,
    ) -> crate::api::Call<crate::api::EventStream> {
        let NextflowRunsTasksListLogsOptions { tail_lines } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
            .with_styled_path_param("run_id", &run_id, "simple", false)
            .with_path_param("pod_name", pod_name)
            .with_optional_query_param("tail_lines", tail_lines)
            .with_options(&self.options)
        .events(&self.cfg)
    }
}
