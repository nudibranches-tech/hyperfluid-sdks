// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`YggdrasilProductsDesign::retrieve`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct YggdrasilProductsDesignRetrieveOptions {
    /// A recorded Spec version of `main`.
    pub version: Option<i32>,
    /// A release; wins over `version`. Neither: the release in Production, else on Staging, else
    /// the head of `main`.
    pub release: Option<uuid::Uuid>,
}

impl YggdrasilProductsDesignRetrieveOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            version: None,
            release: None,
        }
    }

    /// Sets the `version` query parameter.
    #[must_use]
    pub fn version(mut self, version: impl Into<i32>) -> Self {
        self.version = Some(version.into());
        self
    }

    /// Sets the `version` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_version(mut self, version: Option<i32>) -> Self {
        self.version = version;
        self
    }

    /// Sets the `release` query parameter.
    #[must_use]
    pub fn release(mut self, release: impl Into<uuid::Uuid>) -> Self {
        self.release = Some(release.into());
        self
    }

    /// Sets the `release` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_release(mut self, release: Option<uuid::Uuid>) -> Self {
        self.release = release;
        self
    }
}

/// The yggdrasil products design API, from
/// [`YggdrasilProducts::design`](crate::api::YggdrasilProducts::design).
#[derive(Clone)]
pub struct YggdrasilProductsDesign {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilProductsDesign {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilProductsDesign")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilProductsDesign {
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

    /// The Screens of a product at a release or a Spec version: each state with its renders from the
    /// Build of that commit, its test and its findings; the components seen; the design system and the
    /// template; the checks. Renders are linked, never generated on read.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/design`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        options: impl Into<Option<YggdrasilProductsDesignRetrieveOptions>>,
    ) -> crate::api::Call<crate::models::DesignView> {
        let YggdrasilProductsDesignRetrieveOptions { version, release } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/design")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_optional_query_param("version", version)
            .with_optional_query_param("release", release)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// "Preview upgrade": a draft chore Change with one Task that upgrades the design system (or the
    /// template) to the version the platform offers, run by the Builder.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/design/upgrade`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn upgrade(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        design_upgrade_request: crate::models::DesignUpgradeRequest,
    ) -> crate::api::Call<crate::models::DesignUpgrade> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/design/upgrade")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(design_upgrade_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
