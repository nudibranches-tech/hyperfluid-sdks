// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ManagedPostgreSqLsManagedPostgresqls::list_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ManagedPostgreSqLsManagedPostgresqlsListLogsOptions {
    /// Number of recent log lines to include before streaming live output. Defaults to 100.
    pub tail_lines: Option<i64>,
    /// Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a finite response.
    pub follow: Option<bool>,
}

impl ManagedPostgreSqLsManagedPostgresqlsListLogsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            tail_lines: None,
            follow: None,
        }
    }

    /// Sets the `tail_lines` query parameter.
    #[must_use]
    pub fn tail_lines(mut self, tail_lines: impl Into<i64>) -> Self {
        self.tail_lines = Some(tail_lines.into());
        self
    }

    /// Sets the `tail_lines` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tail_lines(mut self, tail_lines: Option<i64>) -> Self {
        self.tail_lines = tail_lines;
        self
    }

    /// Sets the `follow` query parameter.
    #[must_use]
    pub fn follow(mut self, follow: impl Into<bool>) -> Self {
        self.follow = Some(follow.into());
        self
    }

    /// Sets the `follow` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_follow(mut self, follow: Option<bool>) -> Self {
        self.follow = follow;
        self
    }
}

/// The managed postgre sq ls managed postgresqls API, from
/// [`ManagedPostgreSqLs::managed_postgresqls`](crate::api::ManagedPostgreSqLs::managed_postgresqls).
#[derive(Clone)]
pub struct ManagedPostgreSqLsManagedPostgresqls {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ManagedPostgreSqLsManagedPostgresqls {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ManagedPostgreSqLsManagedPostgresqls")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ManagedPostgreSqLsManagedPostgresqls {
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

    /// The extensions API, with the options of this one.
    #[must_use]
    pub fn extensions(&self) -> super::ManagedPostgreSqLsManagedPostgresqlsExtensions {
        super::ManagedPostgreSqLsManagedPostgresqlsExtensions::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlCrdSpecResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500).
    pub fn update_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        patch_managed_postgresql_crd_request_body: crate::models::PatchManagedPostgresqlCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_body_param(patch_managed_postgresql_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs`, as an event stream.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404, 500).
    pub fn list_logs(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        options: impl Into<Option<ManagedPostgreSqLsManagedPostgresqlsListLogsOptions>>,
    ) -> crate::api::Call<crate::api::EventStream> {
        let ManagedPostgreSqLsManagedPostgresqlsListLogsOptions { tail_lines, follow } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_optional_query_param("tail_lines", tail_lines)
        .with_optional_query_param("follow", follow)
        .with_options(&self.options)
        .events(&self.cfg)
    }
}
