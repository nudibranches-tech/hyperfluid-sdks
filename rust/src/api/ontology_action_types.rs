// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The ontology action types API, from
/// [`Ontology::action_types`](crate::api::Ontology::action_types).
#[derive(Clone)]
pub struct OntologyActionTypes {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OntologyActionTypes {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OntologyActionTypes")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OntologyActionTypes {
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

    /// `GET /api/v1/orgs/{organization_id}/ontology/action-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ActionType>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/action-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/orgs/{organization_id}/ontology/action-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_action_type_request: crate::models::CreateActionTypeRequest,
    ) -> crate::api::Call<crate::models::ActionType> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/action-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_action_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        action_type_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ActionType> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("action_type_id", &action_type_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        action_type_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("action_type_id", &action_type_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        action_type_id: uuid::Uuid,
        update_action_type_request: crate::models::UpdateActionTypeRequest,
    ) -> crate::api::Call<crate::models::ActionType> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("action_type_id", &action_type_id, "simple", false)
        .with_body_param(update_action_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Execute an action type: build one constrained DML statement from the
    /// validated parameters and run it through the caller's JWT.
    ///
    /// `POST /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}/execute`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn execute(
        &self,
        organization_id: uuid::Uuid,
        action_type_id: uuid::Uuid,
        execute_action_request: crate::models::ExecuteActionRequest,
    ) -> crate::api::Call<crate::models::ActionResult> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}/execute",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("action_type_id", &action_type_id, "simple", false)
        .with_body_param(execute_action_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
