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

    /// Drops an Iceberg table and removes every trace of it the console owns:
    /// the Trino table itself, the declarative `TrinoTable` CRD (when the table
    /// was declared rather than ad-hoc) and the DB metadata row.
    ///
    /// Addressed by `(schema_name, table_name)` rather than a UUID because the
    /// list endpoint synthesizes rows for CRD-declared tables that have no DB
    /// row yet — those carry a nil id and would be undeletable by id.
    ///
    /// The `DROP TABLE` runs first, as the user, so Trino/OPA enforce the
    /// caller's own privileges and a permission failure aborts before anything
    /// is unwound. The CRD is force-removed afterwards: its finalizer only
    /// drops the table when `reclaimPolicy: Delete`, and the table is already
    /// gone by then either way.
    ///
    /// That ordering is deliberate but not atomic: if the CRD removal fails
    /// after the DROP succeeded, the declaration outlives the table and the
    /// operator's drift reconciler recreates it *empty* within one
    /// `DRIFT_CHECK_INTERVAL`. The error message says so, because the user has
    /// to delete the `TrinoTable` object to make it stick. The reverse order
    /// would be worse: a caller whom OPA then refuses would have stripped the
    /// declaration off a table that is still standing, turning a governed table
    /// into an unmanaged one without ever holding the privilege to drop it.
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

        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
            .with_path_param("schema_name", schema_name)
            .with_path_param("table_name", table_name)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
