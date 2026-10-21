// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The iceberg health scan API, from
/// [`IcebergHealth::scan`](crate::api::IcebergHealth::scan).
#[derive(Clone)]
pub struct IcebergHealthScanApi {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for IcebergHealthScanApi {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("IcebergHealthScanApi")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl IcebergHealthScanApi {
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

    /// Measure every table in the catalog, now.
    ///
    /// Returns as soon as the scan row exists rather than when the walk finishes,
    /// because a catalog of a few thousand tables takes minutes and a request that
    /// blocks for minutes reads as a hung page. Poll `GET …/health/scan` for
    /// progress.
    ///
    /// The sweep runs with the DATA DOCK's introspection service account, not the
    /// caller's token. Who may ask for a sweep is settled by the route guard above;
    /// what a sweep may then read is a separate question, and the caller's bearer is
    /// the wrong answer to it — it expires in minutes while a sweep is budgeted for
    /// twenty, so a sweep of any catalog slow enough to matter would lose its
    /// credentials halfway and report the remainder as unmeasurable. It is also the
    /// identity the maintenance runner already writes health rows with, so the two
    /// now describe one catalog instead of two overlapping subsets of it.
    ///
    /// `POST /api/v1/data-containers/{data_container_id}/health/scan`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn create(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::StartHealthScanResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-containers/{data_container_id}/health/scan",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The catalog's most recent sweep, running or finished.
    ///
    /// `GET /api/v1/data-containers/{data_container_id}/health/scan/latest`, `None` when the response has no body.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_latest(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<Option<crate::models::IcebergHealthScan>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/{data_container_id}/health/scan/latest",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .json_or_none(&self.cfg)
    }
}
