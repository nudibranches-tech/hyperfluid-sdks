// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil runs API, from
/// [`Yggdrasil::runs`](crate::api::Yggdrasil::runs).
#[derive(Clone)]
pub struct YggdrasilRuns {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilRuns {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilRuns")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilRuns {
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

    /// Try again, with a note if need be: the note becomes a review note of a Plan revision and the
    /// last paragraph of the prompt.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/retry`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn retry(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
        retry_request: crate::models::RetryRequest,
    ) -> crate::api::Call<crate::models::RunView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/retry")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_body_param(retry_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Stop a run: the agent's turn is aborted and its Tasks go back to do.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/stop`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn stop(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RunView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/stop")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Where the time and the tokens of a run went: each change of its status or stage with its time,
    /// the Build of the commit it pushed and the moment its Preview was up, and the usage split into
    /// fresh input, prompt cache read, prompt cache write and output, with the cost. The steps of the
    /// Builder, with their duration, are the parts of the run's transcript.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/timeline`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_timeline(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RunTimelineView> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/timeline")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// What the Builder did in a run, as kept (UX revision 9.9 F3): its messages, the commands it ran
    /// with their output, the files it edited with their diff. Kept every 10 seconds while the run works and
    /// at its end, so it reads after the workstation is gone. Empty, with no `kept_at`, while nothing
    /// was kept. Answers with an `ETag`; a matching `If-None-Match` gets a 304.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/transcript`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_transcript(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RunTranscriptView> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/transcript")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
