// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ManagedPostgresqlIdentityLogin::revoke_managed_postgresql_temporary_password`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions {
    /// Only the one asked for with this `password_id`. Whichever there is when
    /// absent.
    pub password_id: Option<uuid::Uuid>,
}

impl ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { password_id: None }
    }

    /// Sets the `password_id` query parameter.
    #[must_use]
    pub fn password_id(mut self, password_id: impl Into<uuid::Uuid>) -> Self {
        self.password_id = Some(password_id.into());
        self
    }

    /// Sets the `password_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_password_id(mut self, password_id: Option<uuid::Uuid>) -> Self {
        self.password_id = password_id;
        self
    }
}

/// The managed postgresql identity login API, from the client's
/// [`managed_postgresql_identity_login`](crate::api::Hyperfluid::managed_postgresql_identity_login).
#[derive(Clone)]
pub struct ManagedPostgresqlIdentityLogin {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ManagedPostgresqlIdentityLogin {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ManagedPostgresqlIdentityLogin")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ManagedPostgresqlIdentityLogin {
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

    /// What the caller needs to sign in to this database with the organization account.
    ///
    /// `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500, 503).
    pub fn retrieve_organization_managed_postgresql_identity_login(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::IdentityLoginInfo> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Ask for a database role for the caller, named after their account.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/enrollment`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 429, 500, 503).
    pub fn update_organization_managed_postgresql_identity_login_enrollment(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        enroll_identity_login_request: crate::models::EnrollIdentityLoginRequest,
    ) -> crate::api::Call<crate::models::IdentityLoginInfo> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/enrollment")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_body_param(enroll_identity_login_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Give up the caller's own database role.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/enrollment`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_organization_managed_postgresql_identity_login_enrollment(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/enrollment")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Give the caller a temporary password for this database, in place of the one
    /// they had. Enrols them if they were not.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/password`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 429, 500, 503).
    pub fn update_organization_managed_postgresql_identity_login_password(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        issue_temporary_password_request: crate::models::IssueTemporaryPasswordRequest,
    ) -> crate::api::Call<crate::models::IdentityLoginInfo> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/password")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_body_param(issue_temporary_password_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Give up the caller's temporary password before its end.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/password`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn revoke_managed_postgresql_temporary_password(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        options: impl Into<
            Option<ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions>,
        >,
    ) -> crate::api::Call<()> {
        let ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions {
            password_id,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/password")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_optional_query_param("password_id", password_id)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
