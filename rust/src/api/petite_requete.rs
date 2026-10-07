// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`PetiteRequete::list_harbor_tiny_query_analytics_slow_queries`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions {
    /// Time range: 1h, 6h, 24h, 7d, 30d (default 24h)
    pub time_range: Option<String>,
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

    /// Sets the `data_dock_id` query parameter.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `sort_by` query parameter.
    #[must_use]
    pub fn sort_by(mut self, sort_by: impl Into<String>) -> Self {
        self.sort_by = Some(sort_by.into());
        self
    }
}

/// Query and header parameters of [`PetiteRequete::retrieve_harbor_tiny_query_analytics_summary`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions {
    /// Time range: 1h, 6h, 24h, 7d, 30d (default 24h)
    pub time_range: Option<String>,
    /// Filter by Data Dock
    pub data_dock_id: Option<uuid::Uuid>,
}

impl PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            time_range: None,
            data_dock_id: None,
        }
    }

    /// Sets the `time_range` query parameter.
    #[must_use]
    pub fn time_range(mut self, time_range: impl Into<String>) -> Self {
        self.time_range = Some(time_range.into());
        self
    }

    /// Sets the `data_dock_id` query parameter.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
        self
    }
}

/// Query and header parameters of [`PetiteRequete::list_harbor_tiny_query_analytics_trends`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions {
    /// Time range: 1h, 6h, 24h, 7d, 30d (default 24h)
    pub time_range: Option<String>,
    /// Filter by Data Dock
    pub data_dock_id: Option<uuid::Uuid>,
}

impl PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            time_range: None,
            data_dock_id: None,
        }
    }

    /// Sets the `time_range` query parameter.
    #[must_use]
    pub fn time_range(mut self, time_range: impl Into<String>) -> Self {
        self.time_range = Some(time_range.into());
        self
    }

    /// Sets the `data_dock_id` query parameter.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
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

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<String>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `statement_type` query parameter.
    #[must_use]
    pub fn statement_type(mut self, statement_type: impl Into<String>) -> Self {
        self.statement_type = Some(statement_type.into());
        self
    }

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `scheduled_query_id` query parameter.
    #[must_use]
    pub fn scheduled_query_id(mut self, scheduled_query_id: impl Into<uuid::Uuid>) -> Self {
        self.scheduled_query_id = Some(scheduled_query_id.into());
        self
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `per_page` query parameter.
    #[must_use]
    pub fn per_page(mut self, per_page: impl Into<i64>) -> Self {
        self.per_page = Some(per_page.into());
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
        }
    }

    /// Sets the `data_dock_id` query parameter.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
        self
    }

    /// Sets the `visibility` query parameter.
    #[must_use]
    pub fn visibility(mut self, visibility: impl Into<String>) -> Self {
        self.visibility = Some(visibility.into());
        self
    }

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `mine` query parameter.
    #[must_use]
    pub fn mine(mut self, mine: impl Into<bool>) -> Self {
        self.mine = Some(mine.into());
        self
    }

    /// Sets the `scheduled` query parameter.
    #[must_use]
    pub fn scheduled(mut self, scheduled: impl Into<bool>) -> Self {
        self.scheduled = Some(scheduled.into());
        self
    }

    /// Sets the `failing` query parameter.
    #[must_use]
    pub fn failing(mut self, failing: impl Into<bool>) -> Self {
        self.failing = Some(failing.into());
        self
    }

    /// Sets the `suspended` query parameter.
    #[must_use]
    pub fn suspended(mut self, suspended: impl Into<bool>) -> Self {
        self.suspended = Some(suspended.into());
        self
    }

    /// Sets the `never_run` query parameter.
    #[must_use]
    pub fn never_run(mut self, never_run: impl Into<bool>) -> Self {
        self.never_run = Some(never_run.into());
        self
    }

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<SavedQuerySort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `dir` query parameter.
    #[must_use]
    pub fn dir(mut self, dir: impl Into<SortDir>) -> Self {
        self.dir = Some(dir.into());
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

/// Query and header parameters of [`PetiteRequete::cancel_query_handler`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct PetiteRequeteCancelQueryHandlerOptions {
    /// Data Dock ID
    pub data_dock_id: uuid::Uuid,
}

impl PetiteRequeteCancelQueryHandlerOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(data_dock_id: impl Into<uuid::Uuid>) -> Self {
        Self {
            data_dock_id: data_dock_id.into(),
        }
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

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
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
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_harbor_tiny_query_analytics_slow_queries(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions>>,
    ) -> crate::api::Call<Vec<crate::models::QueryHistoryEntry>> {
        let PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions {
            time_range,
            data_dock_id,
            limit,
            sort_by,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_optional_query_param("time_range", time_range)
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
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_harbor_tiny_query_analytics_summary(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions>>,
    ) -> crate::api::Call<crate::models::AnalyticsSummary> {
        let PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions {
            time_range,
            data_dock_id,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/analytics/summary",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_optional_query_param("time_range", time_range)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_harbor_tiny_query_analytics_trends(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions>>,
    ) -> crate::api::Call<crate::models::AnalyticsTrends> {
        let PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions {
            time_range,
            data_dock_id,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/analytics/trends",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_optional_query_param("time_range", time_range)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/history`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_harbor_tiny_query_history(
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
            page,
            per_page,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/history",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_optional_query_param("status", status)
        .with_optional_query_param("statement_type", statement_type)
        .with_optional_query_param("search", search)
        .with_optional_query_param("scheduled_query_id", scheduled_query_id)
        .with_optional_query_param("page", page)
        .with_optional_query_param("per_page", per_page)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every item of [`Self::list_harbor_tiny_query_history`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn list_harbor_tiny_query_history_iter(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryHistoryOptions>>,
    ) -> crate::api::Paginator<crate::models::QueryHistoryPage, crate::models::QueryHistoryEntry>
    {
        static WALK: crate::api::pagination::Walk<PetiteRequeteListHarborTinyQueryHistoryOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: PetiteRequeteListHarborTinyQueryHistoryOptions| {
            this.list_harbor_tiny_query_history(harbor_id.clone(), options)
        };
        crate::api::Paginator::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::PETITE_REQUETE_LIST_HARBOR_TINY_QUERY_HISTORY,
            call,
        )
    }

    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/queries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_harbor_tiny_query_queries(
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
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/tiny-query/queries",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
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
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every item of [`Self::list_harbor_tiny_query_queries`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn list_harbor_tiny_query_queries_iter(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<PetiteRequeteListHarborTinyQueryQueriesOptions>>,
    ) -> crate::api::Paginator<crate::models::SavedQueriesPage, crate::models::SavedQuery> {
        static WALK: crate::api::pagination::Walk<PetiteRequeteListHarborTinyQueryQueriesOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: PetiteRequeteListHarborTinyQueryQueriesOptions| {
            this.list_harbor_tiny_query_queries(harbor_id.clone(), options)
        };
        crate::api::Paginator::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::PETITE_REQUETE_LIST_HARBOR_TINY_QUERY_QUERIES,
            call,
        )
    }

    /// `POST /api/v1/tiny-query/cancel/{trino_query_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn cancel_query_handler(
        &self,
        trino_query_id: &str,
        options: PetiteRequeteCancelQueryHandlerOptions,
    ) -> crate::api::Call<()> {
        let PetiteRequeteCancelQueryHandlerOptions { data_dock_id } = options;

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/tiny-query/cancel/{trino_query_id}",
        )
        .with_path_param("trino_query_id", trino_query_id)
        .with_query_param("data_dock_id", &data_dock_id)
        .with_options(&self.options)
        .empty(&self.cfg)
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

    /// `POST /api/v1/tiny-query/execute`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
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
            .with_styled_path_param("history_id", &history_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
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
            .with_styled_path_param("query_id", &query_id, "simple", false)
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
            .with_styled_path_param("query_id", &query_id, "simple", false)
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
        .with_styled_path_param("query_id", &query_id, "simple", false)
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
        .with_styled_path_param("query_id", &query_id, "simple", false)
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
            .with_styled_path_param("query_id", &query_id, "simple", false)
            .with_optional_query_param("offset", offset)
            .with_optional_query_param("limit", limit)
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
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_optional_query_param("refresh", refresh)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
