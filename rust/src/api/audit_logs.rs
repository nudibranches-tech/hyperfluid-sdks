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
    /// Start of the time window (ISO 8601). Defaults to 7 days before `end_date` (or now); the response's `window_start` says what was applied
    pub start_date: Option<String>,
    /// End of the time window (ISO 8601)
    pub end_date: Option<String>,
    /// Filter to one targeted resource id
    pub resource_id: Option<String>,
    /// Drill through to one Trino query's raw decisions; reads bronze, so only within its retention window
    pub query_id: Option<String>,
    /// The `next_cursor` of the previous page, unchanged; omit for the newest page
    pub cursor: Option<String>,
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
            cursor: None,
            limit: None,
        }
    }

    /// Sets the `event_type` query parameter.
    #[must_use]
    pub fn event_type(mut self, event_type: impl Into<AuditLogEventType>) -> Self {
        self.event_type = Some(event_type.into());
        self
    }

    /// Sets the `event_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_event_type(mut self, event_type: Option<AuditLogEventType>) -> Self {
        self.event_type = event_type;
        self
    }

    /// Sets the `data_dock_type` query parameter.
    #[must_use]
    pub fn data_dock_type(mut self, data_dock_type: impl Into<DataDockType>) -> Self {
        self.data_dock_type = Some(data_dock_type.into());
        self
    }

    /// Sets the `data_dock_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_data_dock_type(mut self, data_dock_type: Option<DataDockType>) -> Self {
        self.data_dock_type = data_dock_type;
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

    /// Sets the `user_id` query parameter.
    #[must_use]
    pub fn user_id(mut self, user_id: impl Into<uuid::Uuid>) -> Self {
        self.user_id = Some(user_id.into());
        self
    }

    /// Sets the `user_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_user_id(mut self, user_id: Option<uuid::Uuid>) -> Self {
        self.user_id = user_id;
        self
    }

    /// Sets the `start_date` query parameter.
    #[must_use]
    pub fn start_date(mut self, start_date: impl Into<String>) -> Self {
        self.start_date = Some(start_date.into());
        self
    }

    /// Sets the `start_date` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_start_date(mut self, start_date: Option<String>) -> Self {
        self.start_date = start_date;
        self
    }

    /// Sets the `end_date` query parameter.
    #[must_use]
    pub fn end_date(mut self, end_date: impl Into<String>) -> Self {
        self.end_date = Some(end_date.into());
        self
    }

    /// Sets the `end_date` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_end_date(mut self, end_date: Option<String>) -> Self {
        self.end_date = end_date;
        self
    }

    /// Sets the `resource_id` query parameter.
    #[must_use]
    pub fn resource_id(mut self, resource_id: impl Into<String>) -> Self {
        self.resource_id = Some(resource_id.into());
        self
    }

    /// Sets the `resource_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_id(mut self, resource_id: Option<String>) -> Self {
        self.resource_id = resource_id;
        self
    }

    /// Sets the `query_id` query parameter.
    #[must_use]
    pub fn query_id(mut self, query_id: impl Into<String>) -> Self {
        self.query_id = Some(query_id.into());
        self
    }

    /// Sets the `query_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_query_id(mut self, query_id: Option<String>) -> Self {
        self.query_id = query_id;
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
    /// Only rows of this event type; any type but `data_dock_opa_evaluation` excludes query rows
    pub event_type: Option<AuditLogEventType>,
    /// Only object-storage gateway decisions served over this protocol (`s3` or `sftp`)
    pub protocol: Option<AuditLogProtocol>,
    /// Only SFTP session events and SFTP decisions of this login (as recorded, verified or not); empty is a 400
    pub login: Option<String>,
    /// Only SFTP session events and SFTP decisions of this session; empty is a 400
    pub session_id: Option<String>,
    /// Start of the time window (ISO 8601). Defaults to 7 days before `to` (or now); the response's `window_start` says what was applied
    pub from: Option<String>,
    /// End of the time window (ISO 8601)
    pub to: Option<String>,
    /// The `next_cursor` of the previous page, unchanged; omit for the newest page
    pub cursor: Option<String>,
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
            event_type: None,
            protocol: None,
            login: None,
            session_id: None,
            from: None,
            to: None,
            cursor: None,
            limit: None,
        }
    }

    /// Sets the `kind` query parameter.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<String>) -> Self {
        self.kind = Some(kind.into());
        self
    }

    /// Sets the `kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_kind(mut self, kind: Option<String>) -> Self {
        self.kind = kind;
        self
    }

    /// Sets the `source` query parameter.
    #[must_use]
    pub fn source(mut self, source: impl Into<String>) -> Self {
        self.source = Some(source.into());
        self
    }

    /// Sets the `source` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_source(mut self, source: Option<String>) -> Self {
        self.source = source;
        self
    }

    /// Sets the `user_id` query parameter.
    #[must_use]
    pub fn user_id(mut self, user_id: impl Into<uuid::Uuid>) -> Self {
        self.user_id = Some(user_id.into());
        self
    }

    /// Sets the `user_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_user_id(mut self, user_id: Option<uuid::Uuid>) -> Self {
        self.user_id = user_id;
        self
    }

    /// Sets the `service_account_id` query parameter.
    #[must_use]
    pub fn service_account_id(mut self, service_account_id: impl Into<uuid::Uuid>) -> Self {
        self.service_account_id = Some(service_account_id.into());
        self
    }

    /// Sets the `service_account_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_service_account_id(mut self, service_account_id: Option<uuid::Uuid>) -> Self {
        self.service_account_id = service_account_id;
        self
    }

    /// Sets the `platform` query parameter.
    #[must_use]
    pub fn platform(mut self, platform: impl Into<bool>) -> Self {
        self.platform = Some(platform.into());
        self
    }

    /// Sets the `platform` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_platform(mut self, platform: Option<bool>) -> Self {
        self.platform = platform;
        self
    }

    /// Sets the `event_type` query parameter.
    #[must_use]
    pub fn event_type(mut self, event_type: impl Into<AuditLogEventType>) -> Self {
        self.event_type = Some(event_type.into());
        self
    }

    /// Sets the `event_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_event_type(mut self, event_type: Option<AuditLogEventType>) -> Self {
        self.event_type = event_type;
        self
    }

    /// Sets the `protocol` query parameter.
    #[must_use]
    pub fn protocol(mut self, protocol: impl Into<AuditLogProtocol>) -> Self {
        self.protocol = Some(protocol.into());
        self
    }

    /// Sets the `protocol` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_protocol(mut self, protocol: Option<AuditLogProtocol>) -> Self {
        self.protocol = protocol;
        self
    }

    /// Sets the `login` query parameter.
    #[must_use]
    pub fn login(mut self, login: impl Into<String>) -> Self {
        self.login = Some(login.into());
        self
    }

    /// Sets the `login` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_login(mut self, login: Option<String>) -> Self {
        self.login = login;
        self
    }

    /// Sets the `session_id` query parameter.
    #[must_use]
    pub fn session_id(mut self, session_id: impl Into<String>) -> Self {
        self.session_id = Some(session_id.into());
        self
    }

    /// Sets the `session_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_session_id(mut self, session_id: Option<String>) -> Self {
        self.session_id = session_id;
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

    /// Sets the `source` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_source(mut self, source: Option<String>) -> Self {
        self.source = source;
        self
    }

    /// Sets the `user_id` query parameter.
    #[must_use]
    pub fn user_id(mut self, user_id: impl Into<uuid::Uuid>) -> Self {
        self.user_id = Some(user_id.into());
        self
    }

    /// Sets the `user_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_user_id(mut self, user_id: Option<uuid::Uuid>) -> Self {
        self.user_id = user_id;
        self
    }

    /// Sets the `service_account_id` query parameter.
    #[must_use]
    pub fn service_account_id(mut self, service_account_id: impl Into<uuid::Uuid>) -> Self {
        self.service_account_id = Some(service_account_id.into());
        self
    }

    /// Sets the `service_account_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_service_account_id(mut self, service_account_id: Option<uuid::Uuid>) -> Self {
        self.service_account_id = service_account_id;
        self
    }

    /// Sets the `platform` query parameter.
    #[must_use]
    pub fn platform(mut self, platform: impl Into<bool>) -> Self {
        self.platform = Some(platform.into());
        self
    }

    /// Sets the `platform` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_platform(mut self, platform: Option<bool>) -> Self {
        self.platform = platform;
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

    /// The security decisions API, with the options of this one.
    #[must_use]
    pub fn security_decisions(&self) -> super::AuditLogsSecurityDecisions {
        super::AuditLogsSecurityDecisions::new(self.cfg.clone()).with_options(self.options.clone())
    }

    fn get_audit_logs_handler_request(
        &self,
        options: AuditLogsGetAuditLogsHandlerOptions,
    ) -> crate::api::Call<crate::models::AuditLogPageListAuditLogItem> {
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
            cursor,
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
            .with_optional_query_param("cursor", cursor)
            .with_optional_query_param("limit", limit)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// List audit-log entries for an organization.
    ///
    /// `GET /api/v1/audit-logs`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`AuditLogPageListAuditLogItemDataItem`](crate::models::AuditLogPageListAuditLogItemDataItem) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn get_audit_logs_handler(
        &self,
        options: AuditLogsGetAuditLogsHandlerOptions,
    ) -> crate::api::PageCall<
        crate::models::AuditLogPageListAuditLogItem,
        crate::models::AuditLogPageListAuditLogItemDataItem,
    > {
        static WALK: crate::api::pagination::Walk<AuditLogsGetAuditLogsHandlerOptions> =
            crate::api::pagination::Walk::Cursor {
                get: |options| options.cursor.clone(),
                set: |options, cursor| options.cursor = Some(cursor),
                before: None,
            };
        let this = self.clone();
        let call = move |options: AuditLogsGetAuditLogsHandlerOptions| {
            this.get_audit_logs_handler_request(options)
        };
        crate::api::PageCall::new(
            options,
            WALK,
            crate::api::pages::AUDIT_LOGS_GET_AUDIT_LOGS_HANDLER,
            call,
        )
    }

    fn get_audit_log_handler_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuditLogsGetAuditLogHandlerOptions>>,
    ) -> crate::api::Call<crate::models::AuditLogPageAuditEntry> {
        let AuditLogsGetAuditLogHandlerOptions {
            kind,
            source,
            user_id,
            service_account_id,
            platform,
            event_type,
            protocol,
            login,
            session_id,
            from,
            to,
            cursor,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/audit-log",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("kind", kind)
        .with_optional_query_param("source", source)
        .with_optional_query_param("user_id", user_id)
        .with_optional_query_param("service_account_id", service_account_id)
        .with_optional_query_param("platform", platform)
        .with_optional_query_param("event_type", event_type)
        .with_optional_query_param("protocol", protocol)
        .with_optional_query_param("login", login)
        .with_optional_query_param("session_id", session_id)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("cursor", cursor)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// List the unified audit log for an organization.
    ///
    /// `GET /api/v1/orgs/{organization_id}/audit-log`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`AuditLogPageAuditEntryDataItem`](crate::models::AuditLogPageAuditEntryDataItem) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn get_audit_log_handler(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuditLogsGetAuditLogHandlerOptions>>,
    ) -> crate::api::PageCall<
        crate::models::AuditLogPageAuditEntry,
        crate::models::AuditLogPageAuditEntryDataItem,
    > {
        static WALK: crate::api::pagination::Walk<AuditLogsGetAuditLogHandlerOptions> =
            crate::api::pagination::Walk::Cursor {
                get: |options| options.cursor.clone(),
                set: |options, cursor| options.cursor = Some(cursor),
                before: None,
            };
        let this = self.clone();
        let call = move |options: AuditLogsGetAuditLogHandlerOptions| {
            this.get_audit_log_handler_request(organization_id.clone(), options)
        };
        crate::api::PageCall::new(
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("source", source)
        .with_optional_query_param("user_id", user_id)
        .with_optional_query_param("service_account_id", service_account_id)
        .with_optional_query_param("platform", platform)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
