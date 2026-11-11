// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The iceberg create schema API, from the client's
/// [`iceberg_create_schema`](crate::api::Hyperfluid::iceberg_create_schema).
#[derive(Clone)]
pub struct IcebergCreateSchema {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for IcebergCreateSchema {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("IcebergCreateSchema")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl IcebergCreateSchema {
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

    /// `POST /api/v1/data-containers/iceberg/{data_container_id}/schemas`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_data_container_iceberg_schema(
        &self,
        data_container_id: uuid::Uuid,
        create_medallion_schema_request: crate::models::CreateMedallionSchemaRequest,
    ) -> crate::api::Call<crate::models::IcebergSchemaMetadata> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-containers/iceberg/{data_container_id}/schemas",
        )
        .with_styled_path_param("data_container_id", data_container_id, "simple", false)
        .with_body_param(create_medallion_schema_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
