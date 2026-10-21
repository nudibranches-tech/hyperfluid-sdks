// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The app templates API, from the client's
/// [`app_templates`](crate::api::Hyperfluid::app_templates).
#[derive(Clone)]
pub struct AppTemplates {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AppTemplates {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AppTemplates")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AppTemplates {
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

    /// `GET /api/v1/app-templates`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(&self) -> crate::api::Call<Vec<crate::models::AppTemplateResponse>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/app-templates")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/app-templates/{name}/{version}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        name: &str,
        version: &str,
    ) -> crate::api::Call<crate::models::AppTemplateResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/app-templates/{name}/{version}")
            .with_path_param("name", name)
            .with_path_param("version", version)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/app-templates/{name}/{version}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(&self, name: &str, version: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/app-templates/{name}/{version}/crd",
        )
        .with_path_param("name", name)
        .with_path_param("version", version)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
