// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ToolServers::retrieve_organization_mcp_gateway_usage`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ToolServersRetrieveOrganizationMcpGatewayUsageOptions {
    /// RFC 3339. Seven days before `to` when left out. A period is at most 92 days.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// RFC 3339, exclusive. Now when left out.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
    /// Name of a server.
    pub server: Option<String>,
    /// Name of a tool.
    pub tool: Option<String>,
    /// Id of a caller, as answered.
    pub caller: Option<uuid::Uuid>,
    /// The `outcome` query parameter.
    pub outcome: Option<CallOutcome>,
}

impl ToolServersRetrieveOrganizationMcpGatewayUsageOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            from: None,
            to: None,
            server: None,
            tool: None,
            caller: None,
            outcome: None,
        }
    }

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `from` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_from(mut self, from: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = from;
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `to` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_to(mut self, to: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = to;
        self
    }

    /// Sets the `server` query parameter.
    #[must_use]
    pub fn server(mut self, server: impl Into<String>) -> Self {
        self.server = Some(server.into());
        self
    }

    /// Sets the `server` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_server(mut self, server: Option<String>) -> Self {
        self.server = server;
        self
    }

    /// Sets the `tool` query parameter.
    #[must_use]
    pub fn tool(mut self, tool: impl Into<String>) -> Self {
        self.tool = Some(tool.into());
        self
    }

    /// Sets the `tool` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tool(mut self, tool: Option<String>) -> Self {
        self.tool = tool;
        self
    }

    /// Sets the `caller` query parameter.
    #[must_use]
    pub fn caller(mut self, caller: impl Into<uuid::Uuid>) -> Self {
        self.caller = Some(caller.into());
        self
    }

    /// Sets the `caller` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_caller(mut self, caller: Option<uuid::Uuid>) -> Self {
        self.caller = caller;
        self
    }

    /// Sets the `outcome` query parameter.
    #[must_use]
    pub fn outcome(mut self, outcome: impl Into<CallOutcome>) -> Self {
        self.outcome = Some(outcome.into());
        self
    }

    /// Sets the `outcome` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_outcome(mut self, outcome: Option<CallOutcome>) -> Self {
        self.outcome = outcome;
        self
    }
}

/// The tool servers API, from the client's
/// [`tool_servers`](crate::api::Hyperfluid::tool_servers).
#[derive(Clone)]
pub struct ToolServers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ToolServers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ToolServers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ToolServers {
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

    /// The servers API, with the options of this one.
    #[must_use]
    pub fn servers(&self) -> super::ToolServersServers {
        super::ToolServersServers::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The tool calls of the organization over a period, by server, tool, caller and outcome.
    /// `coverage` says which part of the period the numbers stand for: outside of it nothing is
    /// known.
    ///
    /// `GET /api/v1/organizations/{organization_id}/mcp-gateway/usage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 503).
    pub fn retrieve_organization_mcp_gateway_usage(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<ToolServersRetrieveOrganizationMcpGatewayUsageOptions>>,
    ) -> crate::api::Call<crate::models::McpUsageView> {
        let ToolServersRetrieveOrganizationMcpGatewayUsageOptions {
            from,
            to,
            server,
            tool,
            caller,
            outcome,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/mcp-gateway/usage",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("server", server)
        .with_optional_query_param("tool", tool)
        .with_optional_query_param("caller", caller)
        .with_optional_query_param("outcome", outcome)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
