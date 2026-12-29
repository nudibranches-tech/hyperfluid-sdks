// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ComputeDocks::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ComputeDocksListOptions {
    /// Keep only the resource with this exact slug (case-sensitive). Absent:
    /// no slug filter.
    pub slug: Option<String>,
}

impl ComputeDocksListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { slug: None }
    }

    /// Sets the `slug` query parameter.
    #[must_use]
    pub fn slug(mut self, slug: impl Into<String>) -> Self {
        self.slug = Some(slug.into());
        self
    }

    /// Sets the `slug` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_slug(mut self, slug: Option<String>) -> Self {
        self.slug = slug;
        self
    }
}

/// The compute docks API, from the client's
/// [`compute_docks`](crate::api::Hyperfluid::compute_docks).
#[derive(Clone)]
pub struct ComputeDocks {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ComputeDocks {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ComputeDocks")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ComputeDocks {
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

    /// `POST /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500).
    pub fn ssh_sign(
        &self,
        organization_id: uuid::Uuid,
        compute_dock_id: uuid::Uuid,
        sign_compute_dock_ssh_key_request: crate::models::SignComputeDockSshKeyRequest,
    ) -> crate::api::Call<crate::models::SignComputeDockSshKeyResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("compute_dock_id", compute_dock_id, "simple", false)
        .with_body_param(sign_compute_dock_ssh_key_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ComputeDockResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/compute-docks/{instance_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ComputeDockCrdSpecResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 422, 500).
    pub fn update_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        patch_compute_dock_crd_request_body: crate::models::PatchComputeDockCrdRequestBody,
    ) -> crate::api::Call<crate::models::PatchComputeDockCrdResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_body_param(patch_compute_dock_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<ComputeDocksListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::ComputeDockResponse>> {
        let ComputeDocksListOptions { slug } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("slug", slug)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_compute_dock_crd_request_body: crate::models::CreateComputeDockCrdRequestBody,
    ) -> crate::api::Call<crate::models::ComputeDockResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_compute_dock_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
