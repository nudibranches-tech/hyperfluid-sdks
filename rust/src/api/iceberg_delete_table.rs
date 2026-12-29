// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The iceberg delete table API, from the client's
/// [`iceberg_delete_table`](crate::api::Hyperfluid::iceberg_delete_table).
#[derive(Clone)]
pub struct IcebergDeleteTable {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for IcebergDeleteTable {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("IcebergDeleteTable")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl IcebergDeleteTable {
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

    /// Drops an Iceberg table and its declaration.
    ///
    /// Runs with the caller's own privileges: a refused drop changes nothing.
    ///
    /// `DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn delete_data_container_iceberg_schema_table(
        &self,
        data_container_id: uuid::Uuid,
        schema_name: &str,
        table_name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}")

        .with_styled_path_param("data_container_id", data_container_id, "simple", false)
            .with_path_param("schema_name", schema_name)
            .with_path_param("table_name", table_name)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
