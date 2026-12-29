// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The flink jobs API, from the client's
/// [`flink_jobs`](crate::api::Hyperfluid::flink_jobs).
#[derive(Clone)]
pub struct FlinkJobs {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FlinkJobs {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FlinkJobs")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FlinkJobs {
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

    /// `GET /api/v1/flink-deployments/{deployment_id}/job`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502, 503).
    pub fn retrieve_flink_deployment_job(
        &self,
        deployment_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::FlinkJobResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/flink-deployments/{deployment_id}/job",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502, 503).
    pub fn list_flink_deployment_job_checkpoints(
        &self,
        deployment_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::FlinkCheckpointsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/flink-deployments/{deployment_id}/job/checkpoints",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/flink-deployments/{deployment_id}/job/graph`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502, 503).
    pub fn retrieve_flink_deployment_job_graph(
        &self,
        deployment_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::FlinkJobGraph> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/flink-deployments/{deployment_id}/job/graph",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
