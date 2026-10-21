// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The iceberg get table columns API, from the client's
/// [`iceberg_get_table_columns`](crate::api::Hyperfluid::iceberg_get_table_columns).
#[derive(Clone)]
pub struct IcebergGetTableColumns {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for IcebergGetTableColumns {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("IcebergGetTableColumns")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl IcebergGetTableColumns {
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

    /// Returns the live column definitions for a Trino table, formatted so the
    /// "Adopt as CRD" UI flow can prefill its editor and POST straight into the
    /// structured `create_table` endpoint. Lives separately from `get_tables` so
    /// the expensive per-column introspection isn't paid on every list refresh.
    ///
    /// `GET /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}/columns`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_data_container_iceberg_schema_table_columns(
        &self,
        data_container_id: uuid::Uuid,
        schema_name: &str,
        table_name: &str,
    ) -> crate::api::Call<Vec<crate::models::IcebergColumnDefinition>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}/columns")

        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
            .with_path_param("schema_name", schema_name)
            .with_path_param("table_name", table_name)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
