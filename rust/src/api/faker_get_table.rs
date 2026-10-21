// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The faker get table API, from the client's
/// [`faker_get_table`](crate::api::Hyperfluid::faker_get_table).
#[derive(Clone)]
pub struct FakerGetTable {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FakerGetTable {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FakerGetTable")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FakerGetTable {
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

    /// `GET /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn retrieve_data_container_faker_table(
        &self,
        data_container_id: uuid::Uuid,
        table_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::GetFakerTableResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_styled_path_param("table_id", &table_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
