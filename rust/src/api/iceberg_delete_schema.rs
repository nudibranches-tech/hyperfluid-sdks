// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The iceberg delete schema API, from the client's
/// [`iceberg_delete_schema`](crate::api::Hyperfluid::iceberg_delete_schema).
#[derive(Clone)]
pub struct IcebergDeleteSchema {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for IcebergDeleteSchema {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("IcebergDeleteSchema")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl IcebergDeleteSchema {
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

    /// `DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn delete_data_container_iceberg_schema(
        &self,
        data_container_id: uuid::Uuid,
        schema_name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}",
        )
        .with_styled_path_param("data_container_id", data_container_id, "simple", false)
        .with_path_param("schema_name", schema_name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
