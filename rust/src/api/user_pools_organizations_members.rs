// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`UserPoolsOrganizationsMembers::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct UserPoolsOrganizationsMembersListOptions {
    /// The `search` query parameter.
    pub search: Option<String>,
    /// The `first` query parameter.
    pub first: Option<i32>,
    /// The `max` query parameter.
    pub max: Option<i32>,
}

impl UserPoolsOrganizationsMembersListOptions {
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

/// The user pools organizations members API, from
/// [`UserPoolsOrganizations::members`](crate::api::UserPoolsOrganizations::members).
#[derive(Clone)]
pub struct UserPoolsOrganizationsMembers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for UserPoolsOrganizationsMembers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("UserPoolsOrganizationsMembers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl UserPoolsOrganizationsMembers {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        org_id: &str,
        options: impl Into<Option<UserPoolsOrganizationsMembersListOptions>>,
    ) -> crate::api::Call<crate::models::PageMember> {
        let UserPoolsOrganizationsMembersListOptions { search, first, max } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_path_param("org_id", org_id)
            .with_optional_query_param("search", search)
            .with_optional_query_param("first", first)
            .with_optional_query_param("max", max)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        org_id: &str,
        member_add: crate::models::MemberAdd,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_path_param("org_id", org_id)
            .with_body_param(member_add)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        org_id: &str,
        user_id: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_path_param("org_id", org_id)
            .with_path_param("user_id", user_id)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn update_roles(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        pool_name: &str,
        org_id: &str,
        user_id: &str,
        member_roles: crate::models::MemberRoles,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("pool_name", pool_name)
            .with_path_param("org_id", org_id)
            .with_path_param("user_id", user_id)
            .with_body_param(member_roles)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
