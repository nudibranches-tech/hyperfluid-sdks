// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The open data API, from the client's
/// [`open_data`](crate::api::Hyperfluid::open_data).
#[derive(Clone)]
pub struct OpenData {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OpenData {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OpenData")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OpenData {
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

    /// Returns the open data catalog. No auth required — this endpoint only returns
    /// static public dataset metadata (names, descriptions, column schemas, public URLs).
    /// Same pattern as `handle_get_console_config`.
    ///
    /// `GET /api/v1/open-data/catalog`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_catalog(&self) -> crate::api::Call<crate::models::OpenDataCatalogResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/open-data/catalog")
            .with_security(&[])
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Returns all registered opendata connectors with their params JSON Schema.
    /// No auth required — this is static public metadata.
    ///
    /// `GET /api/v1/opendata/connectors`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_connectors(&self) -> crate::api::Call<crate::models::ListConnectorsResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/opendata/connectors")
            .with_security(&[])
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Triggers an opendata connector ingestion by creating a Pipeline CRD.
    /// The connector identified by `connector_slug` fetches data and writes a
    /// Parquet object to the per-org Ceph RGW bucket resolved from
    /// `data_container_id`.  Requires org-editor role on the pipeline's org.
    ///
    /// `POST /api/v1/opendata/ingestions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn create_ingestion(
        &self,
        create_connector_ingest_request: crate::models::CreateConnectorIngestRequest,
    ) -> crate::api::Call<crate::models::PipelineResponseData> {
        crate::request::Request::new(http::Method::POST, "/api/v1/opendata/ingestions")
            .with_body_param(create_connector_ingest_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
