// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Airflows::list_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AirflowsListLogsOptions {
    /// Number of tail lines per container to start from (default: 50)
    pub tail_lines: Option<i64>,
}

impl AirflowsListLogsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { tail_lines: None }
    }

    /// Sets the `tail_lines` query parameter.
    #[must_use]
    pub fn tail_lines(mut self, tail_lines: impl Into<i64>) -> Self {
        self.tail_lines = Some(tail_lines.into());
        self
    }
}

/// Query and header parameters of [`Airflows::list_pod_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AirflowsListPodLogsOptions {
    /// Number of tail lines to start from (default: 100)
    pub tail_lines: Option<i64>,
    /// Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false)
    pub previous: Option<bool>,
    /// Container to read. Defaults to the component's own container (`airflow-scheduler` and friends, `base` on a task pod); name one explicitly to read a component pod's `dag-sync` sidecar or an init container.
    pub container: Option<String>,
}

impl AirflowsListPodLogsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            tail_lines: None,
            previous: None,
            container: None,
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

    /// Sets the `container` query parameter.
    #[must_use]
    pub fn container(mut self, container: impl Into<String>) -> Self {
        self.container = Some(container.into());
        self
    }
}

/// The airflows API, from the client's
/// [`airflows`](crate::api::Hyperfluid::airflows).
#[derive(Clone)]
pub struct Airflows {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Airflows {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Airflows")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Airflows {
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

    /// `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AirflowResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AirflowCrdSpecResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        patch_airflow_crd_request_body: crate::models::PatchAirflowCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_body_param(patch_airflow_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs`, as an event stream.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_logs(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        options: impl Into<Option<AirflowsListLogsOptions>>,
    ) -> crate::api::Call<crate::api::EventStream> {
        let AirflowsListLogsOptions { tail_lines } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_optional_query_param("tail_lines", tail_lines)
        .with_options(&self.options)
        .events(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_pods(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::AirflowPodResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/pods",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs`, as an event stream.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_pod_logs(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        pod_name: &str,
        options: impl Into<Option<AirflowsListPodLogsOptions>>,
    ) -> crate::api::Call<crate::api::EventStream> {
        let AirflowsListPodLogsOptions {
            tail_lines,
            previous,
            container,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_path_param("pod_name", pod_name)
        .with_optional_query_param("tail_lines", tail_lines)
        .with_optional_query_param("previous", previous)
        .with_optional_query_param("container", container)
        .with_options(&self.options)
        .events(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn restart(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/restart",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::AirflowResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_airflow_crd_request_body: crate::models::CreateAirflowCrdRequestBody,
    ) -> crate::api::Call<crate::models::AirflowResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(create_airflow_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
