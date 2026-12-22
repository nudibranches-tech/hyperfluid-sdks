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

    /// How many batches, async requests and files the organization has: the totals of the three
    /// lists of the Deferred page.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/async-counts`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_sapience_async_counts(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::LlmAsyncCounts> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/async-counts",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// How long the organization keeps the content of its batches and async requests after they end:
    /// the value in force, where it comes from, and the bounds of a new value.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/async-retention`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_organization_sapience_async_retention(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::LlmAsyncRetentionView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/async-retention",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Set how long the organization keeps the content of its batches and async requests after they
    /// end. Requires `llm_async_job:set_retention`.
    ///
    /// Whole hours within the rule's bounds (1 to 720). Applies to jobs that end after the change: a
    /// job already ended keeps the date it was given. The change is recorded in the organization's
    /// audit log.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/sapience/async-retention`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn update_organization_sapience_async_retention(
        &self,
        organization_id: uuid::Uuid,
        set_llm_async_retention_body: crate::models::SetLlmAsyncRetentionBody,
    ) -> crate::api::Call<crate::models::LlmAsyncRetentionView> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/sapience/async-retention",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(set_llm_async_retention_body)
        .with_options(&self.options)
        .json(&self.cfg)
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
