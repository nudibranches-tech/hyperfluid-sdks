// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`AuditLogs::get_audit_logs_handler`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct AuditLogsGetAuditLogsHandlerOptions {
    /// Organization ID (required)
    pub organization_id: uuid::Uuid,
    /// Filter by event type
    pub event_type: Option<AuditLogEventType>,
    /// Filter by data-dock type
    pub data_dock_type: Option<DataDockType>,
    /// Filter by data-dock ID
    pub data_dock_id: Option<uuid::Uuid>,
    /// Actor, as a console user id (not an OIDC subject)
    pub user_id: Option<uuid::Uuid>,
    /// Start of the time window (ISO 8601)
    pub start_date: Option<String>,
    /// End of the time window (ISO 8601)
    pub end_date: Option<String>,
    /// Filter to one targeted resource id
    pub resource_id: Option<String>,
    /// Drill through to one Trino query's raw decisions; reads bronze, so only within its retention window
    pub query_id: Option<String>,
    /// Zero-based page index (default 0)
    pub page: Option<i64>,
    /// Page size (default 50, clamped to 1..=200)
    pub limit: Option<i64>,
}

impl AuditLogsGetAuditLogsHandlerOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(organization_id: impl Into<uuid::Uuid>) -> Self {
        Self {
            organization_id: organization_id.into(),
            event_type: None,
            data_dock_type: None,
            data_dock_id: None,
            user_id: None,
            start_date: None,
            end_date: None,
            resource_id: None,
            query_id: None,
            page: None,
            limit: None,
        }
    }

    /// Sets the `event_type` query parameter.
    #[must_use]
    pub fn event_type(mut self, event_type: impl Into<AuditLogEventType>) -> Self {
        self.event_type = Some(event_type.into());
        self
    }

    /// Sets the `data_dock_type` query parameter.
    #[must_use]
    pub fn data_dock_type(mut self, data_dock_type: impl Into<DataDockType>) -> Self {
        self.data_dock_type = Some(data_dock_type.into());
        self
    }

    /// Sets the `data_dock_id` query parameter.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
        self
    }

    /// Sets the `user_id` query parameter.
    #[must_use]
    pub fn user_id(mut self, user_id: impl Into<uuid::Uuid>) -> Self {
        self.user_id = Some(user_id.into());
        self
    }

    /// Sets the `start_date` query parameter.
    #[must_use]
    pub fn start_date(mut self, start_date: impl Into<String>) -> Self {
        self.start_date = Some(start_date.into());
        self
    }

    /// Sets the `end_date` query parameter.
    #[must_use]
    pub fn end_date(mut self, end_date: impl Into<String>) -> Self {
        self.end_date = Some(end_date.into());
        self
    }

    /// Sets the `resource_id` query parameter.
    #[must_use]
    pub fn resource_id(mut self, resource_id: impl Into<String>) -> Self {
        self.resource_id = Some(resource_id.into());
        self
    }

    /// Sets the `query_id` query parameter.
    #[must_use]
    pub fn query_id(mut self, query_id: impl Into<String>) -> Self {
        self.query_id = Some(query_id.into());
        self
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }
}

/// Query and header parameters of [`AuditLogs::get_audit_log_handler`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuditLogsGetAuditLogHandlerOptions {
    /// `query` or `event`; anything else is a 400
    pub kind: Option<String>,
    /// `trino` | `s3-gateway` | `console` | a data-dock type; unknown matches nothing, empty is a 400
    pub source: Option<String>,
    /// Actor, as a console user id (not an OIDC subject)
    pub user_id: Option<uuid::Uuid>,
    /// Actor, as a console service_accounts id; ignored if `user_id` is also set
    pub service_account_id: Option<uuid::Uuid>,
    /// Actor: all of the platform's own provisioned clients in this org; ignored if `user_id` or `service_account_id` is set
    pub platform: Option<bool>,
    /// Start of the time window (ISO 8601)
    pub from: Option<String>,
    /// End of the time window (ISO 8601)
    pub to: Option<String>,
    /// Zero-based page index (default 0)
    pub page: Option<i64>,
    /// Page size (default 50, clamped to 1..=200)
    pub limit: Option<i64>,
}

impl AuditLogsGetAuditLogHandlerOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: None,
            source: None,
            user_id: None,
            service_account_id: None,
            platform: None,
            from: None,
            to: None,
            page: None,
            limit: None,
        }
    }

    /// Sets the `kind` query parameter.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<String>) -> Self {
        self.kind = Some(kind.into());
        self
    }

    /// Sets the `source` query parameter.
    #[must_use]
    pub fn source(mut self, source: impl Into<String>) -> Self {
        self.source = Some(source.into());
        self
    }

    /// Sets the `user_id` query parameter.
    #[must_use]
    pub fn user_id(mut self, user_id: impl Into<uuid::Uuid>) -> Self {
        self.user_id = Some(user_id.into());
        self
    }

    /// Sets the `service_account_id` query parameter.
    #[must_use]
    pub fn service_account_id(mut self, service_account_id: impl Into<uuid::Uuid>) -> Self {
        self.service_account_id = Some(service_account_id.into());
        self
    }

    /// Sets the `platform` query parameter.
    #[must_use]
    pub fn platform(mut self, platform: impl Into<bool>) -> Self {
        self.platform = Some(platform.into());
        self
    }

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<String>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<String>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }
}

/// Query and header parameters of [`AuditLogs::retrieve_live`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuditLogsRetrieveLiveOptions {
    /// `trino` | `s3-gateway` | `console` | a data-dock type; unknown matches nothing, empty is a 400
    pub source: Option<String>,
    /// Actor, as a console user id (not an OIDC subject)
    pub user_id: Option<uuid::Uuid>,
    /// Actor, as a console service_accounts id; ignored if `user_id` is also set
    pub service_account_id: Option<uuid::Uuid>,
    /// Actor: all of the platform's own provisioned clients in this org; ignored if `user_id` or `service_account_id` is set
    pub platform: Option<bool>,
    /// Newest rows to return (default 100, clamped to 1..=200)
    pub limit: Option<i64>,
}

impl AuditLogsRetrieveLiveOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            source: None,
            user_id: None,
            service_account_id: None,
            platform: None,
            limit: None,
        }
    }

    /// Sets the `source` query parameter.
    #[must_use]
    pub fn source(mut self, source: impl Into<String>) -> Self {
        self.source = Some(source.into());
        self
    }

    /// Sets the `user_id` query parameter.
    #[must_use]
    pub fn user_id(mut self, user_id: impl Into<uuid::Uuid>) -> Self {
        self.user_id = Some(user_id.into());
        self
    }

    /// Sets the `service_account_id` query parameter.
    #[must_use]
    pub fn service_account_id(mut self, service_account_id: impl Into<uuid::Uuid>) -> Self {
        self.service_account_id = Some(service_account_id.into());
        self
    }

    /// Sets the `platform` query parameter.
    #[must_use]
    pub fn platform(mut self, platform: impl Into<bool>) -> Self {
        self.platform = Some(platform.into());
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }
}

/// Query and header parameters of [`AuditLogs::list_security_decisions`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuditLogsListSecurityDecisionsOptions {
    /// Filter by user ID
    pub user_id: Option<String>,
    /// Filter by data dock ID
    pub data_dock_id: Option<uuid::Uuid>,
    /// Filter by resource path prefix
    pub resource_path: Option<String>,
    /// Filter by decision (allow/deny)
    pub decision: Option<String>,
    /// Start timestamp (ISO 8601)
    pub from: Option<String>,
    /// End timestamp (ISO 8601)
    pub to: Option<String>,
    /// Maximum results (default 100)
    pub limit: Option<i64>,
    /// Pagination offset
    pub offset: Option<i64>,
}

impl AuditLogsListSecurityDecisionsOptions {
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

    /// Sets the `data_dock_id` query parameter.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
        self
    }

    /// Sets the `resource_path` query parameter.
    #[must_use]
    pub fn resource_path(mut self, resource_path: impl Into<String>) -> Self {
        self.resource_path = Some(resource_path.into());
        self
    }

    /// Sets the `decision` query parameter.
    #[must_use]
    pub fn decision(mut self, decision: impl Into<String>) -> Self {
        self.decision = Some(decision.into());
        self
    }

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<String>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<String>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }
}

/// Query and header parameters of [`AuditLogs::retrieve_security_decisions_summary`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct AuditLogsRetrieveSecurityDecisionsSummaryOptions {
    /// Start timestamp (ISO 8601)
    pub from: String,
    /// End timestamp (ISO 8601)
    pub to: String,
}

impl AuditLogsRetrieveSecurityDecisionsSummaryOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(from: impl Into<String>, to: impl Into<String>) -> Self {
        Self {
            from: from.into(),
            to: to.into(),
        }
    }
}

/// The audit logs API, from the client's
/// [`audit_logs`](crate::api::Hyperfluid::audit_logs).
#[derive(Clone)]
pub struct AuditLogs {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AuditLogs {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AuditLogs")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AuditLogs {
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

    /// List audit-log entries for an organization.
    ///
    /// `GET /api/v1/audit-logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn get_audit_logs_handler(
        &self,
        options: AuditLogsGetAuditLogsHandlerOptions,
    ) -> crate::api::Call<crate::models::PaginatedResponseListAuditLogItem> {
        let AuditLogsGetAuditLogsHandlerOptions {
            organization_id,
            event_type,
            data_dock_type,
            data_dock_id,
            user_id,
            start_date,
            end_date,
            resource_id,
            query_id,
            page,
            limit,
        } = options;

        crate::request::Request::new(http::Method::GET, "/api/v1/audit-logs")
            .with_query_param("organization_id", &organization_id)
            .with_optional_query_param("event_type", event_type)
            .with_optional_query_param("data_dock_type", data_dock_type)
            .with_optional_query_param("data_dock_id", data_dock_id)
            .with_optional_query_param("user_id", user_id)
            .with_optional_query_param("start_date", start_date)
            .with_optional_query_param("end_date", end_date)
            .with_optional_query_param("resource_id", resource_id)
            .with_optional_query_param("query_id", query_id)
            .with_optional_query_param("page", page)
            .with_optional_query_param("limit", limit)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Every item of [`Self::get_audit_logs_handler`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn get_audit_logs_handler_iter(
        &self,
        options: AuditLogsGetAuditLogsHandlerOptions,
    ) -> crate::api::Paginator<
        crate::models::PaginatedResponseListAuditLogItem,
        crate::models::PaginatedResponseListAuditLogItemDataItem,
    > {
        static WALK: crate::api::pagination::Walk<AuditLogsGetAuditLogsHandlerOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: AuditLogsGetAuditLogsHandlerOptions| {
            this.get_audit_logs_handler(options)
        };
        crate::api::Paginator::new(
            options,
            WALK,
            crate::api::pages::AUDIT_LOGS_GET_AUDIT_LOGS_HANDLER,
            call,
        )
    }

    /// List the unified audit log for an organization.
    ///
    /// `GET /api/v1/orgs/{organization_id}/audit-log`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn get_audit_log_handler(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuditLogsGetAuditLogHandlerOptions>>,
    ) -> crate::api::Call<crate::models::PaginatedResponseAuditEntry> {
        let AuditLogsGetAuditLogHandlerOptions {
            kind,
            source,
            user_id,
            service_account_id,
            platform,
            from,
            to,
            page,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/audit-log",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("kind", kind)
        .with_optional_query_param("source", source)
        .with_optional_query_param("user_id", user_id)
        .with_optional_query_param("service_account_id", service_account_id)
        .with_optional_query_param("platform", platform)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every item of [`Self::get_audit_log_handler`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn get_audit_log_handler_iter(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuditLogsGetAuditLogHandlerOptions>>,
    ) -> crate::api::Paginator<
        crate::models::PaginatedResponseAuditEntry,
        crate::models::PaginatedResponseAuditEntryDataItem,
    > {
        static WALK: crate::api::pagination::Walk<AuditLogsGetAuditLogHandlerOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: AuditLogsGetAuditLogHandlerOptions| {
            this.get_audit_log_handler(organization_id.clone(), options)
        };
        crate::api::Paginator::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::AUDIT_LOGS_GET_AUDIT_LOG_HANDLER,
            call,
        )
    }

    /// How far the durable audit log has been rolled up.
    ///
    /// `GET /api/v1/orgs/{organization_id}/audit-log/freshness`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_freshness(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AuditLogFreshness> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/audit-log/freshness",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The live tail of the audit log: raw decisions not yet rolled up into the durable log.
    ///
    /// `GET /api/v1/orgs/{organization_id}/audit-log/live`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn retrieve_live(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuditLogsRetrieveLiveOptions>>,
    ) -> crate::api::Call<crate::models::LiveAuditLog> {
        let AuditLogsRetrieveLiveOptions {
            source,
            user_id,
            service_account_id,
            platform,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/audit-log/live",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("source", source)
        .with_optional_query_param("user_id", user_id)
        .with_optional_query_param("service_account_id", service_account_id)
        .with_optional_query_param("platform", platform)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Query security decision audit logs.
    ///
    /// `GET /api/v1/orgs/{organization_id}/audit-logs/security-decisions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_security_decisions(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuditLogsListSecurityDecisionsOptions>>,
    ) -> crate::api::Call<crate::models::ListSecurityDecisionsResponse> {
        let AuditLogsListSecurityDecisionsOptions {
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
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

    /// Every item of [`Self::list_security_decisions`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn list_security_decisions_iter(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuditLogsListSecurityDecisionsOptions>>,
    ) -> crate::api::Paginator<
        crate::models::ListSecurityDecisionsResponse,
        crate::models::SecurityDecisionLogResponse,
    > {
        static WALK: crate::api::pagination::Walk<AuditLogsListSecurityDecisionsOptions> =
            crate::api::pagination::Walk::Offset {
                get: |options| options.offset,
                set: |options, position| options.offset = Some(position),
            };
        let this = self.clone();
        let call = move |options: AuditLogsListSecurityDecisionsOptions| {
            this.list_security_decisions(organization_id.clone(), options)
        };
        crate::api::Paginator::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::AUDIT_LOGS_LIST_SECURITY_DECISIONS,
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
    pub fn retrieve_security_decisions_summary(
        &self,
        organization_id: uuid::Uuid,
        options: AuditLogsRetrieveSecurityDecisionsSummaryOptions,
    ) -> crate::api::Call<crate::models::SecuritySummaryResponse> {
        let AuditLogsRetrieveSecurityDecisionsSummaryOptions { from, to } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/audit-logs/security-decisions/summary",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_query_param("from", &from)
        .with_query_param("to", &to)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
