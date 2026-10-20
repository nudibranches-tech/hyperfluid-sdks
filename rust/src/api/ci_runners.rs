// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The ci runners API, from the client's
/// [`ci_runners`](crate::api::Hyperfluid::ci_runners).
#[derive(Clone)]
pub struct CiRunners {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CiRunners {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CiRunners")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CiRunners {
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

    /// `GET /api/v1/ci/runner-flavors`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_runner_flavors(
        &self,
    ) -> crate::api::Call<crate::models::RunnerFlavorCatalogResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/ci/runner-flavors")
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
