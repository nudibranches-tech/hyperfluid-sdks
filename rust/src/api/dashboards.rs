// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Dashboards::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DashboardsListOptions {
    /// Only dashboards attached to this Container App (issue #4727).
    pub container_app_id: Option<uuid::Uuid>,
}

impl DashboardsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            container_app_id: None,
        }
    }

    /// Sets the `container_app_id` query parameter.
    #[must_use]
    pub fn container_app_id(mut self, container_app_id: impl Into<uuid::Uuid>) -> Self {
        self.container_app_id = Some(container_app_id.into());
        self
    }
}

/// The dashboards API, from the client's
/// [`dashboards`](crate::api::Hyperfluid::dashboards).
#[derive(Clone)]
pub struct Dashboards {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Dashboards {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Dashboards")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Dashboards {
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

    /// `GET /api/v1/harbors/{harbor_id}/dashboards`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<DashboardsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::DashboardSummary>> {
        let DashboardsListOptions { container_app_id } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/harbors/{harbor_id}/dashboards")
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_optional_query_param("container_app_id", container_app_id)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/dashboards`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn create(
        &self,
        harbor_id: uuid::Uuid,
        create_dashboard_request: crate::models::CreateDashboardRequest,
    ) -> crate::api::Call<crate::models::Dashboard> {
        crate::request::Request::new(http::Method::POST, "/api/v1/harbors/{harbor_id}/dashboards")
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_body_param(create_dashboard_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// NL → widget spec. The schema grounding is fetched with the *author's* JWT
    /// (same trust boundary as the SQL editor); proposals are validated
    /// SELECT-only before they ever reach the client.
    ///
    /// `POST /api/v1/harbors/{harbor_id}/dashboards/copilot`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn copilot(
        &self,
        harbor_id: uuid::Uuid,
        copilot_generate_request: crate::models::CopilotGenerateRequest,
    ) -> crate::api::Call<crate::models::CopilotGenerateResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/dashboards/copilot",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(copilot_generate_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/dashboards/trash`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_trash(
        &self,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::DashboardSummary>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/dashboards/trash",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        harbor_id: uuid::Uuid,
        dashboard_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::Dashboard> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("dashboard_id", &dashboard_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update(
        &self,
        harbor_id: uuid::Uuid,
        dashboard_id: uuid::Uuid,
        update_dashboard_request: crate::models::UpdateDashboardRequest,
    ) -> crate::api::Call<crate::models::Dashboard> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("dashboard_id", &dashboard_id, "simple", false)
        .with_body_param(update_dashboard_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(&self, harbor_id: uuid::Uuid, dashboard_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("dashboard_id", &dashboard_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn duplicate(
        &self,
        harbor_id: uuid::Uuid,
        dashboard_id: uuid::Uuid,
        duplicate_dashboard_request: crate::models::DuplicateDashboardRequest,
    ) -> crate::api::Call<crate::models::Dashboard> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("dashboard_id", &dashboard_id, "simple", false)
        .with_body_param(duplicate_dashboard_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn check_health(
        &self,
        harbor_id: uuid::Uuid,
        dashboard_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::WidgetHealth>> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("dashboard_id", &dashboard_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn restore(
        &self,
        harbor_id: uuid::Uuid,
        dashboard_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::Dashboard> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("dashboard_id", &dashboard_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn transfer(
        &self,
        harbor_id: uuid::Uuid,
        dashboard_id: uuid::Uuid,
        transfer_dashboard_request: crate::models::TransferDashboardRequest,
    ) -> crate::api::Call<crate::models::Dashboard> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("dashboard_id", &dashboard_id, "simple", false)
        .with_body_param(transfer_dashboard_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_versions(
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
    pub fn restore_version(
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
