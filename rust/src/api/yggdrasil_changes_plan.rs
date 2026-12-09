// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil changes plan API, from
/// [`YggdrasilChanges::plan`](crate::api::YggdrasilChanges::plan).
#[derive(Clone)]
pub struct YggdrasilChangesPlan {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilChangesPlan {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilChangesPlan")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilChangesPlan {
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

    /// Edit the Plan: the next revision, with a new hash, so no approval of the old one counts. What a
    /// machine derives (touched nodes, edges, data, approvals required) is put back as the Change says it.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        edit_plan_request: crate::models::EditPlanRequest,
    ) -> crate::api::Call<crate::models::PlanView> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_body_param(edit_plan_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Have the Plan of the Change written as it goes: a `task` event per Task, then `done` with the
    /// stored Plan (derived parts, invariants), or `error`. A Plan that fails an invariant is stored and
    /// shows it.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan`, as an event stream of [`DraftEvent`](crate::models::DraftEvent).
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 429).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        generate_plan_request: crate::models::GeneratePlanRequest,
    ) -> crate::api::Call<crate::api::EventStream<crate::models::DraftEvent>> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_body_param(generate_plan_request)
            .with_options(&self.options)
        .typed_events(&self.cfg, false)
    }

    /// Keep the plan: a stale Plan is kept over the items that moved, as a person's revision.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan/keep`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn keep(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PlanView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan/keep")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
