// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The registry projects API, from the client's
/// [`registry_projects`](crate::api::Hyperfluid::registry_projects).
#[derive(Clone)]
pub struct RegistryProjects {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RegistryProjects {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RegistryProjects")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RegistryProjects {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_organization_harbor_registry_projects(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::RegistryProjectResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn create_organization_harbor_registry_project(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_registry_project_request_body: crate::models::CreateRegistryProjectRequestBody,
    ) -> crate::api::Call<crate::models::RegistryProjectResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(create_registry_project_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_organization_harbor_registry_project(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        project_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RegistryProjectResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_styled_path_param("project_id", &project_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_organization_harbor_registry_project(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        project_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_styled_path_param("project_id", &project_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
