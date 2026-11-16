// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The ai agents sessions API, from
/// [`AiAgents::sessions`](crate::api::AiAgents::sessions).
#[derive(Clone)]
pub struct AiAgentsSessions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AiAgentsSessions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AiAgentsSessions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AiAgentsSessions {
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

    /// `GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AiAgentSessionsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("id", id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AiAgentSessionTurnsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("id", id, "simple", false)
        .with_styled_path_param("session_id", session_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("id", id, "simple", false)
        .with_styled_path_param("session_id", session_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
