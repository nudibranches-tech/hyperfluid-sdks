// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The code sessions queue API, from
/// [`CodeSessions::queue`](crate::api::CodeSessions::queue).
#[derive(Clone)]
pub struct CodeSessionsQueue {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CodeSessionsQueue {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CodeSessionsQueue")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CodeSessionsQueue {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::CodeQueuedMessage>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        queue_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_styled_path_param("queue_id", queue_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        queue_id: uuid::Uuid,
        code_edit_queued_message_request: crate::models::CodeEditQueuedMessageRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_styled_path_param("queue_id", queue_id, "simple", false)
            .with_body_param(code_edit_queued_message_request)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/next`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn next(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        queue_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/next")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_styled_path_param("queue_id", queue_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/steer`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn steer(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        queue_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/steer")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_styled_path_param("queue_id", queue_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
