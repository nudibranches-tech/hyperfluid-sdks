// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The shared models API, from the client's
/// [`shared_models`](crate::api::Hyperfluid::shared_models).
#[derive(Clone)]
pub struct SharedModels {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SharedModels {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SharedModels")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SharedModels {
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

    /// `GET /api/v1/shared-models`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(&self) -> crate::api::Call<Vec<crate::models::SharedModelResponse>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/shared-models")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/shared-models/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(&self, name: &str) -> crate::api::Call<crate::models::SharedModelResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/shared-models/{name}")
            .with_path_param("name", name)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
