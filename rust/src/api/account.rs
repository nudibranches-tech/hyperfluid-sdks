// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The account API, from the client's
/// [`account`](crate::api::Hyperfluid::account).
#[derive(Clone)]
pub struct Account {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Account {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Account")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Account {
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

    /// Get the caller's account: profile, sign-in methods and linked identity providers.
    ///
    /// `GET /api/v1/users/me/account`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 503).
    pub fn retrieve(&self) -> crate::api::Call<crate::models::AccountOverview> {
        crate::request::Request::new(http::Method::GET, "/api/v1/users/me/account")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// List the apps signed in as the caller or approved by them: `hfctl` and AI agents.
    ///
    /// `GET /api/v1/users/me/connected-apps`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 503).
    pub fn list_users_connected_apps(&self) -> crate::api::Call<Vec<crate::models::ConnectedApp>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/users/me/connected-apps")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Disconnect an app everywhere it is signed in as the caller. Browsers stay
    /// signed in, and the app has to be approved again at its next sign-in.
    ///
    /// `DELETE /api/v1/users/me/connected-apps/{app_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn disconnect_my_app(&self, app_id: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/users/me/connected-apps/{app_id}",
        )
        .with_path_param("app_id", app_id)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Sign an app out of one of the caller's sessions, unless something else is
    /// signed in through that session.
    ///
    /// `DELETE /api/v1/users/me/connected-apps/{app_id}/sessions/{session_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn delete_user_connected_app_session(
        &self,
        app_id: &str,
        session_id: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/users/me/connected-apps/{app_id}/sessions/{session_id}",
        )
        .with_path_param("app_id", app_id)
        .with_path_param("session_id", session_id)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Unlink one of the caller's identity providers.
    ///
    /// `DELETE /api/v1/users/me/identity-providers/{alias}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn unlink_my_identity_provider(&self, alias: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/users/me/identity-providers/{alias}",
        )
        .with_path_param("alias", alias)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Update the caller's first and last name.
    ///
    /// The console picks the new name up from the next token the user is issued.
    ///
    /// `PUT /api/v1/users/me/profile`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 422, 503).
    pub fn update_users_profile(
        &self,
        update_account_profile: crate::models::UpdateAccountProfile,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/users/me/profile")
            .with_body_param(update_account_profile)
            .with_options(&self.options)
            .empty(&self.cfg)
    }

    /// List the caller's signed-in sessions, most recently used first.
    ///
    /// `GET /api/v1/users/me/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 503).
    pub fn list_users_sessions(&self) -> crate::api::Call<Vec<crate::models::AccountSession>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/users/me/sessions")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Sign out every session of the caller except the current one.
    ///
    /// `DELETE /api/v1/users/me/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 503).
    pub fn revoke_my_other_sessions(
        &self,
    ) -> crate::api::Call<crate::models::RevokeSessionsResponse> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/users/me/sessions")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Sign out one of the caller's other sessions.
    ///
    /// `DELETE /api/v1/users/me/sessions/{session_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 503).
    pub fn revoke_my_session(&self, session_id: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/users/me/sessions/{session_id}",
        )
        .with_path_param("session_id", session_id)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
