// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The kafka schemas API, from the client's
/// [`kafka_schemas`](crate::api::Hyperfluid::kafka_schemas).
#[derive(Clone)]
pub struct KafkaSchemas {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaSchemas {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaSchemas")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaSchemas {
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

    /// The schemas API, with the options of this one.
    #[must_use]
    pub fn schemas(&self) -> super::KafkaSchemasSchemas {
        super::KafkaSchemasSchemas::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 503).
    pub fn list_kafka_service_live_topic_schemas(
        &self,
        kafka_service_id: uuid::Uuid,
        topic_name: &str,
    ) -> crate::api::Call<crate::models::KafkaTopicSchemasResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("topic_name", topic_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
