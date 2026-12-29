// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The kafka services rebalance API, from
/// [`KafkaServices::rebalance`](crate::api::KafkaServices::rebalance).
#[derive(Clone)]
pub struct KafkaServicesRebalance {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaServicesRebalance {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaServicesRebalance")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaServicesRebalance {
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

    /// `GET /api/v1/kafka-services/{kafka_service_id}/rebalance`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        kafka_service_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaRebalanceResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/rebalance",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/kafka-services/{kafka_service_id}/rebalance`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn create(
        &self,
        kafka_service_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaRebalanceResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-services/{kafka_service_id}/rebalance",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 500).
    pub fn approve(
        &self,
        kafka_service_id: uuid::Uuid,
        approve_kafka_rebalance_request: crate::models::ApproveKafkaRebalanceRequest,
    ) -> crate::api::Call<crate::models::KafkaRebalanceResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-services/{kafka_service_id}/rebalance/approve",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_body_param(approve_kafka_rebalance_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
