// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The ontology object types API, from
/// [`Ontology::object_types`](crate::api::Ontology::object_types).
#[derive(Clone)]
pub struct OntologyObjectTypes {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OntologyObjectTypes {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OntologyObjectTypes")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OntologyObjectTypes {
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

    /// The instances API, with the options of this one.
    #[must_use]
    pub fn instances(&self) -> super::OntologyObjectTypesInstances {
        super::OntologyObjectTypesInstances::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// `GET /api/v1/orgs/{organization_id}/ontology/object-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ObjectType>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/object-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/orgs/{organization_id}/ontology/object-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_object_type_request: crate::models::CreateObjectTypeRequest,
    ) -> crate::api::Call<crate::models::ObjectType> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/object-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_object_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ObjectTypeWithProperties> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        update_object_type_request: crate::models::UpdateObjectTypeRequest,
    ) -> crate::api::Call<crate::models::ObjectType> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
        .with_body_param(update_object_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn create_property(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        create_property_definition_request: crate::models::CreatePropertyDefinitionRequest,
    ) -> crate::api::Call<crate::models::PropertyDefinition> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
        .with_body_param(create_property_definition_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
