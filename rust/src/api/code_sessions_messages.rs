// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The code sessions messages API, from
/// [`CodeSessions::messages`](crate::api::CodeSessions::messages).
#[derive(Clone)]
pub struct CodeSessionsMessages {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CodeSessionsMessages {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CodeSessionsMessages")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CodeSessionsMessages {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::CodeMessage>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        code_send_message_request: crate::models::CodeSendMessageRequest,
    ) -> crate::api::Call<crate::models::CodeSendMessageResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_body_param(code_send_message_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 413, 429).
    pub fn retrieve_part_content(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        mid: &str,
        pid: &str,
    ) -> crate::api::Call<crate::api::BinaryResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_path_param("mid", mid)
            .with_path_param("pid", pid)
            .with_options(&self.options)
        .binary(&self.cfg)
    }
}
