// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The domain verifications API, from the client's
/// [`domain_verifications`](crate::api::Hyperfluid::domain_verifications).
#[derive(Clone)]
pub struct DomainVerifications {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DomainVerifications {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DomainVerifications")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DomainVerifications {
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

    /// `GET /api/v1/organizations/{organization_id}/domains`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_organization_domains(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::DomainVerificationResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/domains",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/domains`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_organization_domain(
        &self,
        organization_id: uuid::Uuid,
        create_domain_verification_request_body: crate::models::CreateDomainVerificationRequestBody,
    ) -> crate::api::Call<crate::models::DomainVerificationResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/domains",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_domain_verification_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/domains/{id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_organization_domain(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DomainVerificationResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/domains/{id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/domains/{id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn delete_organization_domain(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/domains/{id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn rotate_token_organization_domain(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DomainVerificationResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/domains/{id}/rotate-token",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn verify_now_organization_domain(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DomainVerificationResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/domains/{id}/verify-now",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
