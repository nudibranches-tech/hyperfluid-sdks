// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`HfRabbitMqs::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct HfRabbitMqsListOptions {
    /// Keep only the resource with this exact slug (case-sensitive). Absent:
    /// no slug filter.
    pub slug: Option<String>,
}

impl HfRabbitMqsListOptions {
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

/// The hf rabbit mqs API, from the client's
/// [`hf_rabbit_mqs`](crate::api::Hyperfluid::hf_rabbit_mqs).
#[derive(Clone)]
pub struct HfRabbitMqs {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for HfRabbitMqs {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("HfRabbitMqs")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl HfRabbitMqs {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<HfRabbitMqsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::HfRabbitMqResponse>> {
        let HfRabbitMqsListOptions { slug } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("slug", slug)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_hf_rabbit_mq_crd_request_body: crate::models::CreateHfRabbitMqCrdRequestBody,
    ) -> crate::api::Call<crate::models::HfRabbitMqResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_hf_rabbit_mq_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        rabbitmq_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::HfRabbitMqResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("rabbitmq_id", rabbitmq_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(
        &self,
        organization_id: uuid::Uuid,
        rabbitmq_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::HfRabbitMqCrdSpecResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("rabbitmq_id", rabbitmq_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        rabbitmq_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("rabbitmq_id", rabbitmq_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_crd(
        &self,
        organization_id: uuid::Uuid,
        rabbitmq_id: uuid::Uuid,
        patch_hf_rabbit_mq_crd_request_body: crate::models::PatchHfRabbitMqCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("rabbitmq_id", rabbitmq_id, "simple", false)
        .with_body_param(patch_hf_rabbit_mq_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Rotate the broker's admin password.
    ///
    /// The request is asynchronous: the platform changes the password on the
    /// running broker, then updates the connection secrets in place. The broker
    /// stays available; clients holding the old password must reconnect with the
    /// new one.
    ///
    /// `POST /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/rotate-credentials`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn rotate_credentials(
        &self,
        organization_id: uuid::Uuid,
        rabbitmq_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/rotate-credentials",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("rabbitmq_id", rabbitmq_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
