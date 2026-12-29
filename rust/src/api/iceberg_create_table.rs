// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The iceberg create table API, from the client's
/// [`iceberg_create_table`](crate::api::Hyperfluid::iceberg_create_table).
#[derive(Clone)]
pub struct IcebergCreateTable {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for IcebergCreateTable {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("IcebergCreateTable")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl IcebergCreateTable {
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

    /// `POST /api/v1/data-containers/iceberg/{data_container_id}/tables`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn create_data_container_iceberg_table(
        &self,
        data_container_id: uuid::Uuid,
        create_iceberg_table_metadata_request: crate::models::CreateIcebergTableMetadataRequest,
    ) -> crate::api::Call<crate::models::IcebergTableMetadata> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-containers/iceberg/{data_container_id}/tables",
        )
        .with_styled_path_param("data_container_id", data_container_id, "simple", false)
        .with_body_param(create_iceberg_table_metadata_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
