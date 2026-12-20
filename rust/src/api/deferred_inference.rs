// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The deferred inference API, from the client's
/// [`deferred_inference`](crate::api::Hyperfluid::deferred_inference).
#[derive(Clone)]
pub struct DeferredInference {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DeferredInference {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DeferredInference")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DeferredInference {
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

    /// The async files API, with the options of this one.
    #[must_use]
    pub fn async_files(&self) -> super::DeferredInferenceAsyncFiles {
        super::DeferredInferenceAsyncFiles::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The async jobs API, with the options of this one.
    #[must_use]
    pub fn async_jobs(&self) -> super::DeferredInferenceAsyncJobs {
        super::DeferredInferenceAsyncJobs::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// Stored bytes and queued items of the organization against the platform's limits.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/async-usage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_organization_sapience_async_usage(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::LlmAsyncUsageView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/async-usage",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
