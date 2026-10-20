// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsAgentChat::list_dev_workstation_agent_files`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions {
    /// The `query` query parameter.
    pub query: Option<String>,
    /// Clone directory of the repository to browse/search, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
    /// repository. Returned paths are always relative to THIS repository, so they
    /// can be handed straight to the file and git endpoints with the same `repo`.
    pub repo: Option<String>,
}

impl DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            query: None,
            repo: None,
        }
    }

    /// Sets the `query` query parameter.
    #[must_use]
    pub fn query(mut self, query: impl Into<String>) -> Self {
        self.query = Some(query.into());
        self
    }

    /// Sets the `query` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_query(mut self, query: Option<String>) -> Self {
        self.query = query;
        self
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

/// The dev workstations agent chat API, from the client's
/// [`dev_workstations_agent_chat`](crate::api::Hyperfluid::dev_workstations_agent_chat).
#[derive(Clone)]
pub struct DevWorkstationsAgentChat {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsAgentChat {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsAgentChat")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsAgentChat {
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

    /// The permission policy API, with the options of this one.
    #[must_use]
    pub fn permission_policy(&self) -> super::DevWorkstationsAgentChatPermissionPolicy {
        super::DevWorkstationsAgentChatPermissionPolicy::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// The questions API, with the options of this one.
    #[must_use]
    pub fn questions(&self) -> super::DevWorkstationsAgentChatQuestions {
        super::DevWorkstationsAgentChatQuestions::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// The sessions API, with the options of this one.
    #[must_use]
    pub fn sessions(&self) -> super::DevWorkstationsAgentChatSessions {
        super::DevWorkstationsAgentChatSessions::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// The workspaces API, with the options of this one.
    #[must_use]
    pub fn workspaces(&self) -> super::DevWorkstationsAgentChatWorkspaces {
        super::DevWorkstationsAgentChatWorkspaces::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// `GET /api/dev/workstations/{id}/agent/catalog`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_dev_workstation_agent_catalog(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::CatalogItem>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/catalog",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/files`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn list_dev_workstation_agent_files(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions>>,
    ) -> crate::api::Call<Vec<crate::models::WorkstationFile>> {
        let DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions { query, repo } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/agent/files")
            .with_styled_path_param("id", &id, "simple", false)
            .with_optional_query_param("query", query)
            .with_optional_query_param("repo", repo)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/models`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn list_dev_workstation_agent_models(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ModelOption>> {
        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/agent/models")
            .with_styled_path_param("id", &id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/modes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn list_dev_workstation_agent_modes(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::AgentMode>> {
        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/agent/modes")
            .with_styled_path_param("id", &id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/permissions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn list_dev_workstation_agent_permissions(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::PendingPermission>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/permissions",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
