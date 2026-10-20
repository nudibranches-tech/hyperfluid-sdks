// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsAgentChatWorkspaces::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsAgentChatWorkspacesListOptions {
    /// Clone directory under `/workspace`, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`.
    pub repo: Option<String>,
}

impl DevWorkstationsAgentChatWorkspacesListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { repo: None }
    }

    /// Sets the `repo` query parameter.
    #[must_use]
    pub fn repo(mut self, repo: impl Into<String>) -> Self {
        self.repo = Some(repo.into());
        self
    }

    /// Sets the `repo` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_repo(mut self, repo: Option<String>) -> Self {
        self.repo = repo;
        self
    }
}

/// The dev workstations agent chat workspaces API, from
/// [`DevWorkstationsAgentChat::workspaces`](crate::api::DevWorkstationsAgentChat::workspaces).
#[derive(Clone)]
pub struct DevWorkstationsAgentChatWorkspaces {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsAgentChatWorkspaces {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsAgentChatWorkspaces")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsAgentChatWorkspaces {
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

    /// `GET /api/dev/workstations/{id}/agent/workspaces`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsAgentChatWorkspacesListOptions>>,
    ) -> crate::api::Call<crate::models::AgentWorkspaces> {
        let DevWorkstationsAgentChatWorkspacesListOptions { repo } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/workspaces",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_optional_query_param("repo", repo)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/workspaces/prepare`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn prepare(
        &self,
        id: uuid::Uuid,
        session_workspace_request: crate::models::SessionWorkspaceRequest,
    ) -> crate::api::Call<crate::models::SessionWorkspace> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/workspaces/prepare",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_body_param(session_workspace_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
