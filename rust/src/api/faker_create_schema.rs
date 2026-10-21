// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The faker create schema API, from the client's
/// [`faker_create_schema`](crate::api::Hyperfluid::faker_create_schema).
#[derive(Clone)]
pub struct FakerCreateSchema {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FakerCreateSchema {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FakerCreateSchema")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FakerCreateSchema {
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

    /// `POST /api/v1/data-containers/faker/{data_container_id}/schemas`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn create_data_container_faker_schema(
        &self,
        data_container_id: uuid::Uuid,
        create_faker_schema_request: crate::models::CreateFakerSchemaRequest,
    ) -> crate::api::Call<crate::models::FakerSchemaOverview> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-containers/faker/{data_container_id}/schemas",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_body_param(create_faker_schema_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
