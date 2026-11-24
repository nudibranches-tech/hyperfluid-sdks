// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ContainerAppsCrd::delete`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ContainerAppsCrdDeleteOptions {
    /// Delete the app without taking the final restore point of its volumes (ADR-0063 D9).
    /// The volumes are lost with the app. Audited. Defaults to `false`.
    pub skip_final_backup: Option<bool>,
}

impl ContainerAppsCrdDeleteOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            skip_final_backup: None,
        }
    }

    /// Sets the `skip_final_backup` query parameter.
    #[must_use]
    pub fn skip_final_backup(mut self, skip_final_backup: impl Into<bool>) -> Self {
        self.skip_final_backup = Some(skip_final_backup.into());
        self
    }

    /// Sets the `skip_final_backup` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_skip_final_backup(mut self, skip_final_backup: Option<bool>) -> Self {
        self.skip_final_backup = skip_final_backup;
        self
    }
}

/// The container apps crd API, from
/// [`ContainerApps::crd`](crate::api::ContainerApps::crd).
#[derive(Clone)]
pub struct ContainerAppsCrd {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ContainerAppsCrd {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ContainerAppsCrd")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ContainerAppsCrd {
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

    /// `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ContainerAppCrdSpecResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("app_id", app_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        options: impl Into<Option<ContainerAppsCrdDeleteOptions>>,
    ) -> crate::api::Call<()> {
        let ContainerAppsCrdDeleteOptions { skip_final_backup } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("app_id", app_id, "simple", false)
        .with_optional_query_param("skip_final_backup", skip_final_backup)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        patch_container_app_crd_request_body: crate::models::PatchContainerAppCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("app_id", app_id, "simple", false)
        .with_body_param(patch_container_app_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn restart(&self, organization_id: uuid::Uuid, app_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("app_id", app_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 429, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_container_app_crd_request_body: crate::models::CreateContainerAppCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_container_app_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
