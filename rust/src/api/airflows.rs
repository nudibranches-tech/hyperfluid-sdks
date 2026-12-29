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

    /// Sets the `tail_lines` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tail_lines(mut self, tail_lines: Option<i64>) -> Self {
        self.tail_lines = tail_lines;
        self
    }
}

/// Query and header parameters of [`Airflows::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AirflowsListOptions {
    /// Keep only the resource with this exact slug (case-sensitive). Absent:
    /// no slug filter.
    pub slug: Option<String>,
}

impl AirflowsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { slug: None }
    }

    /// Sets the `slug` query parameter.
    #[must_use]
    pub fn slug(mut self, slug: impl Into<String>) -> Self {
        self.slug = Some(slug.into());
        self
    }

    /// Sets the `slug` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_slug(mut self, slug: Option<String>) -> Self {
        self.slug = slug;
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

    /// The pods API, with the options of this one.
    #[must_use]
    pub fn pods(&self) -> super::AirflowsPods {
        super::AirflowsPods::new(self.cfg.clone()).with_options(self.options.clone())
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_body_param(patch_airflow_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/dags/refresh`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn refresh_dags(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RefreshAirflowDagsResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/dags/refresh",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_optional_query_param("tail_lines", tail_lines)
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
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
        options: impl Into<Option<AirflowsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::AirflowResponse>> {
        let AirflowsListOptions { slug } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("slug", slug)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500).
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
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_airflow_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
