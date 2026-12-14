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
    /// Column to order by. Absent keeps the default, cheapest prompt price
    /// first (`prompt_price` ascending).
    pub sort: Option<ModelCatalogSort>,
    /// Sort direction; ignored when `sort` is absent. Defaults to `asc`.
    pub dir: Option<SortDir>,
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
            sort: None,
            dir: None,
        }
    }

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `search` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_search(mut self, search: Option<String>) -> Self {
        self.search = search;
        self
    }

    /// Sets the `vendor` query parameter.
    #[must_use]
    pub fn vendor(mut self, vendor: impl Into<String>) -> Self {
        self.vendor = Some(vendor.into());
        self
    }

    /// Sets the `vendor` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_vendor(mut self, vendor: Option<String>) -> Self {
        self.vendor = vendor;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }

    /// Sets the `offset` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_offset(mut self, offset: Option<i64>) -> Self {
        self.offset = offset;
        self
    }

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<ModelCatalogSort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<ModelCatalogSort>) -> Self {
        self.sort = sort;
        self
    }

    /// Sets the `dir` query parameter.
    #[must_use]
    pub fn dir(mut self, dir: impl Into<SortDir>) -> Self {
        self.dir = Some(dir.into());
        self
    }

    /// Sets the `dir` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_dir(mut self, dir: Option<SortDir>) -> Self {
        self.dir = dir;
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

    fn retrieve_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<ModelCatalogRetrieveOptions>>,
    ) -> crate::api::Call<crate::models::ModelCatalogResponse> {
        let ModelCatalogRetrieveOptions {
            search,
            vendor,
            limit,
            offset,
            sort,
            dir,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/sapience/model-catalog",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("search", search)
        .with_optional_query_param("vendor", vendor)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_optional_query_param("sort", sort)
        .with_optional_query_param("dir", dir)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The models this organization may add, cheapest first unless `sort` asks
    /// otherwise.
    ///
    /// `GET /api/v1/organizations/{organization_id}/sapience/model-catalog`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`CatalogModel`](crate::models::CatalogModel) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<ModelCatalogRetrieveOptions>>,
    ) -> crate::api::PageCall<crate::models::ModelCatalogResponse, crate::models::CatalogModel>
    {
        static WALK: crate::api::pagination::Walk<ModelCatalogRetrieveOptions> =
            crate::api::pagination::Walk::Offset {
                get: |options| options.offset,
                set: |options, position| options.offset = Some(position),
            };
        let this = self.clone();
        let call = move |options: ModelCatalogRetrieveOptions| {
            this.retrieve_request(organization_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::MODEL_CATALOG_RETRIEVE,
            call,
        )
    }
}
