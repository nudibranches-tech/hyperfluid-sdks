// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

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

    /// The files API, with the options of this one.
    #[must_use]
    pub fn files(&self) -> super::DevWorkstationsAgentChatFiles {
        super::DevWorkstationsAgentChatFiles::new(self.cfg.clone())
            .with_options(self.options.clone())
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
        .with_styled_path_param("id", id, "simple", false)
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
            .with_styled_path_param("id", id, "simple", false)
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
            .with_styled_path_param("id", id, "simple", false)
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
        .with_styled_path_param("id", id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
