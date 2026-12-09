// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil products releases API, from
/// [`YggdrasilProducts::releases`](crate::api::YggdrasilProducts::releases).
#[derive(Clone)]
pub struct YggdrasilProductsReleases {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilProductsReleases {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilProductsReleases")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilProductsReleases {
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

    /// The releases of a product, the newest first, each with its stage.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/releases`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ReleaseSummary>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/releases")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Cut a release of `main` up to a commit of it (default: its head): every applied Change not yet
    /// released, the Build of that commit (reused when one stands for it), its notes drafted from the
    /// Spec deltas. It supersedes a release not yet in Production, and lists the commits no Change
    /// carried. The job finishes it once its Build is green and tags the commit `<slug>/r<N>`.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/releases`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        create_release_request: crate::models::CreateReleaseRequest,
    ) -> crate::api::Call<crate::models::ReleaseView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/releases")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(create_release_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
