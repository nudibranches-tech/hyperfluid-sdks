// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Nextflow::list_run_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct NextflowListRunLogsOptions {
    /// Number of tail lines to start from (default: 200).
    pub tail_lines: Option<i64>,
}

impl NextflowListRunLogsOptions {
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
}

/// Query and header parameters of [`Nextflow::list_run_task_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct NextflowListRunTaskLogsOptions {
    /// Number of tail lines to start from (default: 200).
    pub tail_lines: Option<i64>,
}

impl NextflowListRunTaskLogsOptions {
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
}

/// The nextflow API, from the client's
/// [`nextflow`](crate::api::Hyperfluid::nextflow).
#[derive(Clone)]
pub struct Nextflow {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Nextflow {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Nextflow")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Nextflow {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::NextflowResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_nextflow_crd_request_body: crate::models::CreateNextflowCrdRequestBody,
    ) -> crate::api::Call<crate::models::NextflowResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(create_nextflow_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_defaults(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::NextflowDefaultsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::NextflowResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::NextflowCrdResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn update_crd(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        patch_nextflow_crd_request_body: crate::models::PatchNextflowCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
        .with_body_param(patch_nextflow_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_runs(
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
    pub fn create_run(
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
    pub fn retrieve_run(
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
    pub fn delete_run(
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
    pub fn cancel_run(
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
    pub fn list_run_logs(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        run_id: uuid::Uuid,
        options: impl Into<Option<NextflowListRunLogsOptions>>,
    ) -> crate::api::Call<crate::api::EventStream> {
        let NextflowListRunLogsOptions { tail_lines } = options.into().unwrap_or_default();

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

    /// `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_run_tasks(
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
    pub fn list_run_task_logs(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        run_id: uuid::Uuid,
        pod_name: &str,
        options: impl Into<Option<NextflowListRunTaskLogsOptions>>,
    ) -> crate::api::Call<crate::api::EventStream> {
        let NextflowListRunTaskLogsOptions { tail_lines } = options.into().unwrap_or_default();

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
