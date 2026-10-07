// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The data docks API, from the client's
/// [`data_docks`](crate::api::Hyperfluid::data_docks).
#[derive(Clone)]
pub struct DataDocks {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DataDocks {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DataDocks")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DataDocks {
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

    /// `POST /api/v1/data-docks/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn create_crd(
        &self,
        create_data_dock_request_body: crate::models::CreateDataDockRequestBody,
    ) -> crate::api::Call<crate::models::DataDockExternalResponseData> {
        crate::request::Request::new(http::Method::POST, "/api/v1/data-docks/crd")
            .with_body_param(create_data_dock_request_body)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `PATCH /api/v1/data-docks/{data_dock_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn update(
        &self,
        data_dock_id: uuid::Uuid,
        update_data_dock_request: crate::models::UpdateDataDockRequest,
    ) -> crate::api::Call<crate::models::DataDockExternalResponseData> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/data-docks/{data_dock_id}")
            .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
            .with_body_param(update_data_dock_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/data-docks/{data_dock_id}/catalog`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn retrieve_catalog(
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
    pub fn refresh_catalog(&self, data_dock_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-docks/{data_dock_id}/catalog/refresh",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `DELETE /api/v1/data-docks/{data_dock_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn delete_crd(&self, data_dock_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/data-docks/{data_dock_id}/crd",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/data-docks/{data_dock_id}/sleep`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn sleep(&self, data_dock_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-docks/{data_dock_id}/sleep",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/data-docks/{data_dock_id}/wake-up`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn wake_up(&self, data_dock_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-docks/{data_dock_id}/wake-up",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
