// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`PlacementGroups::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PlacementGroupsListOptions {
    /// Harbor id: its harbor-level defaults apply. Absent: the
    /// organization's (a grant is never narrowed per harbor).
    pub harbor: Option<uuid::Uuid>,
    /// Report this product's default and whether it takes a tenant choice.
    pub product: Option<PlacementProduct>,
}

impl PlacementGroupsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            harbor: None,
            product: None,
        }
    }

    /// Sets the `harbor` query parameter.
    #[must_use]
    pub fn harbor(mut self, harbor: impl Into<uuid::Uuid>) -> Self {
        self.harbor = Some(harbor.into());
        self
    }

    /// Sets the `harbor` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_harbor(mut self, harbor: Option<uuid::Uuid>) -> Self {
        self.harbor = harbor;
        self
    }

    /// Sets the `product` query parameter.
    #[must_use]
    pub fn product(mut self, product: impl Into<PlacementProduct>) -> Self {
        self.product = Some(product.into());
        self
    }

    /// Sets the `product` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_product(mut self, product: Option<PlacementProduct>) -> Self {
        self.product = product;
        self
    }
}

/// The placement groups API, from the client's
/// [`placement_groups`](crate::api::Hyperfluid::placement_groups).
#[derive(Clone)]
pub struct PlacementGroups {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for PlacementGroups {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("PlacementGroups")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl PlacementGroups {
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

    /// The defaults API, with the options of this one.
    #[must_use]
    pub fn defaults(&self) -> super::PlacementGroupsDefaults {
        super::PlacementGroupsDefaults::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The placements the organization may choose.
    ///
    /// The shared pool is always first. Each option carries its machine and zone
    /// counts, never a machine name. A create or an edit naming any other group
    /// is refused with 422 `PLACEMENT_GROUP_NOT_USABLE`.
    ///
    /// `GET /api/v1/organizations/{organization_id}/placement-groups`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<PlacementGroupsListOptions>>,
    ) -> crate::api::Call<crate::models::PlacementGroupListing> {
        let PlacementGroupsListOptions { harbor, product } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/placement-groups",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("harbor", harbor)
        .with_optional_query_param("product", product)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
