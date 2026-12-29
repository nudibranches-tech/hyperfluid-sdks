// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`KafkaReplication::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct KafkaReplicationListOptions {
    /// Zero-based page (default 0).
    pub page: Option<i64>,
    /// Page size, 1 to 200 (default 50).
    pub limit: Option<i64>,
    /// Case-insensitive match on the replication name.
    pub search: Option<String>,
}

impl KafkaReplicationListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            search: None,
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
}

/// The kafka replication API, from the client's
/// [`kafka_replication`](crate::api::Hyperfluid::kafka_replication).
#[derive(Clone)]
pub struct KafkaReplication {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaReplication {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaReplication")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaReplication {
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

    /// `GET /api/v1/kafka-replications/{replication_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        replication_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaHfReplicationResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-replications/{replication_id}",
        )
        .with_styled_path_param("replication_id", replication_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/kafka-replications/{replication_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(&self, replication_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/kafka-replications/{replication_id}",
        )
        .with_styled_path_param("replication_id", replication_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/kafka-replications/{replication_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422).
    pub fn update(
        &self,
        replication_id: uuid::Uuid,
        update_kafka_hf_replication_request: crate::models::UpdateKafkaHfReplicationRequest,
    ) -> crate::api::Call<crate::models::KafkaHfReplicationResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/kafka-replications/{replication_id}",
        )
        .with_styled_path_param("replication_id", replication_id, "simple", false)
        .with_body_param(update_kafka_hf_replication_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_request(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<KafkaReplicationListOptions>>,
    ) -> crate::api::Call<crate::models::KafkaHfReplicationsPage> {
        let KafkaReplicationListOptions {
            page,
            limit,
            search,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`KafkaHfReplicationResponse`](crate::models::KafkaHfReplicationResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<KafkaReplicationListOptions>>,
    ) -> crate::api::PageCall<
        crate::models::KafkaHfReplicationsPage,
        crate::models::KafkaHfReplicationResponse,
    > {
        static WALK: crate::api::pagination::Walk<KafkaReplicationListOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: KafkaReplicationListOptions| {
            this.list_request(org_id.clone(), harbor_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::KAFKA_REPLICATION_LIST,
            call,
        )
    }

    /// `POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422).
    pub fn create(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_kafka_hf_replication_request: crate::models::CreateKafkaHfReplicationRequest,
    ) -> crate::api::Call<crate::models::KafkaHfReplicationResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_kafka_hf_replication_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
