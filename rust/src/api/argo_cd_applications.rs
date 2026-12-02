// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ArgoCdApplications::delete`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ArgoCdApplicationsDeleteOptions {
    /// Delete what the application deployed too. Without it, the resources
    /// stay and only the Argo CD application goes.
    pub cascade: Option<bool>,
}

impl ArgoCdApplicationsDeleteOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { cascade: None }
    }

    /// Sets the `cascade` query parameter.
    #[must_use]
    pub fn cascade(mut self, cascade: impl Into<bool>) -> Self {
        self.cascade = Some(cascade.into());
        self
    }

    /// Sets the `cascade` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_cascade(mut self, cascade: Option<bool>) -> Self {
        self.cascade = cascade;
        self
    }
}

/// The argo cd applications API, from
/// [`ArgoCd::applications`](crate::api::ArgoCd::applications).
#[derive(Clone)]
pub struct ArgoCdApplications {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ArgoCdApplications {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ArgoCdApplications")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ArgoCdApplications {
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

    /// The revisions API, with the options of this one.
    #[must_use]
    pub fn revisions(&self) -> super::ArgoCdApplicationsRevisions {
        super::ArgoCdApplicationsRevisions::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429, 502, 503).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ArgocdApplicationListResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429, 502, 503).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        app: &str,
    ) -> crate::api::Call<crate::models::ArgocdApplicationDetail> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("app", app)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429, 502, 503).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        app: &str,
        options: impl Into<Option<ArgoCdApplicationsDeleteOptions>>,
    ) -> crate::api::Call<()> {
        let ArgoCdApplicationsDeleteOptions { cascade } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("app", app)
        .with_optional_query_param("cascade", cascade)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429, 502, 503).
    pub fn retrieve_diff(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        app: &str,
    ) -> crate::api::Call<crate::models::ArgocdLiveDiffResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("app", app)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 429, 502, 503).
    pub fn pause(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        app: &str,
        argocd_pause_request: crate::models::ArgocdPauseRequest,
    ) -> crate::api::Call<crate::models::ArgocdApplicationDetail> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("app", app)
            .with_body_param(argocd_pause_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429, 502, 503).
    pub fn refresh(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        app: &str,
        argocd_refresh_request: crate::models::ArgocdRefreshRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("app", app)
            .with_body_param(argocd_refresh_request)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429, 502, 503).
    pub fn resume(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        app: &str,
        argocd_resume_request: crate::models::ArgocdResumeRequest,
    ) -> crate::api::Call<crate::models::ArgocdApplicationDetail> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("app", app)
            .with_body_param(argocd_resume_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429, 502, 503).
    pub fn sync(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        app: &str,
        argocd_sync_request: crate::models::ArgocdSyncRequest,
    ) -> crate::api::Call<crate::models::ArgocdApplicationDetail> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("app", app)
            .with_body_param(argocd_sync_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
