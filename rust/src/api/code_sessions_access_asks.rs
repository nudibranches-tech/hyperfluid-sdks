// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The code sessions access asks API, from
/// [`CodeSessions::access_asks`](crate::api::CodeSessions::access_asks).
#[derive(Clone)]
pub struct CodeSessionsAccessAsks {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CodeSessionsAccessAsks {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CodeSessionsAccessAsks")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CodeSessionsAccessAsks {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::CodeAccessAsk>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        file_code_access_ask_request: crate::models::FileCodeAccessAskRequest,
    ) -> crate::api::Call<Vec<crate::models::CodeAccessAsk>> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_body_param(file_code_access_ask_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn acknowledge(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        acknowledge_code_access_asks_request: crate::models::AcknowledgeCodeAccessAsksRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_body_param(acknowledge_code_access_asks_request)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn approve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        ask_id: uuid::Uuid,
        approve_code_access_ask_request: crate::models::ApproveCodeAccessAskRequest,
    ) -> crate::api::Call<crate::models::CodeAccessAsk> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_styled_path_param("ask_id", ask_id, "simple", false)
            .with_body_param(approve_code_access_ask_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn deny(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        ask_id: uuid::Uuid,
        deny_code_access_ask_request: crate::models::DenyCodeAccessAskRequest,
    ) -> crate::api::Call<crate::models::CodeAccessAsk> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_styled_path_param("ask_id", ask_id, "simple", false)
            .with_body_param(deny_code_access_ask_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
