// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The argo cd applications revisions API, from
/// [`ArgoCdApplications::revisions`](crate::api::ArgoCdApplications::revisions).
#[derive(Clone)]
pub struct ArgoCdApplicationsRevisions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ArgoCdApplicationsRevisions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ArgoCdApplicationsRevisions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ArgoCdApplicationsRevisions {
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

    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 429, 502, 503).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        app: &str,
        argocd_change_revision_request: crate::models::ArgocdChangeRevisionRequest,
    ) -> crate::api::Call<crate::models::ArgocdApplicationDetail> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("app", app)
            .with_body_param(argocd_change_revision_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429, 502, 503).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        app: &str,
    ) -> crate::api::Call<crate::models::ArgocdRevisionOptionsResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("app", app)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
