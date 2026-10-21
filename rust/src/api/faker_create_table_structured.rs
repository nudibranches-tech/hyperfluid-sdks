// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The faker create table structured API, from the client's
/// [`faker_create_table_structured`](crate::api::Hyperfluid::faker_create_table_structured).
#[derive(Clone)]
pub struct FakerCreateTableStructured {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FakerCreateTableStructured {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FakerCreateTableStructured")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FakerCreateTableStructured {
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

    /// `POST /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn create_faker_table_structured(
        &self,
        data_container_id: uuid::Uuid,
        schema_id: uuid::Uuid,
        create_faker_table_structured_request: crate::models::CreateFakerTableStructuredRequest,
    ) -> crate::api::Call<crate::models::FakerTableOverview> {
        crate::request::Request::new(http::Method::POST, "/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured")

        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
            .with_styled_path_param("schema_id", &schema_id, "simple", false)
            .with_body_param(create_faker_table_structured_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
