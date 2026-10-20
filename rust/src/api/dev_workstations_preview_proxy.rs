// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations preview proxy API, from the client's
/// [`dev_workstations_preview_proxy`](crate::api::Hyperfluid::dev_workstations_preview_proxy).
#[derive(Clone)]
pub struct DevWorkstationsPreviewProxy {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsPreviewProxy {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsPreviewProxy")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsPreviewProxy {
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

    /// `POST /api/dev/workstations/{id}/preview-authorize/{port}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn authorize_preview(
        &self,
        id: uuid::Uuid,
        port: i32,
    ) -> crate::api::Call<crate::models::AuthorizePreviewResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/preview-authorize/{port}",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_styled_path_param("port", &port, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
