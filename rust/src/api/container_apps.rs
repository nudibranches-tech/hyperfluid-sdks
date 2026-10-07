// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ContainerApps::list_pod_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ContainerAppsListPodLogsOptions {
    /// Number of tail lines to start from (default: 100)
    pub tail_lines: Option<i64>,
    /// Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false)
    pub previous: Option<bool>,
}

impl ContainerAppsListPodLogsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            tail_lines: None,
            previous: None,
        }
    }

    /// Sets the `tail_lines` query parameter.
    #[must_use]
    pub fn tail_lines(mut self, tail_lines: impl Into<i64>) -> Self {
        self.tail_lines = Some(tail_lines.into());
        self
    }

    /// Sets the `previous` query parameter.
    #[must_use]
    pub fn previous(mut self, previous: impl Into<bool>) -> Self {
        self.previous = Some(previous.into());
        self
    }
}

/// Query and header parameters of [`ContainerApps::check_custom_domain_availability`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct ContainerAppsCheckCustomDomainAvailabilityOptions {
    /// FQDN to test, e.g. `app.acme.com`. Normalised server-side.
    pub fqdn: String,
    /// Container app the FQDN would be assigned to. When set, that app's own claim on
    /// the FQDN is not reported as a conflict, so an edit dialog can re-submit
    /// unchanged domains.
    pub app_id: Option<uuid::Uuid>,
}

impl ContainerAppsCheckCustomDomainAvailabilityOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(fqdn: impl Into<String>) -> Self {
        Self {
            fqdn: fqdn.into(),
            app_id: None,
        }
    }

    /// Sets the `app_id` query parameter.
    #[must_use]
    pub fn app_id(mut self, app_id: impl Into<uuid::Uuid>) -> Self {
        self.app_id = Some(app_id.into());
        self
    }
}

/// Query and header parameters of [`ContainerApps::retrieve_platform_url`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct ContainerAppsRetrievePlatformUrlOptions {
    /// The app name (slug) as it would be submitted on create.
    pub name: String,
}

impl ContainerAppsRetrievePlatformUrlOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self { name: name.into() }
    }
}

/// The container apps API, from the client's
/// [`container_apps`](crate::api::Hyperfluid::container_apps).
#[derive(Clone)]
pub struct ContainerApps {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ContainerApps {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ContainerApps")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ContainerApps {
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

    /// `GET /api/v1/caas/resource-tiers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_caas_resource_tiers(
        &self,
    ) -> crate::api::Call<crate::models::ResourceTierCatalogResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/caas/resource-tiers")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn test_oci_login(
        &self,
        organization_id: uuid::Uuid,
        test_oci_login_request_body: crate::models::TestOciLoginRequestBody,
    ) -> crate::api::Call<crate::models::TestOciLoginResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/container-apps/test-oci-login",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(test_oci_login_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ContainerAppResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        patch_container_app_request_body: crate::models::PatchContainerAppRequestBody,
    ) -> crate::api::Call<crate::models::ContainerAppResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_body_param(patch_container_app_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ContainerAppCrdSpecResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn update_crd(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        patch_container_app_crd_request_body: crate::models::PatchContainerAppCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_body_param(patch_container_app_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn crd_restart(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs`, as an event stream.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_logs(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<crate::api::EventStream> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_options(&self.options)
        .events(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_pods(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ContainerAppPodInfo>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs`, as an event stream.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_pod_logs(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        pod_name: &str,
        options: impl Into<Option<ContainerAppsListPodLogsOptions>>,
    ) -> crate::api::Call<crate::api::EventStream> {
        let ContainerAppsListPodLogsOptions {
            tail_lines,
            previous,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_path_param("pod_name", pod_name)
        .with_optional_query_param("tail_lines", tail_lines)
        .with_optional_query_param("previous", previous)
        .with_options(&self.options)
        .events(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/custom-domains/availability`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn check_custom_domain_availability(
        &self,
        organization_id: uuid::Uuid,
        options: ContainerAppsCheckCustomDomainAvailabilityOptions,
    ) -> crate::api::Call<crate::models::CustomDomainAvailabilityResponse> {
        let ContainerAppsCheckCustomDomainAvailabilityOptions { fqdn, app_id } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/custom-domains/availability",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_query_param("fqdn", &fqdn)
        .with_optional_query_param("app_id", app_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ContainerAppResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_container_app_crd_request_body: crate::models::CreateContainerAppCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(create_container_app_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn retrieve_platform_url(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: ContainerAppsRetrievePlatformUrlOptions,
    ) -> crate::api::Call<crate::models::ContainerAppPlatformUrlResponse> {
        let ContainerAppsRetrievePlatformUrlOptions { name } = options;

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_query_param("name", &name)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn test_image_pull(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        test_image_pull_request_body: crate::models::TestImagePullRequestBody,
    ) -> crate::api::Call<crate::models::TestImagePullResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_body_param(test_image_pull_request_body)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
