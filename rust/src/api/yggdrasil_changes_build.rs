// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil changes build API, from
/// [`YggdrasilChanges::build`](crate::api::YggdrasilChanges::build).
#[derive(Clone)]
pub struct YggdrasilChangesBuild {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilChangesBuild {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilChangesBuild")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilChangesBuild {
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

    /// Build: the AI Tasks of the current Plan run in one run of the Builder ("Build it" first makes
    /// the Plan of a contained Change); with no AI Task left, the head is built.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/build`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 429, 502, 503).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        build_request: crate::models::BuildRequest,
    ) -> crate::api::Call<crate::models::BuildStarted> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/build")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_body_param(build_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Start the Builder as `POST .../changes/{change_id}/build` does, step by step: `steps`, a `step`
    /// as each begins (the plan when there is none yet, then the Builder), `started`, then `done`, or
    /// `failed` with the refusal of the step under way.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/build/stream`, as an event stream of [`ProgressEvent`](crate::models::ProgressEvent).
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn stream(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        build_request: crate::models::BuildRequest,
    ) -> crate::api::Call<crate::api::EventStream<crate::models::ProgressEvent>> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/build/stream")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_body_param(build_request)
            .with_options(&self.options)
        .typed_events(&self.cfg, false)
    }
}
