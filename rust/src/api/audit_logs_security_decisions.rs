// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`AuditLogsSecurityDecisions::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuditLogsSecurityDecisionsListOptions {
    /// Filter by user ID
    pub user_id: Option<String>,
    /// Filter by data dock ID
    pub data_dock_id: Option<uuid::Uuid>,
    /// Filter by resource path prefix
    pub resource_path: Option<String>,
    /// Filter by decision (allow/deny)
    pub decision: Option<String>,
    /// Start timestamp (ISO 8601). Defaults to 7 days before `to` (or now)
    pub from: Option<String>,
    /// End timestamp (ISO 8601)
    pub to: Option<String>,
    /// Maximum results (default 100)
    pub limit: Option<i64>,
    /// Pagination offset
    pub offset: Option<i64>,
}

impl AuditLogsSecurityDecisionsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            user_id: None,
            data_dock_id: None,
            resource_path: None,
            decision: None,
            from: None,
            to: None,
            limit: None,
            offset: None,
        }
    }

    /// Sets the `user_id` query parameter.
    #[must_use]
    pub fn user_id(mut self, user_id: impl Into<String>) -> Self {
        self.user_id = Some(user_id.into());
        self
    }

    /// Sets the `user_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_user_id(mut self, user_id: Option<String>) -> Self {
        self.user_id = user_id;
        self
    }

    /// Sets the `data_dock_id` query parameter.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
        self
    }

    /// Sets the `data_dock_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_data_dock_id(mut self, data_dock_id: Option<uuid::Uuid>) -> Self {
        self.data_dock_id = data_dock_id;
        self
    }

    /// Sets the `resource_path` query parameter.
    #[must_use]
    pub fn resource_path(mut self, resource_path: impl Into<String>) -> Self {
        self.resource_path = Some(resource_path.into());
        self
    }

    /// Sets the `resource_path` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_path(mut self, resource_path: Option<String>) -> Self {
        self.resource_path = resource_path;
        self
    }

    /// Sets the `decision` query parameter.
    #[must_use]
    pub fn decision(mut self, decision: impl Into<String>) -> Self {
        self.decision = Some(decision.into());
        self
    }

    /// Sets the `decision` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_decision(mut self, decision: Option<String>) -> Self {
        self.decision = decision;
        self
    }

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<String>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `from` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_from(mut self, from: Option<String>) -> Self {
        self.from = from;
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<String>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `to` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_to(mut self, to: Option<String>) -> Self {
        self.to = to;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }

    /// Sets the `offset` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_offset(mut self, offset: Option<i64>) -> Self {
        self.offset = offset;
        self
    }
}

/// Query and header parameters of [`AuditLogsSecurityDecisions::retrieve_summary`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct AuditLogsSecurityDecisionsRetrieveSummaryOptions {
    /// Start timestamp (ISO 8601)
    pub from: String,
    /// End timestamp (ISO 8601)
    pub to: String,
}

impl AuditLogsSecurityDecisionsRetrieveSummaryOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(from: impl Into<String>, to: impl Into<String>) -> Self {
        Self {
            from: from.into(),
            to: to.into(),
        }
    }
}

/// The audit logs security decisions API, from
/// [`AuditLogs::security_decisions`](crate::api::AuditLogs::security_decisions).
#[derive(Clone)]
pub struct AuditLogsSecurityDecisions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AuditLogsSecurityDecisions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AuditLogsSecurityDecisions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AuditLogsSecurityDecisions {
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

    fn list_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuditLogsSecurityDecisionsListOptions>>,
    ) -> crate::api::Call<crate::models::ListSecurityDecisionsResponse> {
        let AuditLogsSecurityDecisionsListOptions {
            user_id,
            data_dock_id,
            resource_path,
            decision,
            from,
            to,
            limit,
            offset,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/audit-logs/security-decisions",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("user_id", user_id)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_optional_query_param("resource_path", resource_path)
        .with_optional_query_param("decision", decision)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Query security decision audit logs.
    ///
    /// `GET /api/v1/orgs/{organization_id}/audit-logs/security-decisions`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`SecurityDecisionLogResponse`](crate::models::SecurityDecisionLogResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuditLogsSecurityDecisionsListOptions>>,
    ) -> crate::api::PageCall<
        crate::models::ListSecurityDecisionsResponse,
        crate::models::SecurityDecisionLogResponse,
    > {
        static WALK: crate::api::pagination::Walk<AuditLogsSecurityDecisionsListOptions> =
            crate::api::pagination::Walk::Offset {
                get: |options| options.offset,
                set: |options, position| options.offset = Some(position),
            };
        let this = self.clone();
        let call = move |options: AuditLogsSecurityDecisionsListOptions| {
            this.list_request(organization_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::AUDIT_LOGS_SECURITY_DECISIONS_LIST,
            call,
        )
    }

    /// Get security decision summary statistics.
    ///
    /// `GET /api/v1/orgs/{organization_id}/audit-logs/security-decisions/summary`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_summary(
        &self,
        organization_id: uuid::Uuid,
        options: AuditLogsSecurityDecisionsRetrieveSummaryOptions,
    ) -> crate::api::Call<crate::models::SecuritySummaryResponse> {
        let AuditLogsSecurityDecisionsRetrieveSummaryOptions { from, to } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/audit-logs/security-decisions/summary",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_query_param("from", &from)
        .with_query_param("to", &to)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
