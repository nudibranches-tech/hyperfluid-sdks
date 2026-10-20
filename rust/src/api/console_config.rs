// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The console config API, from the client's
/// [`console_config`](crate::api::Hyperfluid::console_config).
#[derive(Clone)]
pub struct ConsoleConfig {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ConsoleConfig {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ConsoleConfig")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ConsoleConfig {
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

    /// `GET /api/v1/config`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn retrieve_config(&self) -> crate::api::Call<crate::models::GetConsoleConfigResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/config")
            .with_security(&[])
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
