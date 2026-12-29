// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`KafkaConsumerGroups::list_kafka_service_consumer_groups`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions {
    /// The `page` query parameter.
    pub page: Option<i64>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `search` query parameter.
    pub search: Option<String>,
}

impl KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions {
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

/// The kafka consumer groups API, from the client's
/// [`kafka_consumer_groups`](crate::api::Hyperfluid::kafka_consumer_groups).
#[derive(Clone)]
pub struct KafkaConsumerGroups {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaConsumerGroups {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaConsumerGroups")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaConsumerGroups {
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

    fn list_kafka_service_consumer_groups_request(
        &self,
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions>>,
    ) -> crate::api::Call<crate::models::KafkaConsumerGroupsPage> {
        let KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions {
            page,
            limit,
            search,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/consumer-groups",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`KafkaConsumerGroupSummary`](crate::models::KafkaConsumerGroupSummary) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_kafka_service_consumer_groups(
        &self,
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions>>,
    ) -> crate::api::PageCall<
        crate::models::KafkaConsumerGroupsPage,
        crate::models::KafkaConsumerGroupSummary,
    > {
        static WALK: crate::api::pagination::Walk<
            KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions,
        > = crate::api::pagination::Walk::Page {
            first: 0,
            get: |options| options.page,
            set: |options, position| options.page = Some(position),
        };
        let this = self.clone();
        let call = move |options: KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions| {
            this.list_kafka_service_consumer_groups_request(kafka_service_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::KAFKA_CONSUMER_GROUPS_LIST_KAFKA_SERVICE_CONSUMER_GROUPS,
            call,
        )
    }

    /// `GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn retrieve_kafka_service_consumer_group(
        &self,
        kafka_service_id: uuid::Uuid,
        group_id: &str,
    ) -> crate::api::Call<crate::models::KafkaConsumerGroupDetail> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("group_id", group_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 503).
    pub fn delete_kafka_service_consumer_group(
        &self,
        kafka_service_id: uuid::Uuid,
        group_id: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("group_id", group_id)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 503).
    pub fn offsets_reset_kafka_service_consumer_group(
        &self,
        kafka_service_id: uuid::Uuid,
        group_id: &str,
        reset_kafka_consumer_group_offsets_request: crate::models::ResetKafkaConsumerGroupOffsetsRequest,
    ) -> crate::api::Call<crate::models::ResetKafkaConsumerGroupOffsetsResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("group_id", group_id)
        .with_body_param(reset_kafka_consumer_group_offsets_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
