// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations agent chat sessions API, from
/// [`DevWorkstationsAgentChat::sessions`](crate::api::DevWorkstationsAgentChat::sessions).
#[derive(Clone)]
pub struct DevWorkstationsAgentChatSessions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsAgentChatSessions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsAgentChatSessions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsAgentChatSessions {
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

    /// The messages API, with the options of this one.
    #[must_use]
    pub fn messages(&self) -> super::DevWorkstationsAgentChatSessionsMessages {
        super::DevWorkstationsAgentChatSessionsMessages::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// `GET /api/dev/workstations/{id}/agent/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn list(&self, id: uuid::Uuid) -> crate::api::Call<Vec<crate::models::SessionSummary>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/sessions",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 502).
    pub fn create(
        &self,
        id: uuid::Uuid,
        create_session_request: crate::models::CreateSessionRequest,
    ) -> crate::api::Call<crate::models::CreateSessionResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/sessions",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_body_param(create_session_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/dev/workstations/{id}/agent/sessions/{sid}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn delete(&self, id: uuid::Uuid, sid: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/dev/workstations/{id}/agent/sessions/{sid}",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("sid", sid)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn abort(&self, id: uuid::Uuid, sid: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/abort",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("sid", sid)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn compact(&self, id: uuid::Uuid, sid: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/compact",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("sid", sid)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn reply_permission(
        &self,
        id: uuid::Uuid,
        sid: &str,
        rid: &str,
        permission_reply_request: crate::models::PermissionReplyRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("sid", sid)
        .with_path_param("rid", rid)
        .with_body_param(permission_reply_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
