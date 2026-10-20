// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The organization features API, from the client's
/// [`organization_features`](crate::api::Hyperfluid::organization_features).
#[derive(Clone)]
pub struct OrganizationFeatures {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OrganizationFeatures {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OrganizationFeatures")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OrganizationFeatures {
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

    /// Effective feature flags for the organization.
    ///
    /// `GET /api/v1/orgs/{organization_id}/features`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_org_features(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrgFeaturesResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/orgs/{organization_id}/features")
            .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
