// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dashboards versions API, from
/// [`Dashboards::versions`](crate::api::Dashboards::versions).
#[derive(Clone)]
pub struct DashboardsVersions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DashboardsVersions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DashboardsVersions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DashboardsVersions {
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

    /// `GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        harbor_id: uuid::Uuid,
        dashboard_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::DashboardVersionSummary>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("dashboard_id", &dashboard_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn restore(
        &self,
        harbor_id: uuid::Uuid,
        dashboard_id: uuid::Uuid,
        version_no: i32,
    ) -> crate::api::Call<crate::models::Dashboard> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("dashboard_id", &dashboard_id, "simple", false)
        .with_styled_path_param("version_no", &version_no, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
