// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The super search handlers API, from the client's
/// [`super_search_handlers`](crate::api::Hyperfluid::super_search_handlers).
#[derive(Clone)]
pub struct SuperSearchHandlers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SuperSearchHandlers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SuperSearchHandlers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SuperSearchHandlers {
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

    /// `POST /api/v1/data-docks/{data_dock_id}/search`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn search_data_dock(
        &self,
        data_dock_id: uuid::Uuid,
        data_dock_search_request: crate::models::DataDockSearchRequest,
    ) -> crate::api::Call<crate::models::DataDockSearchResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-docks/{data_dock_id}/search",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_body_param(data_dock_search_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
