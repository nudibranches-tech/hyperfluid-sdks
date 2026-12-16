// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil style versions API, from
/// [`YggdrasilStyle::versions`](crate::api::YggdrasilStyle::versions).
#[derive(Clone)]
pub struct YggdrasilStyleVersions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilStyleVersions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilStyleVersions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilStyleVersions {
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

    /// The published versions, newest first.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/versions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::StyleVersionSummary>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/versions",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One published version, with its values and its contrast report.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/versions/{version}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        version: i32,
    ) -> crate::api::Call<crate::models::StyleVersion> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/versions/{version}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("version", version, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a version nobody needs. A catalog admin only; never the latest version, nor one that was
    /// applied to a product.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/versions/{version}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        version: i32,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/versions/{version}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("version", version, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
