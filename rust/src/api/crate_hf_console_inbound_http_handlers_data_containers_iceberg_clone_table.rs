// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The crate hf console inbound http handlers data containers iceberg clone table API, from the client's
/// [`crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table`](crate::api::Hyperfluid::crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table).
#[derive(Clone)]
pub struct CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable {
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

    /// `POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn tables_clone_data_container_iceberg(
        &self,
        data_container_id: uuid::Uuid,
        clone_iceberg_table_request_body: crate::models::CloneIcebergTableRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-containers/iceberg/{data_container_id}/tables/clone",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_body_param(clone_iceberg_table_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
