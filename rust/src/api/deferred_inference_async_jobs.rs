// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DeferredInferenceAsyncJobs::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DeferredInferenceAsyncJobsListOptions {
    /// Only jobs in this state.
    pub state: Option<LlmAsyncJobState>,
    /// Only batches, or only async requests.
    pub kind: Option<LlmAsyncJobKind>,
    /// `id` of the last job of the previous page.
    pub after: Option<uuid::Uuid>,
    /// Page size, 1 to 100, default 20.
    pub limit: Option<i32>,
}

impl DeferredInferenceAsyncJobsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            state: None,
            kind: None,
            after: None,
            limit: None,
        }
    }

    /// Sets the `state` query parameter.
    #[must_use]
    pub fn state(mut self, state: impl Into<LlmAsyncJobState>) -> Self {
        self.state = Some(state.into());
        self
    }

    /// Sets the `state` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_state(mut self, state: Option<LlmAsyncJobState>) -> Self {
        self.state = state;
        self
    }

    /// Sets the `kind` query parameter.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<LlmAsyncJobKind>) -> Self {
        self.kind = Some(kind.into());
        self
    }

    /// Sets the `kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_kind(mut self, kind: Option<LlmAsyncJobKind>) -> Self {
        self.kind = kind;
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

/// The deferred inference async jobs API, from
/// [`DeferredInference::async_jobs`](crate::api::DeferredInference::async_jobs).
#[derive(Clone)]
pub struct DeferredInferenceAsyncJobs {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DeferredInferenceAsyncJobs {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DeferredInferenceAsyncJobs")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DeferredInferenceAsyncJobs {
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

    /// Batches and async requests of the organization, newest first.
    ///
    /// Metadata only. `kind` separates batches from async requests; `state` narrows to one state.
    /// Pass the last `id` as `after` for the next page.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/async-jobs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<DeferredInferenceAsyncJobsListOptions>>,
    ) -> crate::api::Call<crate::models::LlmAsyncJobList> {
        let DeferredInferenceAsyncJobsListOptions {
            state,
            kind,
            after,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/async-jobs",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("state", state)
        .with_optional_query_param("kind", kind)
        .with_optional_query_param("after", after)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One batch or async request: progress counters, tokens, errors of a rejected batch and the
    /// ids of its files.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/async-jobs/{job_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        job_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::LlmAsyncJobView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/async-jobs/{job_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("job_id", job_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Ask a batch or an async request to stop. Requires `llm_async_job:cancel`.
    ///
    /// Items not started are cancelled; items already running finish and are kept. Asking again, or
    /// asking for a job that already stopped, answers the job as it is.
    ///
    /// `POST /api/v1/organizations/{organization_id}/sapience/async-jobs/{job_id}/cancel`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn cancel(
        &self,
        organization_id: uuid::Uuid,
        job_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::LlmAsyncJobView> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/sapience/async-jobs/{job_id}/cancel",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("job_id", job_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
