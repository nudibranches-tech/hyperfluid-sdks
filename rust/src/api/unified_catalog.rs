// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`UnifiedCatalog::retrieve`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct UnifiedCatalogRetrieveOptions {
    /// Optional harbor ID to filter data docks by environment
    pub harbor_id: Option<uuid::Uuid>,
}

impl UnifiedCatalogRetrieveOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { harbor_id: None }
    }

    /// Sets the `harbor_id` query parameter.
    #[must_use]
    pub fn harbor_id(mut self, harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.harbor_id = Some(harbor_id.into());
        self
    }

    /// Sets the `harbor_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_harbor_id(mut self, harbor_id: Option<uuid::Uuid>) -> Self {
        self.harbor_id = harbor_id;
        self
    }
}

/// The unified catalog API, from the client's
/// [`unified_catalog`](crate::api::Hyperfluid::unified_catalog).
#[derive(Clone)]
pub struct UnifiedCatalog {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for UnifiedCatalog {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("UnifiedCatalog")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl UnifiedCatalog {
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

    /// Get unified catalog of all tables from Trino DataDocks
    ///
    /// `GET /api/v1/unified-catalog`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve(
        &self,
        options: impl Into<Option<UnifiedCatalogRetrieveOptions>>,
    ) -> crate::api::Call<crate::models::UnifiedCatalogResponse> {
        let UnifiedCatalogRetrieveOptions { harbor_id } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/unified-catalog")
            .with_optional_query_param("harbor_id", harbor_id)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
