// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The postgresql create postgresql data container API, from the client's
/// [`postgresql_create_postgresql_data_container`](crate::api::Hyperfluid::postgresql_create_postgresql_data_container).
#[derive(Clone)]
pub struct PostgresqlCreatePostgresqlDataContainer {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for PostgresqlCreatePostgresqlDataContainer {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("PostgresqlCreatePostgresqlDataContainer")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl PostgresqlCreatePostgresqlDataContainer {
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

    /// Create a PostgreSQL data container, and wait for its catalog to be ready.
    ///
    /// Deprecated: `POST /api/v1/data-docks/{data_dock_id}/catalogs` declares the
    /// same catalog without blocking.
    ///
    /// `POST /api/v1/data-containers/postgresql`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    #[deprecated]
    pub fn create_postgresql_data_container(
        &self,
        create_postgresql_data_container_request_body: crate::models::CreatePostgresqlDataContainerRequestBody,
    ) -> crate::api::Call<crate::models::DataContainerOverview> {
        crate::request::Request::new(http::Method::POST, "/api/v1/data-containers/postgresql")
            .with_body_param(create_postgresql_data_container_request_body)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
