// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`UserPoolsUsers::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct UserPoolsUsersListOptions {
    /// The `search` query parameter.
    pub search: Option<String>,
    /// The `first` query parameter.
    pub first: Option<i32>,
    /// The `max` query parameter.
    pub max: Option<i32>,
}

impl UserPoolsUsersListOptions {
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

/// The user pools users API, from
/// [`UserPools::users`](crate::api::UserPools::users).
#[derive(Clone)]
pub struct UserPoolsUsers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for UserPoolsUsers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("UserPoolsUsers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl UserPoolsUsers {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        options: impl Into<Option<UserPoolsUsersListOptions>>,
    ) -> crate::api::Call<crate::models::PagePoolUser> {
        let UserPoolsUsersListOptions { search, first, max } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_optional_query_param("search", search)
            .with_optional_query_param("first", first)
            .with_optional_query_param("max", max)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 429).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        user_invite: crate::models::UserInvite,
    ) -> crate::api::Call<crate::models::PoolUser> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_body_param(user_invite)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        user_id: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_path_param("user_id", user_id)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        user_id: &str,
        user_update: crate::models::UserUpdate,
    ) -> crate::api::Call<crate::models::PoolUser> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_path_param("user_id", user_id)
            .with_body_param(user_update)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn password_reset(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        user_id: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_path_param("user_id", user_id)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
