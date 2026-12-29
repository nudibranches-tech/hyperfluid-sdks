// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The code sessions background API, from
/// [`CodeSessions::background`](crate::api::CodeSessions::background).
#[derive(Clone)]
pub struct CodeSessionsBackground {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CodeSessionsBackground {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CodeSessionsBackground")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CodeSessionsBackground {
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

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn abort(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        command_id: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_path_param("command_id", command_id)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
