// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`KafkaTopics::list_kafka_service_topics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct KafkaTopicsListKafkaServiceTopicsOptions {
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `offset` query parameter.
    pub offset: Option<i64>,
}

impl KafkaTopicsListKafkaServiceTopicsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            offset: None,
        }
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

/// The kafka topics API, from the client's
/// [`kafka_topics`](crate::api::Hyperfluid::kafka_topics).
#[derive(Clone)]
pub struct KafkaTopics {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaTopics {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaTopics")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaTopics {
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

    /// `GET /api/v1/kafka-services/{kafka_service_id}/topics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_kafka_service_topics(
        &self,
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<KafkaTopicsListKafkaServiceTopicsOptions>>,
    ) -> crate::api::Call<Vec<crate::models::KafkaHfTopicResponse>> {
        let KafkaTopicsListKafkaServiceTopicsOptions { limit, offset } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/topics",
        )
        .with_styled_path_param("kafka_service_id", &kafka_service_id, "simple", false)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/kafka-services/{kafka_service_id}/topics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn create_kafka_service_topic(
        &self,
        kafka_service_id: uuid::Uuid,
        create_kafka_hf_topic_request: crate::models::CreateKafkaHfTopicRequest,
    ) -> crate::api::Call<crate::models::KafkaHfTopicResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-services/{kafka_service_id}/topics",
        )
        .with_styled_path_param("kafka_service_id", &kafka_service_id, "simple", false)
        .with_body_param(create_kafka_hf_topic_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_kafka_service_topic(
        &self,
        kafka_service_id: uuid::Uuid,
        topic_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaHfTopicResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}",
        )
        .with_styled_path_param("kafka_service_id", &kafka_service_id, "simple", false)
        .with_styled_path_param("topic_id", &topic_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_kafka_service_topic(
        &self,
        kafka_service_id: uuid::Uuid,
        topic_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}",
        )
        .with_styled_path_param("kafka_service_id", &kafka_service_id, "simple", false)
        .with_styled_path_param("topic_id", &topic_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_kafka_service_topic(
        &self,
        kafka_service_id: uuid::Uuid,
        topic_id: uuid::Uuid,
        update_kafka_hf_topic_request: crate::models::UpdateKafkaHfTopicRequest,
    ) -> crate::api::Call<crate::models::KafkaHfTopicResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}",
        )
        .with_styled_path_param("kafka_service_id", &kafka_service_id, "simple", false)
        .with_styled_path_param("topic_id", &topic_id, "simple", false)
        .with_body_param(update_kafka_hf_topic_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
