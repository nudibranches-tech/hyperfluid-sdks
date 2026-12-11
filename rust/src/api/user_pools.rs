// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`UserPools::list_activity`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct UserPoolsListActivityOptions {
    /// The `search` query parameter.
    pub search: Option<String>,
    /// The `first` query parameter.
    pub first: Option<i32>,
    /// The `max` query parameter.
    pub max: Option<i32>,
}

impl UserPoolsListActivityOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            search: None,
            first: None,
            max: None,
        }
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

    /// Sets the `first` query parameter.
    #[must_use]
    pub fn first(mut self, first: impl Into<i32>) -> Self {
        self.first = Some(first.into());
        self
    }

    /// Sets the `first` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_first(mut self, first: Option<i32>) -> Self {
        self.first = first;
        self
    }

    /// Sets the `max` query parameter.
    #[must_use]
    pub fn max(mut self, max: impl Into<i32>) -> Self {
        self.max = Some(max.into());
        self
    }

    /// Sets the `max` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_max(mut self, max: Option<i32>) -> Self {
        self.max = max;
        self
    }
}

/// The user pools API, from the client's
/// [`user_pools`](crate::api::Hyperfluid::user_pools).
#[derive(Clone)]
pub struct UserPools {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for UserPools {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("UserPools")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl UserPools {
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

    /// The clients API, with the options of this one.
    #[must_use]
    pub fn clients(&self) -> super::UserPoolsClients {
        super::UserPoolsClients::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The organizations API, with the options of this one.
    #[must_use]
    pub fn organizations(&self) -> super::UserPoolsOrganizations {
        super::UserPoolsOrganizations::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The users API, with the options of this one.
    #[must_use]
    pub fn users(&self) -> super::UserPoolsUsers {
        super::UserPoolsUsers::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_organization_harbor_user_pool_policy(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::UserPoolPolicy> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::UserPoolView>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_user_pool_request: crate::models::CreateUserPoolRequest,
    ) -> crate::api::Call<crate::models::UserPoolView> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_user_pool_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
    ) -> crate::api::Call<crate::models::UserPoolView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("pool_name", pool_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        user_pool_spec: crate::models::UserPoolSpec,
    ) -> crate::api::Call<crate::models::UserPoolView> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("pool_name", pool_name)
        .with_body_param(user_pool_spec)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("pool_name", pool_name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_activity(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        options: impl Into<Option<UserPoolsListActivityOptions>>,
    ) -> crate::api::Call<Vec<crate::models::PoolActivityEvent>> {
        let UserPoolsListActivityOptions { search, first, max } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_optional_query_param("search", search)
            .with_optional_query_param("first", first)
            .with_optional_query_param("max", max)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_summary(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
    ) -> crate::api::Call<crate::models::PoolSummary> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
