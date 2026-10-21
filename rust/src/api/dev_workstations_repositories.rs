// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations repositories API, from the client's
/// [`dev_workstations_repositories`](crate::api::Hyperfluid::dev_workstations_repositories).
#[derive(Clone)]
pub struct DevWorkstationsRepositories {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsRepositories {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsRepositories")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsRepositories {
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

    /// `GET /api/dev/workstations/{id}/repositories`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_dev_workstation_repositories(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::WorkstationRepositoryResponse>> {
        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/repositories")
            .with_styled_path_param("id", &id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/repositories`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create_dev_workstation_repository(
        &self,
        id: uuid::Uuid,
        workstation_repository_input: crate::models::WorkstationRepositoryInput,
    ) -> crate::api::Call<crate::models::AddWorkstationRepositoryResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/repositories",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_body_param(workstation_repository_input)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/dev/workstations/{id}/repositories/{repo_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_dev_workstation_repository(
        &self,
        id: uuid::Uuid,
        repo_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/dev/workstations/{id}/repositories/{repo_id}",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_styled_path_param("repo_id", &repo_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
