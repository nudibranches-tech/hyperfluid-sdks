// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The kafka schemas schemas subjects API, from
/// [`KafkaSchemasSchemas::subjects`](crate::api::KafkaSchemasSchemas::subjects).
#[derive(Clone)]
pub struct KafkaSchemasSchemasSubjects {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaSchemasSchemasSubjects {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaSchemasSchemasSubjects")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaSchemasSchemasSubjects {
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

    /// `GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn list(
        &self,
        kafka_service_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaSchemaSubjectsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 503).
    pub fn update_compatibility(
        &self,
        kafka_service_id: uuid::Uuid,
        subject: &str,
        set_kafka_schema_compatibility_request: crate::models::SetKafkaSchemaCompatibilityRequest,
    ) -> crate::api::Call<crate::models::KafkaSchemaCompatibilityResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("subject", subject)
        .with_body_param(set_kafka_schema_compatibility_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 503).
    pub fn check_kafka_compatibility(
        &self,
        kafka_service_id: uuid::Uuid,
        subject: &str,
        check_kafka_schema_compatibility_request: crate::models::CheckKafkaSchemaCompatibilityRequest,
    ) -> crate::api::Call<crate::models::KafkaSchemaCompatibilityCheckResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check")

        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
            .with_path_param("subject", subject)
            .with_body_param(check_kafka_schema_compatibility_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 503).
    pub fn list_versions(
        &self,
        kafka_service_id: uuid::Uuid,
        subject: &str,
    ) -> crate::api::Call<crate::models::KafkaSchemaVersionsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("subject", subject)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 503).
    pub fn create_version(
        &self,
        kafka_service_id: uuid::Uuid,
        subject: &str,
        register_kafka_schema_request: crate::models::RegisterKafkaSchemaRequest,
    ) -> crate::api::Call<crate::models::RegisterKafkaSchemaResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_path_param("subject", subject)
        .with_body_param(register_kafka_schema_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 503).
    pub fn retrieve_version(
        &self,
        kafka_service_id: uuid::Uuid,
        subject: &str,
        version: &str,
    ) -> crate::api::Call<crate::models::KafkaSchemaResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}")

        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
            .with_path_param("subject", subject)
            .with_path_param("version", version)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
