// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`KafkaMessages::list_kafka_service_live_topic_messages`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct KafkaMessagesListKafkaServiceLiveTopicMessagesOptions {
    /// One partition; absent reads every partition.
    pub partition: Option<i32>,
    /// The `from` query parameter.
    pub from: KafkaReadFrom,
    /// With `from=offset`.
    pub offset: Option<i64>,
    /// With `from=timestamp`, in milliseconds since the Unix epoch.
    pub timestamp_ms: Option<i64>,
    /// Most messages returned: 50 by default, at most 500.
    pub limit: Option<i32>,
    /// Most bytes returned: 1 MiB by default, at most 4 MiB.
    pub max_bytes: Option<i32>,
    /// Defaults to `auto`.
    pub decode: Option<KafkaDecodeMode>,
}

impl KafkaMessagesListKafkaServiceLiveTopicMessagesOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(from: impl Into<KafkaReadFrom>) -> Self {
        Self {
            partition: None,
            from: from.into(),
            offset: None,
            timestamp_ms: None,
            limit: None,
            max_bytes: None,
            decode: None,
        }
    }

    /// Sets the `partition` query parameter.
    #[must_use]
    pub fn partition(mut self, partition: impl Into<i32>) -> Self {
        self.partition = Some(partition.into());
        self
    }

    /// Sets the `partition` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_partition(mut self, partition: Option<i32>) -> Self {
        self.partition = partition;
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

    /// Sets the `timestamp_ms` query parameter.
    #[must_use]
    pub fn timestamp_ms(mut self, timestamp_ms: impl Into<i64>) -> Self {
        self.timestamp_ms = Some(timestamp_ms.into());
        self
    }

    /// Sets the `timestamp_ms` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_timestamp_ms(mut self, timestamp_ms: Option<i64>) -> Self {
        self.timestamp_ms = timestamp_ms;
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

    /// Sets the `max_bytes` query parameter.
    #[must_use]
    pub fn max_bytes(mut self, max_bytes: impl Into<i32>) -> Self {
        self.max_bytes = Some(max_bytes.into());
        self
    }

    /// Sets the `max_bytes` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_max_bytes(mut self, max_bytes: Option<i32>) -> Self {
        self.max_bytes = max_bytes;
        self
    }

    /// Sets the `decode` query parameter.
    #[must_use]
    pub fn decode(mut self, decode: impl Into<KafkaDecodeMode>) -> Self {
        self.decode = Some(decode.into());
        self
    }

    /// Sets the `decode` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_decode(mut self, decode: Option<KafkaDecodeMode>) -> Self {
        self.decode = decode;
        self
    }
}

/// The kafka messages API, from the client's
/// [`kafka_messages`](crate::api::Hyperfluid::kafka_messages).
#[derive(Clone)]
pub struct KafkaMessages {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaMessages {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaMessages")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaMessages {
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

    fn list_kafka_service_live_topic_messages_request(
        &self,
        kafka_service_id: uuid::Uuid,
        topic_name: &str,
        options: KafkaMessagesListKafkaServiceLiveTopicMessagesOptions,
    ) -> crate::api::Call<crate::models::KafkaMessagesPage> {
        let KafkaMessagesListKafkaServiceLiveTopicMessagesOptions {
            partition,
            from,
            offset,
            timestamp_ms,
            limit,
            max_bytes,
            decode,
        } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/messages",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("topic_name", topic_name)
        .with_optional_query_param("partition", partition)
        .with_query_param("from", &from)
        .with_optional_query_param("offset", offset)
        .with_optional_query_param("timestamp_ms", timestamp_ms)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("max_bytes", max_bytes)
        .with_optional_query_param("decode", decode)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Reads records of a topic without joining a consumer group and without committing.
    ///
    /// `GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/messages`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`KafkaMessage`](crate::models::KafkaMessage) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 503).
    pub fn list_kafka_service_live_topic_messages(
        &self,
        kafka_service_id: uuid::Uuid,
        topic_name: &str,
        options: KafkaMessagesListKafkaServiceLiveTopicMessagesOptions,
    ) -> crate::api::PageCall<crate::models::KafkaMessagesPage, crate::models::KafkaMessage> {
        static WALK: crate::api::pagination::Walk<
            KafkaMessagesListKafkaServiceLiveTopicMessagesOptions,
        > = crate::api::pagination::Walk::Offset {
            get: |options| options.offset,
            set: |options, position| options.offset = Some(position),
        };
        let topic_name = topic_name.to_string();
        let this = self.clone();
        let call = move |options: KafkaMessagesListKafkaServiceLiveTopicMessagesOptions| {
            this.list_kafka_service_live_topic_messages_request(
                kafka_service_id.clone(),
                &topic_name,
                options,
            )
        };
        crate::api::PageCall::new(
            options,
            WALK,
            crate::api::pages::KAFKA_MESSAGES_LIST_KAFKA_SERVICE_LIVE_TOPIC_MESSAGES,
            call,
        )
    }

    /// Produces one test record to a topic.
    ///
    /// `POST /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/messages`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 413, 422, 503).
    pub fn create_kafka_service_live_topic_message(
        &self,
        kafka_service_id: uuid::Uuid,
        topic_name: &str,
        produce_kafka_message_request: crate::models::ProduceKafkaMessageRequest,
    ) -> crate::api::Call<crate::models::ProduceKafkaMessageResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/messages",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("topic_name", topic_name)
        .with_body_param(produce_kafka_message_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
