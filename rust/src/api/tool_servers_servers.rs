// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ToolServersServers::list_calls`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ToolServersServersListCallsOptions {
    /// How many hours back to look: 24 when left out, at most 168.
    pub hours: Option<i32>,
    /// Lines per page: 20 when left out, at most 100.
    pub limit: Option<i32>,
    /// `next_cursor` of the page before.
    pub cursor: Option<String>,
}

impl ToolServersServersListCallsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            hours: None,
            limit: None,
            cursor: None,
        }
    }

    /// Sets the `hours` query parameter.
    #[must_use]
    pub fn hours(mut self, hours: impl Into<i32>) -> Self {
        self.hours = Some(hours.into());
        self
    }

    /// Sets the `hours` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_hours(mut self, hours: Option<i32>) -> Self {
        self.hours = hours;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i32>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i32>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `cursor` query parameter.
    #[must_use]
    pub fn cursor(mut self, cursor: impl Into<String>) -> Self {
        self.cursor = Some(cursor.into());
        self
    }

    /// Sets the `cursor` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_cursor(mut self, cursor: Option<String>) -> Self {
        self.cursor = cursor;
        self
    }
}

/// The tool servers servers API, from
/// [`ToolServers::servers`](crate::api::ToolServers::servers).
#[derive(Clone)]
pub struct ToolServersServers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ToolServersServers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ToolServersServers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ToolServersServers {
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

    /// The tool servers offered to the organization, with their approved tools, and those it
    /// enabled.
    ///
    /// `GET /api/v1/organizations/{organization_id}/mcp-gateway/servers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::McpServersView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/mcp-gateway/servers",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Enables an offered server. No tool is enabled unless it is chosen. The name is in the
    /// server's address and in key scopes: it never changes and is never used twice.
    ///
    /// `POST /api/v1/organizations/{organization_id}/mcp-gateway/servers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn enable_mcp(
        &self,
        organization_id: uuid::Uuid,
        enable_mcp_server_body: crate::models::EnableMcpServerBody,
    ) -> crate::api::Call<crate::models::McpServerDetail> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/mcp-gateway/servers",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(enable_mcp_server_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One server: its state, tools, limits, credential state and address.
    ///
    /// `GET /api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::McpServerDetail> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Replaces the chosen tools and limits.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        update_mcp_server_body: crate::models::UpdateMcpServerBody,
    ) -> crate::api::Call<crate::models::McpServerDetail> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(update_mcp_server_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Removes a server: calls stop, then the credential is erased. The name stays taken.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 503).
    pub fn delete(&self, organization_id: uuid::Uuid, name: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    fn list_calls_request(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        options: impl Into<Option<ToolServersServersListCallsOptions>>,
    ) -> crate::api::Call<crate::models::McpServerCallsView> {
        let ToolServersServersListCallsOptions {
            hours,
            limit,
            cursor,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/calls",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_optional_query_param("hours", hours)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("cursor", cursor)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The recent calls of one server, newest first: who called which tool, how it ended, why and
    /// for how long. What was sent and received is recorded nowhere.
    ///
    /// `GET /api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/calls`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`McpServerCall`](crate::models::McpServerCall) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 503).
    pub fn list_calls(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        options: impl Into<Option<ToolServersServersListCallsOptions>>,
    ) -> crate::api::PageCall<crate::models::McpServerCallsView, crate::models::McpServerCall> {
        static WALK: crate::api::pagination::Walk<ToolServersServersListCallsOptions> =
            crate::api::pagination::Walk::Cursor {
                get: |options| options.cursor.clone(),
                set: |options, cursor| options.cursor = Some(cursor),
                before: None,
            };
        let name = name.to_string();
        let this = self.clone();
        let call = move |options: ToolServersServersListCallsOptions| {
            this.list_calls_request(organization_id.clone(), &name, options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::TOOL_SERVERS_SERVERS_LIST_CALLS,
            call,
        )
    }

    /// Stores the organization's credential, for the address on screen. Written and never answered
    /// back.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/credential`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn update_credential(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        set_mcp_credential_body: crate::models::SetMcpCredentialBody,
    ) -> crate::api::Call<crate::models::McpServerDetail> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/credential",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(set_mcp_credential_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Erases the organization's credential.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/credential`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete_credential(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::McpServerDetail> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/credential",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Lets the enabled tools be called again.
    ///
    /// `POST /api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/resume`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn resume(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::McpServerDetail> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/resume",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Stops every call of the organization to this server.
    ///
    /// `POST /api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/suspend`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn suspend(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::McpServerDetail> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/suspend",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
