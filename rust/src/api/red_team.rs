// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The red team API, from the client's
/// [`red_team`](crate::api::Hyperfluid::red_team).
#[derive(Clone)]
pub struct RedTeam {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RedTeam {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RedTeam")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RedTeam {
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

    /// The findings API, with the options of this one.
    #[must_use]
    pub fn findings(&self) -> super::RedTeamFindings {
        super::RedTeamFindings::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The repositories API, with the options of this one.
    #[must_use]
    pub fn repositories(&self) -> super::RedTeamRepositories {
        super::RedTeamRepositories::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The runs API, with the options of this one.
    #[must_use]
    pub fn runs(&self) -> super::RedTeamRuns {
        super::RedTeamRuns::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The schedules API, with the options of this one.
    #[must_use]
    pub fn schedules(&self) -> super::RedTeamSchedules {
        super::RedTeamSchedules::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The settings API, with the options of this one.
    #[must_use]
    pub fn settings(&self) -> super::RedTeamSettings {
        super::RedTeamSettings::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn get_red_team_environment_overview(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RedTeamEnvironmentOverview> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/red-team/overview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn get_red_team_organization_overview(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RedTeamOrganizationOverview> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/red-team/overview",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
