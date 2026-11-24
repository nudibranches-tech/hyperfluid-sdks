// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The red team schedules API, from
/// [`RedTeam::schedules`](crate::api::RedTeam::schedules).
#[derive(Clone)]
pub struct RedTeamSchedules {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RedTeamSchedules {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RedTeamSchedules")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RedTeamSchedules {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::RedTeamScheduleResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_red_team_schedule_request: crate::models::CreateRedTeamScheduleRequest,
    ) -> crate::api::Call<crate::models::RedTeamScheduleResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_red_team_schedule_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        schedule_id: uuid::Uuid,
        update_red_team_schedule_request: crate::models::UpdateRedTeamScheduleRequest,
    ) -> crate::api::Call<crate::models::RedTeamScheduleResponse> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("schedule_id", schedule_id, "simple", false)
            .with_body_param(update_red_team_schedule_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        schedule_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("schedule_id", schedule_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
