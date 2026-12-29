// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`KafkaTopicsLiveTopics::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct KafkaTopicsLiveTopicsListOptions {
    /// The `page` query parameter.
    pub page: Option<i64>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `search` query parameter.
    pub search: Option<String>,
    /// Lists the platform's reserved topics too (always `internal: true`).
    pub include_internal: Option<bool>,
}

impl KafkaTopicsLiveTopicsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            search: None,
            include_internal: None,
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

    /// Sets the `include_internal` query parameter.
    #[must_use]
    pub fn include_internal(mut self, include_internal: impl Into<bool>) -> Self {
        self.include_internal = Some(include_internal.into());
        self
    }

    /// Sets the `include_internal` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_include_internal(mut self, include_internal: Option<bool>) -> Self {
        self.include_internal = include_internal;
        self
    }
}

/// The kafka topics live topics API, from
/// [`KafkaTopics::live_topics`](crate::api::KafkaTopics::live_topics).
#[derive(Clone)]
pub struct KafkaTopicsLiveTopics {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaTopicsLiveTopics {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaTopicsLiveTopics")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaTopicsLiveTopics {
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
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<KafkaTopicsLiveTopicsListOptions>>,
    ) -> crate::api::Call<crate::models::KafkaLiveTopicsPage> {
        let KafkaTopicsLiveTopicsListOptions {
            page,
            limit,
            search,
            include_internal,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/live-topics",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_optional_query_param("include_internal", include_internal)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The topics on the broker merged with the console's records, with their drift. Reserved
    /// topics are listed only with `include_internal`. A broker that is stopped or sleeping gives
    /// the console's rows only, `drift: unknown`.
    ///
    /// `GET /api/v1/kafka-services/{kafka_service_id}/live-topics`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`KafkaLiveTopic`](crate::models::KafkaLiveTopic) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<KafkaTopicsLiveTopicsListOptions>>,
    ) -> crate::api::PageCall<crate::models::KafkaLiveTopicsPage, crate::models::KafkaLiveTopic>
    {
        static WALK: crate::api::pagination::Walk<KafkaTopicsLiveTopicsListOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: KafkaTopicsLiveTopicsListOptions| {
            this.list_request(kafka_service_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::KAFKA_TOPICS_LIVE_TOPICS_LIST,
            call,
        )
    }

    /// Puts an unmanaged topic of the broker under management, with the partitions, replication
    /// factor and dynamic configs it has now. The topic is never reverted and never deleted with
    /// its record (`deletionPolicy: unmanage`).
    ///
    /// `POST /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/adopt`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 500, 503).
    pub fn adopt(
        &self,
        kafka_service_id: uuid::Uuid,
        topic_name: &str,
    ) -> crate::api::Call<crate::models::KafkaHfTopicResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/adopt",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("topic_name", topic_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every config of a live topic, defaults included. Sensitive values are never returned.
    ///
    /// `GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/configs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500, 503).
    pub fn list_configs(
        &self,
        kafka_service_id: uuid::Uuid,
        topic_name: &str,
    ) -> crate::api::Call<crate::models::KafkaTopicConfigsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/configs",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("topic_name", topic_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
