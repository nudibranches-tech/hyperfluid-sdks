// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`RedTeamRuns::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct RedTeamRunsListOptions {
    /// The `repository_id` query parameter.
    pub repository_id: Option<uuid::Uuid>,
    /// The `status` query parameter.
    pub status: Option<RedTeamRunState>,
    /// At most 200; default 50.
    pub limit: Option<i64>,
}

impl RedTeamRunsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            repository_id: None,
            status: None,
            limit: None,
        }
    }

    /// Sets the `repository_id` query parameter.
    #[must_use]
    pub fn repository_id(mut self, repository_id: impl Into<uuid::Uuid>) -> Self {
        self.repository_id = Some(repository_id.into());
        self
    }

    /// Sets the `repository_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_repository_id(mut self, repository_id: Option<uuid::Uuid>) -> Self {
        self.repository_id = repository_id;
        self
    }

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<RedTeamRunState>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `status` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_status(mut self, status: Option<RedTeamRunState>) -> Self {
        self.status = status;
        self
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
}

/// The red team runs API, from
/// [`RedTeam::runs`](crate::api::RedTeam::runs).
#[derive(Clone)]
pub struct RedTeamRuns {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RedTeamRuns {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RedTeamRuns")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RedTeamRuns {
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

    /// The coverage API, with the options of this one.
    #[must_use]
    pub fn coverage(&self) -> super::RedTeamRunsCoverage {
        super::RedTeamRunsCoverage::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The findings API, with the options of this one.
    #[must_use]
    pub fn findings(&self) -> super::RedTeamRunsFindings {
        super::RedTeamRunsFindings::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<RedTeamRunsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::RedTeamRunResponse>> {
        let RedTeamRunsListOptions {
            repository_id,
            status,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("repository_id", repository_id)
        .with_optional_query_param("status", status)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        start_red_team_run_request: crate::models::StartRedTeamRunRequest,
    ) -> crate::api::Call<crate::models::RedTeamRunResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(start_red_team_run_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RedTeamRunResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_styled_path_param("run_id", run_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn cancel(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RedTeamRunResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn retrieve_document(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
        kind: &str,
    ) -> crate::api::Call<crate::models::RedTeamDocumentResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_path_param("kind", kind)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn export_findings(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RedTeamFindingsExport> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn export_sarif(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<serde_json::Value> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_validation_errors(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RedTeamValidationErrorsResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
