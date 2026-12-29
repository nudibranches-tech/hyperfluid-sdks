// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The super catalog handlers API, from the client's
/// [`super_catalog_handlers`](crate::api::Hyperfluid::super_catalog_handlers).
#[derive(Clone)]
pub struct SuperCatalogHandlers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SuperCatalogHandlers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SuperCatalogHandlers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SuperCatalogHandlers {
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

    /// `GET /api/v1/data-docks/{data_dock_id}/catalogs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_data_dock_catalogs(
        &self,
        data_dock_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::DataDockCatalogInfo>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-docks/{data_dock_id}/catalogs",
        )
        .with_styled_path_param("data_dock_id", data_dock_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/data-docks/{data_dock_id}/catalogs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_data_dock_catalog(
        &self,
        data_dock_id: uuid::Uuid,
        create_data_dock_catalog_request: crate::models::CreateDataDockCatalogRequest,
    ) -> crate::api::Call<crate::models::CreateDataDockCatalogResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-docks/{data_dock_id}/catalogs",
        )
        .with_styled_path_param("data_dock_id", data_dock_id, "simple", false)
        .with_body_param(create_data_dock_catalog_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_data_dock_catalog(
        &self,
        data_dock_id: uuid::Uuid,
        catalog_name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}",
        )
        .with_styled_path_param("data_dock_id", data_dock_id, "simple", false)
        .with_path_param("catalog_name", catalog_name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_data_dock_catalog(
        &self,
        data_dock_id: uuid::Uuid,
        catalog_name: &str,
        patch_data_dock_catalog_request: crate::models::PatchDataDockCatalogRequest,
    ) -> crate::api::Call<crate::models::DataDockCatalogInfo> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}",
        )
        .with_styled_path_param("data_dock_id", data_dock_id, "simple", false)
        .with_path_param("catalog_name", catalog_name)
        .with_body_param(patch_data_dock_catalog_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
