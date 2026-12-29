// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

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

    /// The live topics API, with the options of this one.
    #[must_use]
    pub fn live_topics(&self) -> super::KafkaTopicsLiveTopics {
        super::KafkaTopicsLiveTopics::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The topics API, with the options of this one.
    #[must_use]
    pub fn topics(&self) -> super::KafkaTopicsTopics {
        super::KafkaTopicsTopics::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The cluster as the broker reports it. A broker that is stopped or sleeping answers 200 with
    /// `reachability` set and the console's own counts.
    ///
    /// `GET /api/v1/kafka-services/{kafka_service_id}/broker`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_kafka_service_broker(
        &self,
        kafka_service_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaBrokerOverview> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/broker",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
