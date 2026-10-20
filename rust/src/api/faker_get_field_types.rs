// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The faker get field types API, from the client's
/// [`faker_get_field_types`](crate::api::Hyperfluid::faker_get_field_types).
#[derive(Clone)]
pub struct FakerGetFieldTypes {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FakerGetFieldTypes {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FakerGetFieldTypes")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FakerGetFieldTypes {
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

    /// `GET /api/v1/data-containers/faker/field-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_data_containers_faker_field_types(
        &self,
    ) -> crate::api::Call<crate::models::GetFakerFieldTypesResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/faker/field-types",
        )
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
