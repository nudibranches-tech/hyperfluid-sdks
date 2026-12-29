// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`FlinkSavepoints::list_flink_deployment_savepoints`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct FlinkSavepointsListFlinkDeploymentSavepointsOptions {
    /// The `page` query parameter.
    pub page: Option<i64>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
}

impl FlinkSavepointsListFlinkDeploymentSavepointsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
        }
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_page(mut self, page: Option<i64>) -> Self {
        self.page = page;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }
}

/// The flink savepoints API, from the client's
/// [`flink_savepoints`](crate::api::Hyperfluid::flink_savepoints).
#[derive(Clone)]
pub struct FlinkSavepoints {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FlinkSavepoints {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FlinkSavepoints")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FlinkSavepoints {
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

    /// `POST /api/v1/flink-deployments/{deployment_id}/restore`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn restore_flink_deployment(
        &self,
        deployment_id: uuid::Uuid,
        restore_flink_hf_deployment_request: crate::models::RestoreFlinkHfDeploymentRequest,
    ) -> crate::api::Call<crate::models::FlinkHfDeploymentResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/flink-deployments/{deployment_id}/restore",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_body_param(restore_flink_hf_deployment_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_flink_deployment_savepoints_request(
        &self,
        deployment_id: uuid::Uuid,
        options: impl Into<Option<FlinkSavepointsListFlinkDeploymentSavepointsOptions>>,
    ) -> crate::api::Call<crate::models::FlinkHfSavepointsPage> {
        let FlinkSavepointsListFlinkDeploymentSavepointsOptions { page, limit } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/flink-deployments/{deployment_id}/savepoints",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/flink-deployments/{deployment_id}/savepoints`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`FlinkHfSavepointResponse`](crate::models::FlinkHfSavepointResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_flink_deployment_savepoints(
        &self,
        deployment_id: uuid::Uuid,
        options: impl Into<Option<FlinkSavepointsListFlinkDeploymentSavepointsOptions>>,
    ) -> crate::api::PageCall<
        crate::models::FlinkHfSavepointsPage,
        crate::models::FlinkHfSavepointResponse,
    > {
        static WALK: crate::api::pagination::Walk<
            FlinkSavepointsListFlinkDeploymentSavepointsOptions,
        > = crate::api::pagination::Walk::Page {
            first: 0,
            get: |options| options.page,
            set: |options, position| options.page = Some(position),
        };
        let this = self.clone();
        let call = move |options: FlinkSavepointsListFlinkDeploymentSavepointsOptions| {
            this.list_flink_deployment_savepoints_request(deployment_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::FLINK_SAVEPOINTS_LIST_FLINK_DEPLOYMENT_SAVEPOINTS,
            call,
        )
    }

    /// `POST /api/v1/flink-deployments/{deployment_id}/savepoints`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn create_flink_deployment_savepoint(
        &self,
        deployment_id: uuid::Uuid,
        trigger_flink_hf_savepoint_request: crate::models::TriggerFlinkHfSavepointRequest,
    ) -> crate::api::Call<crate::models::FlinkHfSavepointResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/flink-deployments/{deployment_id}/savepoints",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_body_param(trigger_flink_hf_savepoint_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/flink-savepoints/{savepoint_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(&self, savepoint_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/flink-savepoints/{savepoint_id}",
        )
        .with_styled_path_param("savepoint_id", savepoint_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
