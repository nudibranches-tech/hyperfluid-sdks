// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`RedTeamRunsFindings::retrieve_handoff_prompt`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct RedTeamRunsFindingsRetrieveHandoffPromptOptions {
    /// The caller's own workstation, which must clone the audited repository.
    pub workstation_id: uuid::Uuid,
}

impl RedTeamRunsFindingsRetrieveHandoffPromptOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(workstation_id: impl Into<uuid::Uuid>) -> Self {
        Self {
            workstation_id: workstation_id.into(),
        }
    }
}

/// The red team runs findings API, from
/// [`RedTeamRuns::findings`](crate::api::RedTeamRuns::findings).
#[derive(Clone)]
pub struct RedTeamRunsFindings {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RedTeamRunsFindings {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RedTeamRunsFindings")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RedTeamRunsFindings {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::RedTeamFindingResponse>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn retrieve_code_handoff(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
        finding_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RedTeamCodeHandoffResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_styled_path_param("finding_id", finding_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn retrieve_handoff_prompt(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
        finding_id: uuid::Uuid,
        options: RedTeamRunsFindingsRetrieveHandoffPromptOptions,
    ) -> crate::api::Call<crate::models::RedTeamHandoffPromptResponse> {
        let RedTeamRunsFindingsRetrieveHandoffPromptOptions { workstation_id } = options;

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_styled_path_param("finding_id", finding_id, "simple", false)
            .with_query_param("workstation_id", &workstation_id)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
