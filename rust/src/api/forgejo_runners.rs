// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The forgejo runners API, from the client's
/// [`forgejo_runners`](crate::api::Hyperfluid::forgejo_runners).
#[derive(Clone)]
pub struct ForgejoRunners {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ForgejoRunners {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ForgejoRunners")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ForgejoRunners {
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

    /// List the environment's Forgejo runners.
    ///
    /// The runners of other environments are not listed.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ForgejoRunnerResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a runner for the environment's forge. 409 if a runner with that name
    /// already exists.
    ///
    /// The forge coordinates are resolved automatically from `harbor_id` —
    /// the caller never supplies `forge_namespace` or `forge_container_app`
    /// directly.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_forgejo_runner_request: crate::models::CreateForgejoRunnerRequest,
    ) -> crate::api::Call<crate::models::ForgejoRunnerResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_forgejo_runner_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get a Forgejo runner by name.
    ///
    /// Useful for polling status while the platform provisions the runner.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::ForgejoRunnerResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a Forgejo runner by name.
    ///
    /// Idempotent: returns 204 even when the runner does not exist.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Partially update a Forgejo runner.
    ///
    /// Only the fields present in the body are written. A sizing or label change restarts the
    /// runner; an egress change applies in place. Every newly attached egress list must exist
    /// in this environment.
    ///
    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        update_forgejo_runner_request: crate::models::UpdateForgejoRunnerRequest,
    ) -> crate::api::Call<crate::models::ForgejoRunnerResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(update_forgejo_runner_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
