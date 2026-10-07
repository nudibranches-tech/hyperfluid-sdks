// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ModelCatalog::retrieve`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ModelCatalogRetrieveOptions {
    /// The `search` query parameter.
    pub search: Option<String>,
    /// The `vendor` query parameter.
    pub vendor: Option<String>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `offset` query parameter.
    pub offset: Option<i64>,
}

impl ModelCatalogRetrieveOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            search: None,
            vendor: None,
            limit: None,
            offset: None,
        }
    }

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `vendor` query parameter.
    #[must_use]
    pub fn vendor(mut self, vendor: impl Into<String>) -> Self {
        self.vendor = Some(vendor.into());
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }
}

/// The model catalog API, from the client's
/// [`model_catalog`](crate::api::Hyperfluid::model_catalog).
#[derive(Clone)]
pub struct ModelCatalog {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ModelCatalog {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ModelCatalog")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ModelCatalog {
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

    /// The models this organization may add, cheapest first.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/model-catalog`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<ModelCatalogRetrieveOptions>>,
    ) -> crate::api::Call<crate::models::ModelCatalogResponse> {
        let ModelCatalogRetrieveOptions {
            search,
            vendor,
            limit,
            offset,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/model-catalog",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("search", search)
        .with_optional_query_param("vendor", vendor)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every item of [`Self::retrieve`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn retrieve_iter(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<ModelCatalogRetrieveOptions>>,
    ) -> crate::api::Paginator<crate::models::ModelCatalogResponse, crate::models::CatalogModel>
    {
        static WALK: crate::api::pagination::Walk<ModelCatalogRetrieveOptions> =
            crate::api::pagination::Walk::Offset {
                get: |options| options.offset,
                set: |options, position| options.offset = Some(position),
            };
        let this = self.clone();
        let call = move |options: ModelCatalogRetrieveOptions| {
            this.retrieve(organization_id.clone(), options)
        };
        crate::api::Paginator::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::MODEL_CATALOG_RETRIEVE,
            call,
        )
    }
}
