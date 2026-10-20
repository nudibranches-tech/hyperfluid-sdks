// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`PipelinesStatsApi::get_pipelines_stats`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PipelinesStatsApiGetPipelinesStatsOptions {
    /// Restrict the counts and `recent` rows to one harbor of this organization
    /// (exact match). Absent covers the whole org. Authorized as the list route
    /// is: against this harbor when given, against the whole organization when
    /// not.
    pub harbor_id: Option<uuid::Uuid>,
}

impl PipelinesStatsApiGetPipelinesStatsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { harbor_id: None }
    }

    /// Sets the `harbor_id` query parameter.
    #[must_use]
    pub fn harbor_id(mut self, harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.harbor_id = Some(harbor_id.into());
        self
    }

    /// Sets the `harbor_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_harbor_id(mut self, harbor_id: Option<uuid::Uuid>) -> Self {
        self.harbor_id = harbor_id;
        self
    }
}

/// The pipelines stats API, from
/// [`Pipelines::stats`](crate::api::Pipelines::stats).
#[derive(Clone)]
pub struct PipelinesStatsApi {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for PipelinesStatsApi {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("PipelinesStatsApi")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl PipelinesStatsApi {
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

    /// `GET /api/v1/organizations/{organization_id}/pipelines/stats`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn get_pipelines_stats(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<PipelinesStatsApiGetPipelinesStatsOptions>>,
    ) -> crate::api::Call<crate::models::PipelinesStats> {
        let PipelinesStatsApiGetPipelinesStatsOptions { harbor_id } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines/stats",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("harbor_id", harbor_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn get_pipeline_stats(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PipelineStats> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
