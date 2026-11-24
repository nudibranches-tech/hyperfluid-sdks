// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`RedTeamFindings::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct RedTeamFindingsListOptions {
    /// The `repository_id` query parameter.
    pub repository_id: Option<uuid::Uuid>,
    /// The `verdict` query parameter.
    pub verdict: Option<Verdict>,
    /// The `triage_state` query parameter.
    pub triage_state: Option<RedTeamTriageState>,
}

impl RedTeamFindingsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            repository_id: None,
            verdict: None,
            triage_state: None,
        }
    }

    /// Sets the `repository_id` query parameter.
    #[must_use]
    pub fn repository_id(mut self, repository_id: impl Into<uuid::Uuid>) -> Self {
        self.repository_id = Some(repository_id.into());
        self
    }

    /// Sets the `repository_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_repository_id(mut self, repository_id: Option<uuid::Uuid>) -> Self {
        self.repository_id = repository_id;
        self
    }

    /// Sets the `verdict` query parameter.
    #[must_use]
    pub fn verdict(mut self, verdict: impl Into<Verdict>) -> Self {
        self.verdict = Some(verdict.into());
        self
    }

    /// Sets the `verdict` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_verdict(mut self, verdict: Option<Verdict>) -> Self {
        self.verdict = verdict;
        self
    }

    /// Sets the `triage_state` query parameter.
    #[must_use]
    pub fn triage_state(mut self, triage_state: impl Into<RedTeamTriageState>) -> Self {
        self.triage_state = Some(triage_state.into());
        self
    }

    /// Sets the `triage_state` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_triage_state(mut self, triage_state: Option<RedTeamTriageState>) -> Self {
        self.triage_state = triage_state;
        self
    }
}

/// The red team findings API, from
/// [`RedTeam::findings`](crate::api::RedTeam::findings).
#[derive(Clone)]
pub struct RedTeamFindings {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RedTeamFindings {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RedTeamFindings")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RedTeamFindings {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<RedTeamFindingsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::RedTeamIdentityResponse>> {
        let RedTeamFindingsListOptions {
            repository_id,
            verdict,
            triage_state,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("repository_id", repository_id)
        .with_optional_query_param("verdict", verdict)
        .with_optional_query_param("triage_state", triage_state)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        identity_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RedTeamIdentityDetailResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("identity_id", identity_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_events(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        identity_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::RedTeamTriageEventResponse>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("identity_id", identity_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn update_owner_validation(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        identity_id: uuid::Uuid,
        red_team_owner_validation_request: crate::models::RedTeamOwnerValidationRequest,
    ) -> crate::api::Call<crate::models::RedTeamIdentityResponse> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("identity_id", identity_id, "simple", false)
            .with_body_param(red_team_owner_validation_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Starts a re-test: a tracked, `quick` run scoped to the files the
    /// finding's latest record names, with the repository's prior context. Needs
    /// `red_team:run` (checked by the route) and `red_team:findings_read`
    /// (checked by the service, IDN-2).
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/retest`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn retest(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        identity_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RedTeamRunResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/retest")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("identity_id", identity_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn update_triage(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        identity_id: uuid::Uuid,
        red_team_triage_request: crate::models::RedTeamTriageRequest,
    ) -> crate::api::Call<crate::models::RedTeamIdentityResponse> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("identity_id", identity_id, "simple", false)
            .with_body_param(red_team_triage_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
