// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The harbors crd API, from
/// [`Harbors::crd`](crate::api::Harbors::crd).
#[derive(Clone)]
pub struct HarborsCrd {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for HarborsCrd {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("HarborsCrd")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl HarborsCrd {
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

    /// `POST /api/v1/organizations/{organization_id}/harbors/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_harbor_crd_request_body: crate::models::CreateHarborCrdRequestBody,
    ) -> crate::api::Call<crate::models::Harbor> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_harbor_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn delete(&self, organization_id: uuid::Uuid, harbor_slug: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("harbor_slug", harbor_slug)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
