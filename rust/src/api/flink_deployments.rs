// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`FlinkDeployments::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct FlinkDeploymentsListOptions {
    /// The `page` query parameter.
    pub page: Option<i64>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `search` query parameter.
    pub search: Option<String>,
}

impl FlinkDeploymentsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            search: None,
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

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `search` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_search(mut self, search: Option<String>) -> Self {
        self.search = search;
        self
    }
}

/// The flink deployments API, from the client's
/// [`flink_deployments`](crate::api::Hyperfluid::flink_deployments).
#[derive(Clone)]
pub struct FlinkDeployments {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FlinkDeployments {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FlinkDeployments")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FlinkDeployments {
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

    /// `GET /api/v1/flink-deployments/{deployment_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        deployment_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::FlinkHfDeploymentResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/flink-deployments/{deployment_id}",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/flink-deployments/{deployment_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(&self, deployment_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/flink-deployments/{deployment_id}",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/flink-deployments/{deployment_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn update(
        &self,
        deployment_id: uuid::Uuid,
        update_flink_hf_deployment_request: crate::models::UpdateFlinkHfDeploymentRequest,
    ) -> crate::api::Call<crate::models::FlinkHfDeploymentResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/flink-deployments/{deployment_id}",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_body_param(update_flink_hf_deployment_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/flink-deployments/{deployment_id}/actions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn create_action(
        &self,
        deployment_id: uuid::Uuid,
        flink_deployment_action_request: crate::models::FlinkDeploymentActionRequest,
    ) -> crate::api::Call<crate::models::FlinkHfDeploymentResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/flink-deployments/{deployment_id}/actions",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_body_param(flink_deployment_action_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_request(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<FlinkDeploymentsListOptions>>,
    ) -> crate::api::Call<crate::models::FlinkHfDeploymentsPage> {
        let FlinkDeploymentsListOptions {
            page,
            limit,
            search,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`FlinkHfDeploymentResponse`](crate::models::FlinkHfDeploymentResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<FlinkDeploymentsListOptions>>,
    ) -> crate::api::PageCall<
        crate::models::FlinkHfDeploymentsPage,
        crate::models::FlinkHfDeploymentResponse,
    > {
        static WALK: crate::api::pagination::Walk<FlinkDeploymentsListOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: FlinkDeploymentsListOptions| {
            this.list_request(org_id.clone(), harbor_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::FLINK_DEPLOYMENTS_LIST,
            call,
        )
    }

    /// `POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn create(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_flink_hf_deployment_request: crate::models::CreateFlinkHfDeploymentRequest,
    ) -> crate::api::Call<crate::models::FlinkHfDeploymentResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_flink_hf_deployment_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
