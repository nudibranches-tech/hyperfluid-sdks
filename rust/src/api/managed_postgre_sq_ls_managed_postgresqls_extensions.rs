// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The managed postgre sq ls managed postgresqls extensions API, from
/// [`ManagedPostgreSqLsManagedPostgresqls::extensions`](crate::api::ManagedPostgreSqLsManagedPostgresqls::extensions).
#[derive(Clone)]
pub struct ManagedPostgreSqLsManagedPostgresqlsExtensions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ManagedPostgreSqLsManagedPostgresqlsExtensions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ManagedPostgreSqLsManagedPostgresqlsExtensions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ManagedPostgreSqLsManagedPostgresqlsExtensions {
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

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlExtensionsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        set_managed_postgresql_extensions_request_body: crate::models::SetManagedPostgresqlExtensionsRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_body_param(set_managed_postgresql_extensions_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
