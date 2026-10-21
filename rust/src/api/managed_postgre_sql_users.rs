// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The managed postgre sql users API, from the client's
/// [`managed_postgre_sql_users`](crate::api::Hyperfluid::managed_postgre_sql_users).
#[derive(Clone)]
pub struct ManagedPostgreSqlUsers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ManagedPostgreSqlUsers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ManagedPostgreSqlUsers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ManagedPostgreSqlUsers {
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

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_organization_managed_postgresql_users(
        &self,
        organization_id: uuid::Uuid,
        cluster_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ManagedPostgresqlUserResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("cluster_id", &cluster_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        cluster_id: uuid::Uuid,
        create_managed_postgresql_user_crd_request_body: crate::models::CreateManagedPostgresqlUserCrdRequestBody,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlUserResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("cluster_id", &cluster_id, "simple", false)
        .with_body_param(create_managed_postgresql_user_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_organization_managed_postgresql_user(
        &self,
        organization_id: uuid::Uuid,
        cluster_id: uuid::Uuid,
        user_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlUserResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("cluster_id", &cluster_id, "simple", false)
            .with_styled_path_param("user_id", &user_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_organization_managed_postgresql_user_crd(
        &self,
        organization_id: uuid::Uuid,
        cluster_id: uuid::Uuid,
        user_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlUserCrdSpecResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("cluster_id", &cluster_id, "simple", false)
            .with_styled_path_param("user_id", &user_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_organization_managed_postgresql_user_crd(
        &self,
        organization_id: uuid::Uuid,
        cluster_id: uuid::Uuid,
        user_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("cluster_id", &cluster_id, "simple", false)
            .with_styled_path_param("user_id", &user_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_organization_managed_postgresql_user_crd(
        &self,
        organization_id: uuid::Uuid,
        cluster_id: uuid::Uuid,
        user_id: uuid::Uuid,
        patch_managed_postgresql_user_crd_request_body: crate::models::PatchManagedPostgresqlUserCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("cluster_id", &cluster_id, "simple", false)
            .with_styled_path_param("user_id", &user_id, "simple", false)
            .with_body_param(patch_managed_postgresql_user_crd_request_body)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
