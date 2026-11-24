// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The red team runs coverage API, from
/// [`RedTeamRuns::coverage`](crate::api::RedTeamRuns::coverage).
#[derive(Clone)]
pub struct RedTeamRunsCoverage {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RedTeamRunsCoverage {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RedTeamRunsCoverage")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RedTeamRunsCoverage {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::RedTeamCoverageUnitResponse>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_summary(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RedTeamCoverageSummaryResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
