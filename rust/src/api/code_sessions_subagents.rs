// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The code sessions subagents API, from
/// [`CodeSessions::subagents`](crate::api::CodeSessions::subagents).
#[derive(Clone)]
pub struct CodeSessionsSubagents {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CodeSessionsSubagents {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CodeSessionsSubagents")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CodeSessionsSubagents {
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

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn abort(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        subagent_id: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_path_param("subagent_id", subagent_id)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn list_messages(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        subagent_id: &str,
    ) -> crate::api::Call<Vec<crate::models::CodeMessage>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_path_param("subagent_id", subagent_id)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
