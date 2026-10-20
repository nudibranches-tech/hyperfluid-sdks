// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The ontology properties API, from
/// [`Ontology::properties`](crate::api::Ontology::properties).
#[derive(Clone)]
pub struct OntologyProperties {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OntologyProperties {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OntologyProperties")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OntologyProperties {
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

    /// `DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        property_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("property_id", &property_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        property_id: uuid::Uuid,
        update_property_definition_request: crate::models::UpdatePropertyDefinitionRequest,
    ) -> crate::api::Call<crate::models::PropertyDefinition> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("property_id", &property_id, "simple", false)
        .with_body_param(update_property_definition_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
