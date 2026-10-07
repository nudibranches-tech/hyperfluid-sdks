// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The sapience resources API, from the client's
/// [`sapience_resources`](crate::api::Hyperfluid::sapience_resources).
#[derive(Clone)]
pub struct SapienceResources {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SapienceResources {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SapienceResources")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SapienceResources {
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

    /// `GET /api/v1/organizations/{organization_id}/sapience/gpu-resources`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404, 500).
    pub fn list_organization_sapience_gpu_resources(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::GpuResourcesResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/gpu-resources",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
