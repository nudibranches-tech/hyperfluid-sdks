// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The ontology link types API, from
/// [`Ontology::link_types`](crate::api::Ontology::link_types).
#[derive(Clone)]
pub struct OntologyLinkTypes {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OntologyLinkTypes {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OntologyLinkTypes")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OntologyLinkTypes {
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

    /// `GET /api/v1/orgs/{organization_id}/ontology/link-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::LinkType>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/link-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/orgs/{organization_id}/ontology/link-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_link_type_request: crate::models::CreateLinkTypeRequest,
    ) -> crate::api::Call<crate::models::LinkType> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/link-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_link_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        link_type_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::LinkType> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("link_type_id", &link_type_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        link_type_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("link_type_id", &link_type_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        link_type_id: uuid::Uuid,
        update_link_type_request: crate::models::UpdateLinkTypeRequest,
    ) -> crate::api::Call<crate::models::LinkType> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("link_type_id", &link_type_id, "simple", false)
        .with_body_param(update_link_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
