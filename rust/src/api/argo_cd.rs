// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The argo cd API, from the client's
/// [`argo_cd`](crate::api::Hyperfluid::argo_cd).
#[derive(Clone)]
pub struct ArgoCd {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ArgoCd {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ArgoCd")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ArgoCd {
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

    /// The applications API, with the options of this one.
    #[must_use]
    pub fn applications(&self) -> super::ArgoCdApplications {
        super::ArgoCdApplications::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The connection API, with the options of this one.
    #[must_use]
    pub fn connection(&self) -> super::ArgoCdConnection {
        super::ArgoCdConnection::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 429, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ContainerAppArgocdResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("app_id", app_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
