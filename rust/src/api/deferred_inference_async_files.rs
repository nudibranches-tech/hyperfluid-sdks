// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DeferredInferenceAsyncFiles::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DeferredInferenceAsyncFilesListOptions {
    /// The `purpose` query parameter.
    pub purpose: Option<LlmAsyncFilePurpose>,
    /// `id` of the last file of the previous page.
    pub after: Option<uuid::Uuid>,
    /// Page size, 1 to 100, default 20.
    pub limit: Option<i32>,
}

impl DeferredInferenceAsyncFilesListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            purpose: None,
            after: None,
            limit: None,
        }
    }

    /// Sets the `purpose` query parameter.
    #[must_use]
    pub fn purpose(mut self, purpose: impl Into<LlmAsyncFilePurpose>) -> Self {
        self.purpose = Some(purpose.into());
        self
    }

    /// Sets the `purpose` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_purpose(mut self, purpose: Option<LlmAsyncFilePurpose>) -> Self {
        self.purpose = purpose;
        self
    }

    /// Sets the `after` query parameter.
    #[must_use]
    pub fn after(mut self, after: impl Into<uuid::Uuid>) -> Self {
        self.after = Some(after.into());
        self
    }

    /// Sets the `after` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_after(mut self, after: Option<uuid::Uuid>) -> Self {
        self.after = after;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i32>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i32>) -> Self {
        self.limit = limit;
        self
    }
}

/// The deferred inference async files API, from
/// [`DeferredInference::async_files`](crate::api::DeferredInference::async_files).
#[derive(Clone)]
pub struct DeferredInferenceAsyncFiles {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DeferredInferenceAsyncFiles {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DeferredInferenceAsyncFiles")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DeferredInferenceAsyncFiles {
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

    /// Files of the organization: batch inputs, and the outputs and error files of finished batches.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/async-files`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<DeferredInferenceAsyncFilesListOptions>>,
    ) -> crate::api::Call<crate::models::LlmAsyncFileList> {
        let DeferredInferenceAsyncFilesListOptions {
            purpose,
            after,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/async-files",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("purpose", purpose)
        .with_optional_query_param("after", after)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One file's metadata. Its content is downloaded through the public `/v1/files` API.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/async-files/{file_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        file_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::LlmAsyncFileView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/async-files/{file_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("file_id", file_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
