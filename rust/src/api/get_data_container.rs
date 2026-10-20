// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The get data container API, from the client's
/// [`get_data_container`](crate::api::Hyperfluid::get_data_container).
#[derive(Clone)]
pub struct GetDataContainer {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for GetDataContainer {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("GetDataContainer")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl GetDataContainer {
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

    /// `GET /api/v1/data-containers/{data_container_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_data_container(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DataContainerOverview> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/{data_container_id}",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
