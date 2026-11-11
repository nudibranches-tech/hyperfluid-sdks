// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The identity providers API, from the client's
/// [`identity_providers`](crate::api::Hyperfluid::identity_providers).
#[derive(Clone)]
pub struct IdentityProviders {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for IdentityProviders {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("IdentityProviders")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl IdentityProviders {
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

    /// `GET /api/v1/organizations/{organization_id}/identity-providers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::IdentityProviderList> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/identity-providers",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/identity-providers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_identity_provider_request: crate::models::CreateIdentityProviderRequest,
    ) -> crate::api::Call<crate::models::IdentityProvider> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/identity-providers",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_identity_provider_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn saml_metadata(
        &self,
        organization_id: uuid::Uuid,
        import_saml_metadata_request: crate::models::ImportSamlMetadataRequest,
    ) -> crate::api::Call<crate::models::SamlMetadata> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/identity-providers/saml-metadata",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(import_saml_metadata_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        alias: &str,
    ) -> crate::api::Call<crate::models::IdentityProvider> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/identity-providers/{alias}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("alias", alias)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/identity-providers/{alias}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        alias: &str,
        update_identity_provider_request: crate::models::UpdateIdentityProviderRequest,
    ) -> crate::api::Call<crate::models::IdentityProvider> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/identity-providers/{alias}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("alias", alias)
        .with_body_param(update_identity_provider_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 500).
    pub fn delete(&self, organization_id: uuid::Uuid, alias: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/identity-providers/{alias}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("alias", alias)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
