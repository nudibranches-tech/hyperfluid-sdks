// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`IcebergOptimize::list_data_container_optimize_history`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct IcebergOptimizeListDataContainerOptimizeHistoryOptions {
    /// Zero-based page index (default 0).
    pub page: Option<i64>,
    /// Page size, clamped to 1–200 (default 20).
    pub limit: Option<i64>,
}

impl IcebergOptimizeListDataContainerOptimizeHistoryOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
        }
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
}

/// The iceberg optimize API, from the client's
/// [`iceberg_optimize`](crate::api::Hyperfluid::iceberg_optimize).
#[derive(Clone)]
pub struct IcebergOptimize {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for IcebergOptimize {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("IcebergOptimize")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl IcebergOptimize {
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

    /// The runs API, with the options of this one.
    #[must_use]
    pub fn runs(&self) -> super::IcebergOptimizeRuns {
        super::IcebergOptimizeRuns::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/data-containers/{data_container_id}/optimize`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_data_container_optimize(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::IcebergOptimizeConfig> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/{data_container_id}/optimize",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/data-containers/{data_container_id}/optimize`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn update_data_container_optimize(
        &self,
        data_container_id: uuid::Uuid,
        upsert_optimize_config_request: crate::models::UpsertOptimizeConfigRequest,
    ) -> crate::api::Call<crate::models::IcebergOptimizeConfig> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/data-containers/{data_container_id}/optimize",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_body_param(upsert_optimize_config_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/data-containers/{data_container_id}/optimize`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn delete_data_container_optimize(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/data-containers/{data_container_id}/optimize",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    fn list_data_container_optimize_history_request(
        &self,
        data_container_id: uuid::Uuid,
        options: impl Into<Option<IcebergOptimizeListDataContainerOptimizeHistoryOptions>>,
    ) -> crate::api::Call<crate::models::IcebergOptimizeRunsPage> {
        let IcebergOptimizeListDataContainerOptimizeHistoryOptions { page, limit } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/{data_container_id}/optimize/history",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/data-containers/{data_container_id}/optimize/history`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`IcebergOptimizeRun`](crate::models::IcebergOptimizeRun) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_data_container_optimize_history(
        &self,
        data_container_id: uuid::Uuid,
        options: impl Into<Option<IcebergOptimizeListDataContainerOptimizeHistoryOptions>>,
    ) -> crate::api::PageCall<
        crate::models::IcebergOptimizeRunsPage,
        crate::models::IcebergOptimizeRun,
    > {
        static WALK: crate::api::pagination::Walk<
            IcebergOptimizeListDataContainerOptimizeHistoryOptions,
        > = crate::api::pagination::Walk::Page {
            first: 0,
            get: |options| options.page,
            set: |options, position| options.page = Some(position),
        };
        let this = self.clone();
        let call = move |options: IcebergOptimizeListDataContainerOptimizeHistoryOptions| {
            this.list_data_container_optimize_history_request(data_container_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::ICEBERG_OPTIMIZE_LIST_DATA_CONTAINER_OPTIMIZE_HISTORY,
            call,
        )
    }

    /// Rolling outcome of this catalog's maintenance.
    ///
    /// Read from the runs the console recorded, not from the metrics store: the
    /// runner is a batch pod that is gone by the time anyone looks, so what it did
    /// is reported to us and kept rather than scraped.
    ///
    /// `GET /api/v1/data-containers/{data_container_id}/optimize/summary`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_data_container_optimize_summary(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::IcebergOptimizeSummary> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/{data_container_id}/optimize/summary",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/data-containers/{data_container_id}/optimize/trigger`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn optimize_trigger_data_container(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::IcebergOptimizeRun> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-containers/{data_container_id}/optimize/trigger",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
