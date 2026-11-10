// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`VolumeBackends::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct VolumeBackendsListOptions {
    /// Harbor id. Absent: every backend granted to the organization, each
    /// with the harbors its grant restricts it to.
    pub harbor: Option<uuid::Uuid>,
    /// Keep only the backends whose declared modes serve this product, and
    /// report its default. Absent: no mode filter and no default.
    pub product: Option<VolumeProduct>,
}

impl VolumeBackendsListOptions {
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
    pub fn product(mut self, product: impl Into<VolumeProduct>) -> Self {
        self.product = Some(product.into());
        self
    }

    /// Sets the `product` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_product(mut self, product: Option<VolumeProduct>) -> Self {
        self.product = product;
        self
    }
}

/// The volume backends API, from the client's
/// [`volume_backends`](crate::api::Hyperfluid::volume_backends).
#[derive(Clone)]
pub struct VolumeBackends {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for VolumeBackends {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("VolumeBackends")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl VolumeBackends {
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

    /// The storage budget of one harbor.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_organization_harbor_storage_budget(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::HarborBudgetResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Set the storage budget of a harbor, replacing any previous one.
    ///
    /// Each cell must be at most the organization's effective limit at the same
    /// level (an absent or unlimited organization level allows any budget);
    /// budgets may add up to more than the organization's limit. `-1` is
    /// unlimited. The budget bounds the harbor in the locked admission of every
    /// create and, through the operator, as a per-class `ResourceQuota` in the
    /// harbor namespace.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 422, 500).
    pub fn update_organization_harbor_storage_budget(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        harbor_storage_budget: crate::models::HarborStorageBudget,
    ) -> crate::api::Call<crate::models::HarborBudgetResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(harbor_storage_budget)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Remove the storage budget of a harbor: it shares the organization's limits
    /// again. Volumes already there are untouched.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_organization_harbor_storage_budget(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Every storage budget of the organization.
    ///
    /// `GET /api/v1/organizations/{organization_id}/storage-budgets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_organization_storage_budgets(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::HarborBudgetsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/storage-budgets",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The organization's granular storage limits, usage and harbor budgets.
    ///
    /// One cell per backend, per counted product and per (backend, product) pair
    /// that has a limit or a volume, plus `max_volume_gb` and `max_volumes`. A
    /// cell over its limit (a limit lowered below what is in use) is flagged
    /// `over_limit`: nothing is deleted, the cell just cannot grow.
    ///
    /// `GET /api/v1/organizations/{organization_id}/storage-limits`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_organization_storage_limits(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::StorageLimitMatrix> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/storage-limits",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The volume backends the organization may use.
    ///
    /// Backends that are not `Ready` are listed with `ready: false`; a create
    /// naming one is refused. Under the `Off` catalogue mode the list is the
    /// same and `default` is `null`.
    ///
    /// `GET /api/v1/organizations/{organization_id}/volume-backends`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<VolumeBackendsListOptions>>,
    ) -> crate::api::Call<crate::models::VolumeBackendListing> {
        let VolumeBackendsListOptions { harbor, product } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/volume-backends",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("harbor", harbor)
        .with_optional_query_param("product", product)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
