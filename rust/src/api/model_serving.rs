// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The model serving API, from the client's
/// [`model_serving`](crate::api::Hyperfluid::model_serving).
#[derive(Clone)]
pub struct ModelServing {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ModelServing {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ModelServing")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ModelServing {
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

    /// `GET /api/v1/organizations/{organization_id}/model-servings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ModelServingResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/model-servings",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/model-servings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_model_serving_request: crate::models::CreateModelServingRequest,
    ) -> crate::api::Call<crate::models::ModelServingResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/model-servings",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_model_serving_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The three admission inputs, read once, for the console's deploy surface.
    ///
    /// Deliberately open with the entitlement OFF and the budget at 0 — an org
    /// that may not deploy still gets a 200 here describing exactly that, so the
    /// surface can explain itself instead of rendering a dead form. Nothing here
    /// leaks another tenant's data: it is this org's own grant plus the fleet
    /// aggregates the Resources tab already shows.
    ///
    /// `GET /api/v1/organizations/{organization_id}/model-servings/gpu-availability`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn retrieve_gpu_availability(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::GpuAvailabilityResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/model-servings/gpu-availability",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/model-servings/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::ModelServingResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/model-servings/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/model-servings/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(&self, organization_id: uuid::Uuid, name: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/model-servings/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/model-servings/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        patch_model_serving_request: crate::models::PatchModelServingRequest,
    ) -> crate::api::Call<crate::models::ModelServingResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/model-servings/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(patch_model_serving_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
