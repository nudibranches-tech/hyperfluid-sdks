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

    /// Sets the `repo` query parameter.
    #[must_use]
    pub fn repo(mut self, repo: impl Into<String>) -> Self {
        self.repo = Some(repo.into());
        self
    }
}

/// Query and header parameters of [`DevWorkstationsAgentChat::list_dev_workstation_agent_workspaces`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions {
    /// Clone directory under `/workspace`, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`.
    pub repo: Option<String>,
}

impl DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions {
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

    /// `GET /api/dev/workstations/{id}/agent/permission-policy`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn retrieve_dev_workstation_agent_permission_policy(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PermissionPolicyView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/permission-policy",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/dev/workstations/{id}/agent/permission-policy`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 502).
    pub fn update_dev_workstation_agent_permission_policy(
        &self,
        id: uuid::Uuid,
        update_permission_policy_request: crate::models::UpdatePermissionPolicyRequest,
    ) -> crate::api::Call<crate::models::PermissionPolicyView> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/dev/workstations/{id}/agent/permission-policy",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_body_param(update_permission_policy_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/permission-policy/reset-session`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn agent_permission_policy_reset_session_dev_workstation(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/permission-policy/reset-session",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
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

    /// `GET /api/dev/workstations/{id}/agent/questions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn list_dev_workstation_agent_questions(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::PendingQuestion>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/questions",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/questions/{rid}/reject`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn reject_dev_workstation_agent_question(
        &self,
        id: uuid::Uuid,
        rid: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/questions/{rid}/reject",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("rid", rid)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/questions/{rid}/reply`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn reply_dev_workstation_agent_question(
        &self,
        id: uuid::Uuid,
        rid: &str,
        question_reply_request: crate::models::QuestionReplyRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/questions/{rid}/reply",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("rid", rid)
        .with_body_param(question_reply_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn list_dev_workstation_agent_sessions(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::SessionSummary>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/sessions",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 502).
    pub fn create_dev_workstation_agent_session(
        &self,
        id: uuid::Uuid,
        create_session_request: crate::models::CreateSessionRequest,
    ) -> crate::api::Call<crate::models::CreateSessionResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/sessions",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_body_param(create_session_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/dev/workstations/{id}/agent/sessions/{sid}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn delete_dev_workstation_agent_session(
        &self,
        id: uuid::Uuid,
        sid: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/dev/workstations/{id}/agent/sessions/{sid}",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("sid", sid)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn abort_dev_workstation_agent_session(
        &self,
        id: uuid::Uuid,
        sid: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/abort",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("sid", sid)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn compact_dev_workstation_agent_session(
        &self,
        id: uuid::Uuid,
        sid: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/compact",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("sid", sid)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn list_dev_workstation_agent_session_messages(
        &self,
        id: uuid::Uuid,
        sid: &str,
    ) -> crate::api::Call<Vec<crate::models::NormalizedMessage>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/messages",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("sid", sid)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn create_dev_workstation_agent_session_message(
        &self,
        id: uuid::Uuid,
        sid: &str,
        post_message_request: crate::models::PostMessageRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/messages",
        )
        .with_styled_path_param("id", &id, "simple", false)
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
    pub fn retrieve_dev_workstation_agent_session_message_part_content(
        &self,
        id: uuid::Uuid,
        sid: &str,
        mid: &str,
        pid: &str,
    ) -> crate::api::Call<bytes::Bytes> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("sid", sid)
        .with_path_param("mid", mid)
        .with_path_param("pid", pid)
        .with_options(&self.options)
        .binary(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn reply_dev_workstation_agent_session_permission(
        &self,
        id: uuid::Uuid,
        sid: &str,
        rid: &str,
        permission_reply_request: crate::models::PermissionReplyRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("sid", sid)
        .with_path_param("rid", rid)
        .with_body_param(permission_reply_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/workspaces`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_dev_workstation_agent_workspaces(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions>>,
    ) -> crate::api::Call<crate::models::AgentWorkspaces> {
        let DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions { repo } =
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
    pub fn agent_workspaces_prepare_dev_workstation(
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
