// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The faker update table API, from the client's
/// [`faker_update_table`](crate::api::Hyperfluid::faker_update_table).
#[derive(Clone)]
pub struct FakerUpdateTable {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FakerUpdateTable {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FakerUpdateTable")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FakerUpdateTable {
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

    /// `PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn update_data_container_faker_table(
        &self,
        data_container_id: uuid::Uuid,
        table_id: uuid::Uuid,
        update_faker_table_request: crate::models::UpdateFakerTableRequest,
    ) -> crate::api::Call<crate::models::FakerTableOverview> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_styled_path_param("table_id", &table_id, "simple", false)
        .with_body_param(update_faker_table_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
