// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`MonitoringBifrost::list_events`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringBifrostListEventsOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
    /// Free-text search, matched case-insensitively as a substring against
    /// the raw event line (fingerprint/table/principal — whichever field the
    /// term appears in).
    pub search: Option<String>,
    /// The `protocol` query parameter.
    pub protocol: Option<BifrostProtocol>,
    /// The `status` query parameter.
    pub status: Option<BifrostEventStatus>,
    /// Opaque pagination cursor from a previous page's `next_cursor`. Absent
    /// for the first page.
    pub cursor: Option<String>,
    /// Page size, clamped to 1..=500 (default 100).
    pub limit: Option<i32>,
}

impl MonitoringBifrostListEventsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            from: None,
            to: None,
            search: None,
            protocol: None,
            status: None,
            cursor: None,
            limit: None,
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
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

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `search` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_search(mut self, search: Option<String>) -> Self {
        self.search = search;
        self
    }

    /// Sets the `protocol` query parameter.
    #[must_use]
    pub fn protocol(mut self, protocol: impl Into<BifrostProtocol>) -> Self {
        self.protocol = Some(protocol.into());
        self
    }

    /// Sets the `protocol` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_protocol(mut self, protocol: Option<BifrostProtocol>) -> Self {
        self.protocol = protocol;
        self
    }

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<BifrostEventStatus>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `status` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_status(mut self, status: Option<BifrostEventStatus>) -> Self {
        self.status = status;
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
}

/// Query and header parameters of [`MonitoringBifrost::retrieve_overview`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringBifrostRetrieveOverviewOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
}

impl MonitoringBifrostRetrieveOverviewOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            from: None,
            to: None,
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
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
}

/// Query and header parameters of [`MonitoringBifrost::list_timeseries`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct MonitoringBifrostListTimeseriesOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
    /// The `metric` query parameter.
    pub metric: TimeseriesMetric,
}

impl MonitoringBifrostListTimeseriesOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(metric: impl Into<TimeseriesMetric>) -> Self {
        Self {
            range: None,
            from: None,
            to: None,
            metric: metric.into(),
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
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
}

/// Query and header parameters of [`MonitoringBifrost::retrieve_top`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct MonitoringBifrostRetrieveTopOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
    /// The `dimension` query parameter.
    pub dimension: TopDimension,
}

impl MonitoringBifrostRetrieveTopOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(dimension: impl Into<TopDimension>) -> Self {
        Self {
            range: None,
            from: None,
            to: None,
            dimension: dimension.into(),
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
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
}

/// The monitoring bifrost API, from
/// [`Monitoring::bifrost`](crate::api::Monitoring::bifrost).
#[derive(Clone)]
pub struct MonitoringBifrost {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for MonitoringBifrost {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("MonitoringBifrost")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl MonitoringBifrost {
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

    fn list_events_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<MonitoringBifrostListEventsOptions>>,
    ) -> crate::api::Call<crate::models::BifrostEventsResponse> {
        let MonitoringBifrostListEventsOptions {
            range,
            from,
            to,
            search,
            protocol,
            status,
            cursor,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/bifrost/events",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("search", search)
        .with_optional_query_param("protocol", protocol)
        .with_optional_query_param("status", status)
        .with_optional_query_param("cursor", cursor)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get the Bifrost data-consumption audit event feed (paginated, newest
    /// first). Restricted to organization editors/admins — the per-event feed
    /// names who touched sensitive data (mirrors `get_monitoring_logs`'s gate).
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/bifrost/events`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`BifrostEventDto`](crate::models::BifrostEventDto) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404, 503, 504).
    pub fn list_events(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<MonitoringBifrostListEventsOptions>>,
    ) -> crate::api::PageCall<crate::models::BifrostEventsResponse, crate::models::BifrostEventDto>
    {
        static WALK: crate::api::pagination::Walk<MonitoringBifrostListEventsOptions> =
            crate::api::pagination::Walk::Cursor {
                get: |options| options.cursor.clone(),
                set: |options, cursor| options.cursor = Some(cursor),
                before: None,
            };
        let this = self.clone();
        let call = move |options: MonitoringBifrostListEventsOptions| {
            this.list_events_request(organization_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::MONITORING_BIFROST_LIST_EVENTS,
            call,
        )
    }

    /// Get Bifrost data-consumption KPI aggregates for an organization.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/bifrost/overview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404, 503, 504).
    pub fn retrieve_overview(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<MonitoringBifrostRetrieveOverviewOptions>>,
    ) -> crate::api::Call<crate::models::BifrostOverviewResponse> {
        let MonitoringBifrostRetrieveOverviewOptions { range, from, to } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/bifrost/overview",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get Bifrost data-consumption volume over time, broken down by protocol.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/bifrost/timeseries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404, 503, 504).
    pub fn list_timeseries(
        &self,
        organization_id: uuid::Uuid,
        options: MonitoringBifrostListTimeseriesOptions,
    ) -> crate::api::Call<crate::models::BifrostTimeseriesResponse> {
        let MonitoringBifrostListTimeseriesOptions {
            range,
            from,
            to,
            metric,
        } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/bifrost/timeseries",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_query_param("metric", &metric)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get Bifrost data-consumption top-N breakdown by table, principal,
    /// protocol, or sensitivity tier.
    ///
    /// `dimension=tier` is NOT a LogsQL grouping (Bifrost events carry no
    /// sensitivity tier — classification lives in Console/Vauban, not Bifrost):
    /// this handler runs the `table` grouping and joins each table's tier from
    /// `table_classifications_service` at read time (ADR-0022), bucketing any
    /// table with no classification row as `"unclassified"` — never fabricated.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/bifrost/top`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404, 503, 504).
    pub fn retrieve_top(
        &self,
        organization_id: uuid::Uuid,
        options: MonitoringBifrostRetrieveTopOptions,
    ) -> crate::api::Call<crate::models::BifrostTopResponse> {
        let MonitoringBifrostRetrieveTopOptions {
            range,
            from,
            to,
            dimension,
        } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/bifrost/top",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_query_param("dimension", &dimension)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
