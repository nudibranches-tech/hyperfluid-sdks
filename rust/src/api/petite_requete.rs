// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`PetiteRequete::list_harbor_tiny_query_analytics_slow_queries`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions {
    /// Trailing window: 1h, 6h, 24h, 7d, 30d (default 24h). Not combined with `from`/`to`
    pub time_range: Option<String>,
    /// Start of an explicit window, RFC 3339. Given with `to`
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window (exclusive), RFC 3339, after `from`, used as sent. `from` is fitted to the newest 30 days before it and to at least one step
    pub to: Option<chrono::DateTime<chrono::Utc>>,
    /// Filter by Data Dock
    pub data_dock_id: Option<uuid::Uuid>,
    /// Max results (default 10, max 50)
    pub limit: Option<i64>,
    /// Sort by: execution_time, peak_memory, bytes_scanned
    pub sort_by: Option<String>,
}

impl PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            time_range: None,
            from: None,
            to: None,
            data_dock_id: None,
            limit: None,
            sort_by: None,
        }
    }

    /// Sets the `time_range` query parameter.
    #[must_use]
    pub fn time_range(mut self, time_range: impl Into<String>) -> Self {
        self.time_range = Some(time_range.into());
        self
    }

    /// Sets the `time_range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_time_range(mut self, time_range: Option<String>) -> Self {
        self.time_range = time_range;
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

    /// Sets the `sort_by` query parameter.
    #[must_use]
    pub fn sort_by(mut self, sort_by: impl Into<String>) -> Self {
        self.sort_by = Some(sort_by.into());
        self
    }

    /// Sets the `sort_by` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort_by(mut self, sort_by: Option<String>) -> Self {
        self.sort_by = sort_by;
        self
    }
}

/// Query and header parameters of [`PetiteRequete::retrieve_harbor_tiny_query_analytics_summary`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions {
    /// Trailing window: 1h, 6h, 24h, 7d, 30d (default 24h). Not combined with `from`/`to`
    pub time_range: Option<String>,
    /// Start of an explicit window, RFC 3339. Given with `to`
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window (exclusive), RFC 3339, after `from`, used as sent. `from` is fitted to the newest 30 days before it and to at least one step
    pub to: Option<chrono::DateTime<chrono::Utc>>,
    /// Filter by Data Dock
    pub data_dock_id: Option<uuid::Uuid>,
}

impl PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            time_range: None,
            from: None,
            to: None,
            data_dock_id: None,
        }
    }

    /// Sets the `time_range` query parameter.
    #[must_use]
    pub fn time_range(mut self, time_range: impl Into<String>) -> Self {
        self.time_range = Some(time_range.into());
        self
    }

    /// Sets the `time_range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_time_range(mut self, time_range: Option<String>) -> Self {
        self.time_range = time_range;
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
}

/// Query and header parameters of [`PetiteRequete::list_harbor_tiny_query_analytics_trends`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions {
    /// Trailing window: 1h, 6h, 24h, 7d, 30d (default 24h). Not combined with `from`/`to`
    pub time_range: Option<String>,
    /// Start of an explicit window, RFC 3339. Given with `to`
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window (exclusive), RFC 3339, after `from`, used as sent. `from` is fitted to the newest 30 days before it and to at least one step
    pub to: Option<chrono::DateTime<chrono::Utc>>,
    /// Filter by Data Dock
    pub data_dock_id: Option<uuid::Uuid>,
}

impl PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            time_range: None,
            from: None,
            to: None,
            data_dock_id: None,
        }
    }

    /// Sets the `time_range` query parameter.
    #[must_use]
    pub fn time_range(mut self, time_range: impl Into<String>) -> Self {
        self.time_range = Some(time_range.into());
        self
    }

    /// Sets the `time_range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_time_range(mut self, time_range: Option<String>) -> Self {
        self.time_range = time_range;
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
}

/// Query and header parameters of [`PetiteRequete::list_harbor_tiny_query_history`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteListHarborTinyQueryHistoryOptions {
    /// Filter by Data Dock
    pub data_dock_id: Option<uuid::Uuid>,
    /// Filter: running, completed, failed, cancelled
    pub status: Option<String>,
    /// Filter: SELECT, INSERT, CTAS, DDL
    pub statement_type: Option<String>,
    /// Search in SQL text
    pub search: Option<String>,
    /// Scope to one scheduled query's run history (org-wide, not limited to the caller's own runs)
    pub scheduled_query_id: Option<uuid::Uuid>,
    /// Column to order by. Absent: newest run first (`created_at` descending).
    pub sort: Option<QueryHistorySort>,
    /// Sort direction; ignored without `sort`. Defaults to asc.
    pub dir: Option<SortDir>,
    /// Page number (default 0)
    pub page: Option<i64>,
    /// Items per page (default 50, max 200)
    pub per_page: Option<i64>,
}

impl PetiteRequeteListHarborTinyQueryHistoryOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            data_dock_id: None,
            status: None,
            statement_type: None,
            search: None,
            scheduled_query_id: None,
            sort: None,
            dir: None,
            page: None,
            per_page: None,
        }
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

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<String>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `status` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_status(mut self, status: Option<String>) -> Self {
        self.status = status;
        self
    }

    /// Sets the `statement_type` query parameter.
    #[must_use]
    pub fn statement_type(mut self, statement_type: impl Into<String>) -> Self {
        self.statement_type = Some(statement_type.into());
        self
    }

    /// Sets the `statement_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_statement_type(mut self, statement_type: Option<String>) -> Self {
        self.statement_type = statement_type;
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

    /// Sets the `scheduled_query_id` query parameter.
    #[must_use]
    pub fn scheduled_query_id(mut self, scheduled_query_id: impl Into<uuid::Uuid>) -> Self {
        self.scheduled_query_id = Some(scheduled_query_id.into());
        self
    }

    /// Sets the `scheduled_query_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scheduled_query_id(mut self, scheduled_query_id: Option<uuid::Uuid>) -> Self {
        self.scheduled_query_id = scheduled_query_id;
        self
    }

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<QueryHistorySort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<QueryHistorySort>) -> Self {
        self.sort = sort;
        self
    }

    /// Sets the `dir` query parameter.
    #[must_use]
    pub fn dir(mut self, dir: impl Into<SortDir>) -> Self {
        self.dir = Some(dir.into());
        self
    }

    /// Sets the `dir` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_dir(mut self, dir: Option<SortDir>) -> Self {
        self.dir = dir;
        self
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_page(mut self, page: Option<i64>) -> Self {
        self.page = page;
        self
    }

    /// Sets the `per_page` query parameter.
    #[must_use]
    pub fn per_page(mut self, per_page: impl Into<i64>) -> Self {
        self.per_page = Some(per_page.into());
        self
    }

    /// Sets the `per_page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_per_page(mut self, per_page: Option<i64>) -> Self {
        self.per_page = per_page;
        self
    }
}

/// Query and header parameters of [`PetiteRequete::list_harbor_tiny_query_queries`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteListHarborTinyQueryQueriesOptions {
    /// Filter by Data Dock
    pub data_dock_id: Option<uuid::Uuid>,
    /// Filter: private or team
    pub visibility: Option<String>,
    /// Search in title/description
    pub search: Option<String>,
    /// Only my queries
    pub mine: Option<bool>,
    /// true: only scheduled queries, false: only unscheduled ones
    pub scheduled: Option<bool>,
    /// true: only queries failing 3+ runs in a row
    pub failing: Option<bool>,
    /// true: only paused schedules, false: only live ones
    pub suspended: Option<bool>,
    /// true: only schedules that have never attempted a run
    pub never_run: Option<bool>,
    /// Column to order by. Absent defaults to updated_at descending.
    pub sort: Option<SavedQuerySort>,
    /// Sort direction; ignored without `sort`. Defaults to asc.
    pub dir: Option<SortDir>,
    /// Zero-based page index. Absent defaults to the first page.
    pub page: Option<i64>,
    /// Page size, clamped to [1, 200]. Absent defaults to 50.
    pub limit: Option<i64>,
    /// Keep only the rows carrying at least one of these tags. Repeat the
    /// parameter for several (`?tags=a&tags=b`). Absent, or only empty
    /// values: no tag filter.
    pub tags: Option<Vec<String>>,
}

impl PetiteRequeteListHarborTinyQueryQueriesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            data_dock_id: None,
            visibility: None,
            search: None,
            mine: None,
            scheduled: None,
            failing: None,
            suspended: None,
            never_run: None,
            sort: None,
            dir: None,
            page: None,
            limit: None,
            tags: None,
        }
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

    /// Sets the `visibility` query parameter.
    #[must_use]
    pub fn visibility(mut self, visibility: impl Into<String>) -> Self {
        self.visibility = Some(visibility.into());
        self
    }

    /// Sets the `visibility` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_visibility(mut self, visibility: Option<String>) -> Self {
        self.visibility = visibility;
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

    /// Sets the `mine` query parameter.
    #[must_use]
    pub fn mine(mut self, mine: impl Into<bool>) -> Self {
        self.mine = Some(mine.into());
        self
    }

    /// Sets the `mine` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_mine(mut self, mine: Option<bool>) -> Self {
        self.mine = mine;
        self
    }

    /// Sets the `scheduled` query parameter.
    #[must_use]
    pub fn scheduled(mut self, scheduled: impl Into<bool>) -> Self {
        self.scheduled = Some(scheduled.into());
        self
    }

    /// Sets the `scheduled` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scheduled(mut self, scheduled: Option<bool>) -> Self {
        self.scheduled = scheduled;
        self
    }

    /// Sets the `failing` query parameter.
    #[must_use]
    pub fn failing(mut self, failing: impl Into<bool>) -> Self {
        self.failing = Some(failing.into());
        self
    }

    /// Sets the `failing` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_failing(mut self, failing: Option<bool>) -> Self {
        self.failing = failing;
        self
    }

    /// Sets the `suspended` query parameter.
    #[must_use]
    pub fn suspended(mut self, suspended: impl Into<bool>) -> Self {
        self.suspended = Some(suspended.into());
        self
    }

    /// Sets the `suspended` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_suspended(mut self, suspended: Option<bool>) -> Self {
        self.suspended = suspended;
        self
    }

    /// Sets the `never_run` query parameter.
    #[must_use]
    pub fn never_run(mut self, never_run: impl Into<bool>) -> Self {
        self.never_run = Some(never_run.into());
        self
    }

    /// Sets the `never_run` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_never_run(mut self, never_run: Option<bool>) -> Self {
        self.never_run = never_run;
        self
    }

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<SavedQuerySort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<SavedQuerySort>) -> Self {
        self.sort = sort;
        self
    }

    /// Sets the `dir` query parameter.
    #[must_use]
    pub fn dir(mut self, dir: impl Into<SortDir>) -> Self {
        self.dir = Some(dir.into());
        self
    }

    /// Sets the `dir` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_dir(mut self, dir: Option<SortDir>) -> Self {
        self.dir = dir;
        self
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_page(mut self, page: Option<i64>) -> Self {
        self.page = page;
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

    /// Sets the `tags` query parameter.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets the `tags` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tags(mut self, tags: Option<Vec<String>>) -> Self {
        self.tags = tags;
        self
    }
}

/// Query and header parameters of [`PetiteRequete::list_harbor_tiny_query_queries_tags`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteListHarborTinyQueryQueriesTagsOptions {
    /// The list's view: true for the scheduled queries' tags, false for the unscheduled ones'. Absent: both.
    pub scheduled: Option<bool>,
}

impl PetiteRequeteListHarborTinyQueryQueriesTagsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { scheduled: None }
    }

    /// Sets the `scheduled` query parameter.
    #[must_use]
    pub fn scheduled(mut self, scheduled: impl Into<bool>) -> Self {
        self.scheduled = Some(scheduled.into());
        self
    }

    /// Sets the `scheduled` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scheduled(mut self, scheduled: Option<bool>) -> Self {
        self.scheduled = scheduled;
        self
    }
}

/// Query and header parameters of [`PetiteRequete::retrieve_tiny_query_result`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteRetrieveTinyQueryResultOptions {
    /// Row offset (default 0)
    pub offset: Option<i64>,
    /// Number of rows (default 500)
    pub limit: Option<i64>,
}

impl PetiteRequeteRetrieveTinyQueryResultOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            offset: None,
            limit: None,
        }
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

/// Query and header parameters of [`PetiteRequete::retrieve_tiny_query_run`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteRetrieveTinyQueryRunOptions {
    /// Seconds to wait for the run to finish before answering `running`
    /// (0 to 30, default 0).
    pub wait_seconds: Option<i64>,
}

impl PetiteRequeteRetrieveTinyQueryRunOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { wait_seconds: None }
    }

    /// Sets the `wait_seconds` query parameter.
    #[must_use]
    pub fn wait_seconds(mut self, wait_seconds: impl Into<i64>) -> Self {
        self.wait_seconds = Some(wait_seconds.into());
        self
    }

    /// Sets the `wait_seconds` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_wait_seconds(mut self, wait_seconds: Option<i64>) -> Self {
        self.wait_seconds = wait_seconds;
        self
    }
}

/// Query and header parameters of [`PetiteRequete::retrieve_tiny_query_schema`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteRetrieveTinyQuerySchemaOptions {
    /// Re-introspect the cluster instead of serving the cached schema.
    ///
    /// This is what the schema browser's refresh button sends. Absent or
    /// `false` is the normal path and answers from cache while it is warm.
    pub refresh: Option<bool>,
}

impl PetiteRequeteRetrieveTinyQuerySchemaOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { refresh: None }
    }

    /// Sets the `refresh` query parameter.
    #[must_use]
    pub fn refresh(mut self, refresh: impl Into<bool>) -> Self {
        self.refresh = Some(refresh.into());
        self
    }

    /// Sets the `refresh` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_refresh(mut self, refresh: Option<bool>) -> Self {
        self.refresh = refresh;
        self
    }
}

/// The petite requete API, from the client's
/// [`petite_requete`](crate::api::Hyperfluid::petite_requete).
#[derive(Clone)]
pub struct PetiteRequete {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for PetiteRequete {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("PetiteRequete")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl PetiteRequete {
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

    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn list_harbor_tiny_query_analytics_slow_queries(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions>>,
    ) -> crate::api::Call<Vec<crate::models::QueryHistoryEntry>> {
        let PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions {
            time_range,
            from,
            to,
            data_dock_id,
            limit,
            sort_by,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("time_range", time_range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("sort_by", sort_by)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn retrieve_harbor_tiny_query_analytics_summary(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions>>,
    ) -> crate::api::Call<crate::models::AnalyticsSummary> {
        let PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions {
            time_range,
            from,
            to,
            data_dock_id,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/analytics/summary",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("time_range", time_range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn list_harbor_tiny_query_analytics_trends(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions>>,
    ) -> crate::api::Call<crate::models::AnalyticsTrends> {
        let PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions {
            time_range,
            from,
            to,
            data_dock_id,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/analytics/trends",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("time_range", time_range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_harbor_tiny_query_history_request(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryHistoryOptions>>,
    ) -> crate::api::Call<crate::models::QueryHistoryPage> {
        let PetiteRequeteListHarborTinyQueryHistoryOptions {
            data_dock_id,
            status,
            statement_type,
            search,
            scheduled_query_id,
            sort,
            dir,
            page,
            per_page,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/history",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_optional_query_param("status", status)
        .with_optional_query_param("statement_type", statement_type)
        .with_optional_query_param("search", search)
        .with_optional_query_param("scheduled_query_id", scheduled_query_id)
        .with_optional_query_param("sort", sort)
        .with_optional_query_param("dir", dir)
        .with_optional_query_param("page", page)
        .with_optional_query_param("per_page", per_page)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/history`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`QueryHistoryEntry`](crate::models::QueryHistoryEntry) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_harbor_tiny_query_history(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryHistoryOptions>>,
    ) -> crate::api::PageCall<crate::models::QueryHistoryPage, crate::models::QueryHistoryEntry>
    {
        static WALK: crate::api::pagination::Walk<PetiteRequeteListHarborTinyQueryHistoryOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: PetiteRequeteListHarborTinyQueryHistoryOptions| {
            this.list_harbor_tiny_query_history_request(harbor_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::PETITE_REQUETE_LIST_HARBOR_TINY_QUERY_HISTORY,
            call,
        )
    }

    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/limits`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_harbor_tiny_query_limits(
        &self,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::TinyQueryLimitsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/limits",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_harbor_tiny_query_queries_request(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryQueriesOptions>>,
    ) -> crate::api::Call<crate::models::SavedQueriesPage> {
        let PetiteRequeteListHarborTinyQueryQueriesOptions {
            data_dock_id,
            visibility,
            search,
            mine,
            scheduled,
            failing,
            suspended,
            never_run,
            sort,
            dir,
            page,
            limit,
            tags,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/queries",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_optional_query_param("visibility", visibility)
        .with_optional_query_param("search", search)
        .with_optional_query_param("mine", mine)
        .with_optional_query_param("scheduled", scheduled)
        .with_optional_query_param("failing", failing)
        .with_optional_query_param("suspended", suspended)
        .with_optional_query_param("never_run", never_run)
        .with_optional_query_param("sort", sort)
        .with_optional_query_param("dir", dir)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_exploded_query_param("tags", tags)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/queries`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`SavedQuery`](crate::models::SavedQuery) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_harbor_tiny_query_queries(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryQueriesOptions>>,
    ) -> crate::api::PageCall<crate::models::SavedQueriesPage, crate::models::SavedQuery> {
        static WALK: crate::api::pagination::Walk<PetiteRequeteListHarborTinyQueryQueriesOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: PetiteRequeteListHarborTinyQueryQueriesOptions| {
            this.list_harbor_tiny_query_queries_request(harbor_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::PETITE_REQUETE_LIST_HARBOR_TINY_QUERY_QUERIES,
            call,
        )
    }

    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_harbor_tiny_query_queries_tags(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryQueriesTagsOptions>>,
    ) -> crate::api::Call<crate::models::TagOptions> {
        let PetiteRequeteListHarborTinyQueryQueriesTagsOptions { scheduled } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/queries/tags",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("scheduled", scheduled)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// NL → SQL. The schema grounding is fetched with the *caller's* JWT (same
    /// trust boundary as the SQL editor and `execute_query_handler`). Unlike the
    /// dashboards copilot, the result is not restricted to SELECT — Tiny Query is
    /// a general SQL IDE — and it lands in the editor as a draft; running it is
    /// still a separate, explicit action. One repair round if the generated SQL
    /// fails schema validation (`TinyQueryService::validate_sql`, a
    /// non-executing `EXPLAIN (TYPE VALIDATE)`), so a hallucinated table/column
    /// name is corrected — or clearly still wrong — before the caller sees it,
    /// rather than silently returned.
    ///
    /// `POST /api/v1/tiny-query/copilot/generate`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn tiny_query_copilot_generate(
        &self,
        sql_copilot_request: crate::models::SqlCopilotRequest,
    ) -> crate::api::Call<crate::models::SqlCopilotResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/tiny-query/copilot/generate")
            .with_body_param(sql_copilot_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Run a query and wait for its result
    ///
    /// The request stays silent for the whole run, so a gateway idle timeout
    /// (300 s on Cilium) cuts off a longer one: start those with
    /// `POST /api/v1/tiny-query/runs` and poll instead.
    ///
    /// `POST /api/v1/tiny-query/execute`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn tiny_query_execute(
        &self,
        execute_request: crate::models::ExecuteRequest,
    ) -> crate::api::Call<crate::models::QueryResult> {
        crate::request::Request::new(http::Method::POST, "/api/v1/tiny-query/execute")
            .with_body_param(execute_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// A single run's full detail, including its (possibly truncated) output —
    /// unlike the list endpoint, which never selects `result_data` to stay light
    /// for the interactive History tab. Org-scoped, not restricted to the
    /// entry's own `user_id`: a scheduled run executes under the schedule's
    /// owner, not necessarily the viewer, and anyone who can see the scheduled
    /// query on the Data Engineering list can already see that it ran.
    ///
    /// `GET /api/v1/tiny-query/history/{history_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_tiny_query_history(
        &self,
        history_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::QueryHistoryEntry> {
        crate::request::Request::new(http::Method::GET, "/api/v1/tiny-query/history/{history_id}")
            .with_styled_path_param("history_id", history_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Cancel a running query by its history id — the `query_id` the caller sent
    /// to `/execute`, so it is known while the query runs.
    ///
    /// `POST /api/v1/tiny-query/history/{history_id}/cancel`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn cancel_tiny_query_history(&self, history_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/tiny-query/history/{history_id}/cancel",
        )
        .with_styled_path_param("history_id", history_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/tiny-query/queries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn create_tiny_query_query(
        &self,
        create_saved_query_request: crate::models::CreateSavedQueryRequest,
    ) -> crate::api::Call<crate::models::SavedQuery> {
        crate::request::Request::new(http::Method::POST, "/api/v1/tiny-query/queries")
            .with_body_param(create_saved_query_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/tiny-query/queries/{query_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_tiny_query_query(
        &self,
        query_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::SavedQuery> {
        crate::request::Request::new(http::Method::GET, "/api/v1/tiny-query/queries/{query_id}")
            .with_styled_path_param("query_id", query_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `PUT /api/v1/tiny-query/queries/{query_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_tiny_query_query(
        &self,
        query_id: uuid::Uuid,
        update_saved_query_request: crate::models::UpdateSavedQueryRequest,
    ) -> crate::api::Call<crate::models::SavedQuery> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/tiny-query/queries/{query_id}")
            .with_styled_path_param("query_id", query_id, "simple", false)
            .with_body_param(update_saved_query_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `DELETE /api/v1/tiny-query/queries/{query_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_tiny_query_query(&self, query_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/tiny-query/queries/{query_id}",
        )
        .with_styled_path_param("query_id", query_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Executes a scheduled query's SQL on demand, under the *caller's* own
    /// session (same trust boundary as `execute_query_handler`) — not the
    /// schedule owner's identity, so this never depends on the owner having
    /// granted background execution. Writes to `query_history` like any run
    /// (visible in the run-history detail view, output included) but never
    /// updates the schedule's own tracked health.
    ///
    /// `POST /api/v1/tiny-query/queries/{query_id}/run`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn run_tiny_query_query(
        &self,
        query_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::QueryResult> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/tiny-query/queries/{query_id}/run",
        )
        .with_styled_path_param("query_id", query_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/tiny-query/results/{query_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_tiny_query_result(
        &self,
        query_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteRetrieveTinyQueryResultOptions>>,
    ) -> crate::api::Call<crate::models::ResultsPage> {
        let PetiteRequeteRetrieveTinyQueryResultOptions { offset, limit } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/tiny-query/results/{query_id}")
            .with_styled_path_param("query_id", query_id, "simple", false)
            .with_optional_query_param("offset", offset)
            .with_optional_query_param("limit", limit)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Start a query run
    ///
    /// Answers at once with the run's id; poll `GET /api/v1/tiny-query/runs/{query_id}`
    /// for its outcome. Takes the same body as `POST /api/v1/tiny-query/execute`.
    ///
    /// `POST /api/v1/tiny-query/runs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create_tiny_query_run(
        &self,
        execute_request: crate::models::ExecuteRequest,
    ) -> crate::api::Call<crate::models::QueryRun> {
        crate::request::Request::new(http::Method::POST, "/api/v1/tiny-query/runs")
            .with_body_param(execute_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Poll a query run
    ///
    /// Waits up to `wait_seconds` for the run to end, then answers where it stands:
    /// `running`, `completed` with the first page of rows, or `failed` with the
    /// status and message `POST /api/v1/tiny-query/execute` would have returned.
    ///
    /// `GET /api/v1/tiny-query/runs/{query_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_tiny_query_run(
        &self,
        query_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteRetrieveTinyQueryRunOptions>>,
    ) -> crate::api::Call<crate::models::QueryRun> {
        let PetiteRequeteRetrieveTinyQueryRunOptions { wait_seconds } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/tiny-query/runs/{query_id}")
            .with_styled_path_param("query_id", query_id, "simple", false)
            .with_optional_query_param("wait_seconds", wait_seconds)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/tiny-query/schema/{data_dock_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_tiny_query_schema(
        &self,
        data_dock_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteRetrieveTinyQuerySchemaOptions>>,
    ) -> crate::api::Call<crate::models::TrinoMetadata> {
        let PetiteRequeteRetrieveTinyQuerySchemaOptions { refresh } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/tiny-query/schema/{data_dock_id}",
        )
        .with_styled_path_param("data_dock_id", data_dock_id, "simple", false)
        .with_optional_query_param("refresh", refresh)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
