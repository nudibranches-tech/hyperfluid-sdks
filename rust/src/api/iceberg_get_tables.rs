// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The iceberg get tables API, from the client's
/// [`iceberg_get_tables`](crate::api::Hyperfluid::iceberg_get_tables).
#[derive(Clone)]
pub struct IcebergGetTables {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for IcebergGetTables {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("IcebergGetTables")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl IcebergGetTables {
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

    /// `GET /api/v1/data-containers/iceberg/{data_container_id}/tables`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_data_container_iceberg_tables(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::IcebergTableResponseData>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/iceberg/{data_container_id}/tables",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
