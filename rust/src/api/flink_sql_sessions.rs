// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`FlinkSqlSessions::list_operation_results`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct FlinkSqlSessionsListOperationResultsOptions {
    /// The `next_token` of the previous page; absent for the first.
    pub token: Option<String>,
}

impl FlinkSqlSessionsListOperationResultsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { token: None }
    }

    /// Sets the `token` query parameter.
    #[must_use]
    pub fn token(mut self, token: impl Into<String>) -> Self {
        self.token = Some(token.into());
        self
    }

    /// Sets the `token` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_token(mut self, token: Option<String>) -> Self {
        self.token = token;
        self
    }
}

/// The flink sql sessions API, from
/// [`FlinkSql::sessions`](crate::api::FlinkSql::sessions).
#[derive(Clone)]
pub struct FlinkSqlSessions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FlinkSqlSessions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FlinkSqlSessions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FlinkSqlSessions {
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

    /// `POST /api/v1/flink-deployments/{deployment_id}/sql/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502, 503).
    pub fn create(
        &self,
        deployment_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OpenFlinkSqlSessionResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/flink-deployments/{deployment_id}/sql/sessions",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn close(&self, deployment_id: uuid::Uuid, session_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_styled_path_param("session_id", session_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 422, 502, 503, 504).
    pub fn list_operation_results(
        &self,
        deployment_id: uuid::Uuid,
        session_id: uuid::Uuid,
        operation_id: uuid::Uuid,
        options: impl Into<Option<FlinkSqlSessionsListOperationResultsOptions>>,
    ) -> crate::api::Call<crate::models::FlinkSqlResultsResponse> {
        let FlinkSqlSessionsListOperationResultsOptions { token } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results")

        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_styled_path_param("operation_id", operation_id, "simple", false)
            .with_optional_query_param("token", token)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 422, 502, 503).
    pub fn create_statement(
        &self,
        deployment_id: uuid::Uuid,
        session_id: uuid::Uuid,
        execute_flink_sql_statement_request: crate::models::ExecuteFlinkSqlStatementRequest,
    ) -> crate::api::Call<crate::models::ExecuteFlinkSqlStatementResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_styled_path_param("session_id", session_id, "simple", false)
        .with_body_param(execute_flink_sql_statement_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
