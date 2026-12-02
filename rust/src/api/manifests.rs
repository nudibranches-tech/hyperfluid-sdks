// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Manifests::apply`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ManifestsApplyOptions {
    /// Plan and validate, create nothing.
    pub dry_run: Option<bool>,
}

impl ManifestsApplyOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { dry_run: None }
    }

    /// Sets the `dry_run` query parameter.
    #[must_use]
    pub fn dry_run(mut self, dry_run: impl Into<bool>) -> Self {
        self.dry_run = Some(dry_run.into());
        self
    }

    /// Sets the `dry_run` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_dry_run(mut self, dry_run: Option<bool>) -> Self {
        self.dry_run = dry_run;
        self
    }
}

/// The manifests API, from the client's
/// [`manifests`](crate::api::Hyperfluid::manifests).
#[derive(Clone)]
pub struct Manifests {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Manifests {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Manifests")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Manifests {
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

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 413, 500).
    pub fn apply(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        apply_manifests_request: crate::models::ApplyManifestsRequest,
        options: impl Into<Option<ManifestsApplyOptions>>,
    ) -> crate::api::Call<crate::models::ApplyManifestsResponse> {
        let ManifestsApplyOptions { dry_run } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("dry_run", dry_run)
        .with_body_param(apply_manifests_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
