// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`CodeSessions::code_list_organization_sessions`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct CodeSessionsCodeListOrganizationSessionsOptions {
    /// The `scope` query parameter.
    pub scope: Option<CodeSessionScope>,
}

impl CodeSessionsCodeListOrganizationSessionsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { scope: None }
    }

    /// Sets the `scope` query parameter.
    #[must_use]
    pub fn scope(mut self, scope: impl Into<CodeSessionScope>) -> Self {
        self.scope = Some(scope.into());
        self
    }

    /// Sets the `scope` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scope(mut self, scope: Option<CodeSessionScope>) -> Self {
        self.scope = scope;
        self
    }
}

/// Query and header parameters of [`CodeSessions::code_list_sessions`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct CodeSessionsCodeListSessionsOptions {
    /// The `scope` query parameter.
    pub scope: Option<CodeSessionScope>,
}

impl CodeSessionsCodeListSessionsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { scope: None }
    }

    /// Sets the `scope` query parameter.
    #[must_use]
    pub fn scope(mut self, scope: impl Into<CodeSessionScope>) -> Self {
        self.scope = Some(scope.into());
        self
    }

    /// Sets the `scope` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scope(mut self, scope: Option<CodeSessionScope>) -> Self {
        self.scope = scope;
        self
    }
}

/// Query and header parameters of [`CodeSessions::create_attachment`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct CodeSessionsCreateAttachmentOptions {
    /// The file's name as the user knows it. Cleaned of separators, control
    /// and invisible characters and leading dots; the response gives the name
    /// kept.
    pub name: String,
}

impl CodeSessionsCreateAttachmentOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self { name: name.into() }
    }
}

/// Query and header parameters of [`CodeSessions::list_changes`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct CodeSessionsListChangesOptions {
    /// The repository name; absent = the primary (first) one.
    pub repository: Option<String>,
}

impl CodeSessionsListChangesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { repository: None }
    }

    /// Sets the `repository` query parameter.
    #[must_use]
    pub fn repository(mut self, repository: impl Into<String>) -> Self {
        self.repository = Some(repository.into());
        self
    }

    /// Sets the `repository` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_repository(mut self, repository: Option<String>) -> Self {
        self.repository = repository;
        self
    }
}

/// Query and header parameters of [`CodeSessions::retrieve_network`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct CodeSessionsRetrieveNetworkOptions {
    /// Lookback of `blocked`, in seconds. Default 900, at most 3600.
    pub since_secs: Option<i64>,
}

impl CodeSessionsRetrieveNetworkOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { since_secs: None }
    }

    /// Sets the `since_secs` query parameter.
    #[must_use]
    pub fn since_secs(mut self, since_secs: impl Into<i64>) -> Self {
        self.since_secs = Some(since_secs.into());
        self
    }

    /// Sets the `since_secs` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_since_secs(mut self, since_secs: Option<i64>) -> Self {
        self.since_secs = since_secs;
        self
    }
}

/// Query and header parameters of [`CodeSessions::retrieve_shell_output`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct CodeSessionsRetrieveShellOutputOptions {
    /// Read what was printed since: the `cursor` of the previous read. Absent =
    /// from the start.
    pub cursor: Option<i64>,
}

impl CodeSessionsRetrieveShellOutputOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { cursor: None }
    }

    /// Sets the `cursor` query parameter.
    #[must_use]
    pub fn cursor(mut self, cursor: impl Into<i64>) -> Self {
        self.cursor = Some(cursor.into());
        self
    }

    /// Sets the `cursor` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_cursor(mut self, cursor: Option<i64>) -> Self {
        self.cursor = cursor;
        self
    }
}

/// The code sessions API, from
/// [`Code::sessions`](crate::api::Code::sessions).
#[derive(Clone)]
pub struct CodeSessions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CodeSessions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CodeSessions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CodeSessions {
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

    /// The access asks API, with the options of this one.
    #[must_use]
    pub fn access_asks(&self) -> super::CodeSessionsAccessAsks {
        super::CodeSessionsAccessAsks::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The background API, with the options of this one.
    #[must_use]
    pub fn background(&self) -> super::CodeSessionsBackground {
        super::CodeSessionsBackground::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The by name API, with the options of this one.
    #[must_use]
    pub fn by_name(&self) -> super::CodeSessionsByName {
        super::CodeSessionsByName::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The files API, with the options of this one.
    #[must_use]
    pub fn files(&self) -> super::CodeSessionsFiles {
        super::CodeSessionsFiles::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The messages API, with the options of this one.
    #[must_use]
    pub fn messages(&self) -> super::CodeSessionsMessages {
        super::CodeSessionsMessages::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The permissions API, with the options of this one.
    #[must_use]
    pub fn permissions(&self) -> super::CodeSessionsPermissions {
        super::CodeSessionsPermissions::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The questions API, with the options of this one.
    #[must_use]
    pub fn questions(&self) -> super::CodeSessionsQuestions {
        super::CodeSessionsQuestions::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The queue API, with the options of this one.
    #[must_use]
    pub fn queue(&self) -> super::CodeSessionsQueue {
        super::CodeSessionsQueue::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The subagents API, with the options of this one.
    #[must_use]
    pub fn subagents(&self) -> super::CodeSessionsSubagents {
        super::CodeSessionsSubagents::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/code/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn code_list_organization_sessions(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<CodeSessionsCodeListOrganizationSessionsOptions>>,
    ) -> crate::api::Call<Vec<crate::models::CodeSessionSummary>> {
        let CodeSessionsCodeListOrganizationSessionsOptions { scope } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/code/sessions",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("scope", scope)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn code_list_sessions(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<CodeSessionsCodeListSessionsOptions>>,
    ) -> crate::api::Call<Vec<crate::models::CodeSessionSummary>> {
        let CodeSessionsCodeListSessionsOptions { scope } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("scope", scope)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_code_session_request: crate::models::CreateCodeSessionRequest,
    ) -> crate::api::Call<crate::models::CodeSessionResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_code_session_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CodeSessionResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        update_code_session_request: crate::models::UpdateCodeSessionRequest,
    ) -> crate::api::Call<crate::models::CodeSessionResponse> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_body_param(update_code_session_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn abort(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CodeAbortResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_agents(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::AgentMode>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Upload one file into the session's sandbox, to refer to it in a prompt.
    ///
    /// The request wakes a sleeping sandbox and waits up to two minutes for it to
    /// accept prompts; a sandbox still not ready is a 409 `SESSION_NOT_READY`,
    /// answered before the body is read, and the browser sends the file again.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/attachments`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 408, 409, 413, 429, 504).
    pub fn create_attachment(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        body: crate::api::Upload,
        options: CodeSessionsCreateAttachmentOptions,
    ) -> crate::api::Call<crate::models::AttachmentRef> {
        let CodeSessionsCreateAttachmentOptions { name } = options;

        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/attachments")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_query_param("name", &name)
            .with_upload_body(Some(body), "application/octet-stream")
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn list_changes(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        options: impl Into<Option<CodeSessionsListChangesOptions>>,
    ) -> crate::api::Call<crate::models::CodeChanges> {
        let CodeSessionsListChangesOptions { repository } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_optional_query_param("repository", repository)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_commands(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::CodeSlashCommand>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn compact(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_context(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CodeContextUsage> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn fork(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        fork_code_session_request: crate::models::ForkCodeSessionRequest,
    ) -> crate::api::Call<crate::models::CodeSessionResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_body_param(fork_code_session_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn retrieve_network(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        options: impl Into<Option<CodeSessionsRetrieveNetworkOptions>>,
    ) -> crate::api::Call<crate::models::CodeSessionNetwork> {
        let CodeSessionsRetrieveNetworkOptions { since_secs } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_optional_query_param("since_secs", since_secs)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn list_ports(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PreviewPortsResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn update_preview_authorize(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        port: i32,
    ) -> crate::api::Call<crate::models::AuthorizePreviewResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_styled_path_param("port", port, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn pull_request(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        code_pull_request_request: crate::models::CodePullRequestRequest,
    ) -> crate::api::Call<crate::models::CodePullRequestResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_body_param(code_pull_request_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn list_resources(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CodeSessionResources> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn retry(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CodeSessionResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn retrieve_shell_output(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        command_id: &str,
        options: impl Into<Option<CodeSessionsRetrieveShellOutputOptions>>,
    ) -> crate::api::Call<crate::models::CodeCommandOutput> {
        let CodeSessionsRetrieveShellOutputOptions { cursor } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_path_param("command_id", command_id)
            .with_optional_query_param("cursor", cursor)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
