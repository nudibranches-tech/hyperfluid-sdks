// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil products style API, from
/// [`YggdrasilProducts::style`](crate::api::YggdrasilProducts::style).
#[derive(Clone)]
pub struct YggdrasilProductsStyle {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilProductsStyle {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilProductsStyle")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilProductsStyle {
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

    /// Where a product stands against the catalog Style: the version on its `main` (byte for byte),
    /// whether `theme.css` was edited by hand, the newest version, its design system and the open Apply
    /// Change.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/style`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ProductStyle> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/style")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Apply a published version of the catalog Style to a product: one Change that writes
    /// `web/app/static/ui/theme.css` (and moves a product on Yggdrasil UI 1.0 to 1.1), with its Build
    /// queued. A person only, with no model needed. 201 for a new Change, 200 for the open one of that
    /// version.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/style/apply`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn apply(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        apply_style: crate::models::ApplyStyle,
    ) -> crate::api::Call<crate::models::StyleApplied> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/style/apply")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(apply_style)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
