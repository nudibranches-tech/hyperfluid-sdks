// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The git hub runners API, from the client's
/// [`git_hub_runners`](crate::api::Hyperfluid::git_hub_runners).
#[derive(Clone)]
pub struct GitHubRunners {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for GitHubRunners {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("GitHubRunners")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl GitHubRunners {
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

    /// List the org's `GithubConnection`s (metadata only, never credentials).
    ///
    /// `GET /api/v1/organizations/{organization_id}/github-connections`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_organization_github_connections(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::GithubConnectionResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/github-connections",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a `GithubConnection`: an org-scoped user-secret holding the GitHub
    /// credential (PAT or App key). Write-only — no read endpoint ever returns it.
    ///
    /// The credential is checked against GitHub before it is stored. When GitHub refuses it,
    /// the 400 carries GitHub's own message ("Bad credentials", "Integration not found", …).
    ///
    /// `POST /api/v1/organizations/{organization_id}/github-connections`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500, 502).
    pub fn create_organization_github_connection(
        &self,
        organization_id: uuid::Uuid,
        create_github_connection_request: crate::models::CreateGithubConnectionRequest,
    ) -> crate::api::Call<crate::models::GithubConnectionResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/github-connections",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_github_connection_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Update a `GithubConnection` in place: rotate the stored credential, and
    /// optionally move the connection to a different GitHub host.
    ///
    /// The credential is always required, because the stored one is never returned. It is
    /// checked against GitHub before anything is overwritten, so a refused credential changes
    /// nothing.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/github-connections/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500, 502).
    pub fn update_organization_github_connection(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        update_github_connection_request: crate::models::UpdateGithubConnectionRequest,
    ) -> crate::api::Call<crate::models::GithubConnectionResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/github-connections/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(update_github_connection_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a `GithubConnection` by name.
    ///
    /// Answers 409 while a pool still references the connection: delete its pools first.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/github-connections/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn delete_organization_github_connection(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/github-connections/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// List every org/user a stored connection can register a runner pool on.
    ///
    /// Each target carries the organization login (the value `scope` needs) and, for a GitHub
    /// App, the installation id.
    ///
    /// `GET /api/v1/organizations/{organization_id}/github-connections/{name}/targets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500, 502).
    pub fn list_organization_github_connection_targets(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<Vec<crate::models::GithubConnectionTarget>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/github-connections/{name}/targets",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// List the environment's GitHub runner pools.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::GithubRunnerResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a GitHub runner pool in the environment. 409 if a pool with that name
    /// already exists.
    ///
    /// The GitHub connection it names must exist.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_github_runner_request: crate::models::CreateGithubRunnerRequest,
    ) -> crate::api::Call<crate::models::GithubRunnerResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_github_runner_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get a GitHub runner pool and its status by name.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::GithubRunnerResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a GitHub runner pool by name.
    ///
    /// Idempotent: 204 even when already absent.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Edit a `GithubRunner` pool in place.
    ///
    /// The pool stays registered with GitHub: its `runs-on:` target and its running jobs are
    /// kept.
    ///
    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        update_github_runner_request: crate::models::UpdateGithubRunnerRequest,
    ) -> crate::api::Call<crate::models::GithubRunnerResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(update_github_runner_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
