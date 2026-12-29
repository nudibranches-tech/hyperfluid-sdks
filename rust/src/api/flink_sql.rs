// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The flink sql API, from the client's
/// [`flink_sql`](crate::api::Hyperfluid::flink_sql).
#[derive(Clone)]
pub struct FlinkSql {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FlinkSql {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FlinkSql")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FlinkSql {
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

    /// The sessions API, with the options of this one.
    #[must_use]
    pub fn sessions(&self) -> super::FlinkSqlSessions {
        super::FlinkSqlSessions::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502, 503).
    pub fn list_flink_deployment_sql_catalogs(
        &self,
        deployment_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::FlinkSqlCatalogsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/flink-deployments/{deployment_id}/sql/catalogs",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/flink-deployments/{deployment_id}/sql/deploy`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502, 503).
    pub fn sql_deploy_flink_deployment(
        &self,
        deployment_id: uuid::Uuid,
        deploy_flink_sql_job_request: crate::models::DeployFlinkSqlJobRequest,
    ) -> crate::api::Call<crate::models::FlinkHfDeploymentResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/flink-deployments/{deployment_id}/sql/deploy",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_body_param(deploy_flink_sql_job_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
