// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The quotas API, from the client's
/// [`quotas`](crate::api::Hyperfluid::quotas).
#[derive(Clone)]
pub struct Quotas {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Quotas {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Quotas")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Quotas {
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

    /// Get quota overview for an organization (profile + current usage).
    ///
    /// `GET /api/v1/orgs/{organization_id}/quotas`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrganizationQuotaResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/orgs/{organization_id}/quotas")
            .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// List all available quota profiles (plans).
    ///
    /// `GET /api/v1/quota-profiles`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_quota_profiles(
        &self,
    ) -> crate::api::Call<crate::models::ListQuotaProfilesResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/quota-profiles")
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
