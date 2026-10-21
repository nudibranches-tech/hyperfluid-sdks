// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations agent chat permission policy API, from
/// [`DevWorkstationsAgentChat::permission_policy`](crate::api::DevWorkstationsAgentChat::permission_policy).
#[derive(Clone)]
pub struct DevWorkstationsAgentChatPermissionPolicy {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsAgentChatPermissionPolicy {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsAgentChatPermissionPolicy")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsAgentChatPermissionPolicy {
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

    /// `GET /api/dev/workstations/{id}/agent/permission-policy`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn retrieve(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PermissionPolicyView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/permission-policy",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/dev/workstations/{id}/agent/permission-policy`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 502).
    pub fn update(
        &self,
        id: uuid::Uuid,
        update_permission_policy_request: crate::models::UpdatePermissionPolicyRequest,
    ) -> crate::api::Call<crate::models::PermissionPolicyView> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/dev/workstations/{id}/agent/permission-policy",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_body_param(update_permission_policy_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/permission-policy/reset-session`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn reset_session(&self, id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/permission-policy/reset-session",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
