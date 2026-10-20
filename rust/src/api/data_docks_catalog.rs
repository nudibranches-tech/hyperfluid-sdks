// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The data docks catalog API, from
/// [`DataDocks::catalog`](crate::api::DataDocks::catalog).
#[derive(Clone)]
pub struct DataDocksCatalog {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DataDocksCatalog {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DataDocksCatalog")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DataDocksCatalog {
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

    /// The part of the stored catalog the caller may see on the dock.
    ///
    /// `GET /api/v1/data-docks/{data_dock_id}/catalog`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500, 503).
    pub fn retrieve(
        &self,
        data_dock_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::TrinoMetadata> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-docks/{data_dock_id}/catalog",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/data-docks/{data_dock_id}/catalog/refresh`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn refresh(&self, data_dock_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-docks/{data_dock_id}/catalog/refresh",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
