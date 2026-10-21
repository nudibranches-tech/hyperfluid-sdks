// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations terminals API, from
/// [`DevWorkstations::terminals`](crate::api::DevWorkstations::terminals).
#[derive(Clone)]
pub struct DevWorkstationsTerminals {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsTerminals {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsTerminals")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsTerminals {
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

    /// `GET /api/dev/workstations/{id}/terminals`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(&self, id: uuid::Uuid) -> crate::api::Call<Vec<String>> {
        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/terminals")
            .with_styled_path_param("id", &id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `DELETE /api/dev/workstations/{id}/terminals/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn delete(&self, id: uuid::Uuid, name: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/dev/workstations/{id}/terminals/{name}",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/dev/workstations/{id}/terminals/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn update(
        &self,
        id: uuid::Uuid,
        name: &str,
        rename_terminal_request: crate::models::RenameTerminalRequest,
    ) -> crate::api::Call<Vec<String>> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/dev/workstations/{id}/terminals/{name}",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(rename_terminal_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
