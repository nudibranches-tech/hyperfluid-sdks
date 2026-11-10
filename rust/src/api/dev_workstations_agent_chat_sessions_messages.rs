// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations agent chat sessions messages API, from
/// [`DevWorkstationsAgentChatSessions::messages`](crate::api::DevWorkstationsAgentChatSessions::messages).
#[derive(Clone)]
pub struct DevWorkstationsAgentChatSessionsMessages {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsAgentChatSessionsMessages {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsAgentChatSessionsMessages")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsAgentChatSessionsMessages {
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

    /// `GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn list(
        &self,
        id: uuid::Uuid,
        sid: &str,
    ) -> crate::api::Call<Vec<crate::models::NormalizedMessage>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/messages",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_path_param("sid", sid)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn create(
        &self,
        id: uuid::Uuid,
        sid: &str,
        post_message_request: crate::models::PostMessageRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/messages",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_path_param("sid", sid)
        .with_body_param(post_message_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn retrieve_part_content(
        &self,
        id: uuid::Uuid,
        sid: &str,
        mid: &str,
        pid: &str,
    ) -> crate::api::Call<crate::api::BinaryResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_path_param("sid", sid)
        .with_path_param("mid", mid)
        .with_path_param("pid", pid)
        .with_options(&self.options)
        .binary(&self.cfg)
    }
}
