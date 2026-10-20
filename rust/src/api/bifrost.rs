// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The bifrost API, from the client's
/// [`bifrost`](crate::api::Hyperfluid::bifrost).
#[derive(Clone)]
pub struct Bifrost {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Bifrost {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Bifrost")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Bifrost {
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

    /// Handler to get the current Bifrost feature configuration
    ///
    /// `GET /api/v1/bifrost/features`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_features(&self) -> crate::api::Call<crate::models::BifrostFeatureStatusResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/bifrost/features")
            .with_security(&[])
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL).
    ///
    /// `GET /api/v1/bifrost/info`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_info(&self) -> crate::api::Call<crate::models::BifrostInfoResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/bifrost/info")
            .with_security(&[])
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
