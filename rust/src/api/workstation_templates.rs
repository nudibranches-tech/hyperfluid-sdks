// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The workstation templates API, from the client's
/// [`workstation_templates`](crate::api::Hyperfluid::workstation_templates).
#[derive(Clone)]
pub struct WorkstationTemplates {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for WorkstationTemplates {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("WorkstationTemplates")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl WorkstationTemplates {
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

    /// List all workstation templates the authenticated user is entitled to see:
    /// platform templates (visible to all) + org-scoped templates in any of the
    /// user's orgs + user-scoped templates owned by the user.
    ///
    /// `GET /api/workstation-templates`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(&self) -> crate::api::Call<Vec<crate::models::WorkstationTemplateResponse>> {
        crate::request::Request::new(http::Method::GET, "/api/workstation-templates")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Create a new org- or user-scoped workstation template.
    /// Platform-scoped templates are managed via the Helm chart.
    ///
    /// `POST /api/workstation-templates`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn create(
        &self,
        create_workstation_template_request: crate::models::CreateWorkstationTemplateRequest,
    ) -> crate::api::Call<crate::models::WorkstationTemplateResponse> {
        crate::request::Request::new(http::Method::POST, "/api/workstation-templates")
            .with_body_param(create_workstation_template_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// List the base images the template authoring form may offer: the images
    /// allowed by the `DEV_WORKSTATION_VETTED_BASE_IMAGES` environment variable
    /// plus the platform default, minus the ones `DEV_WORKSTATION_RETIRED_BASE_IMAGES`
    /// retired. A retired base stays vetted — a template already on it keeps
    /// working and stays editable — it is just no longer offered for a new one.
    ///
    /// `GET /api/workstation-templates/vetted-bases`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_vetted_bases(&self) -> crate::api::Call<Vec<crate::models::VettedBaseResponse>> {
        crate::request::Request::new(http::Method::GET, "/api/workstation-templates/vetted-bases")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Get a single workstation template by its CRD name.
    ///
    /// `GET /api/workstation-templates/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        name: &str,
    ) -> crate::api::Call<crate::models::WorkstationTemplateResponse> {
        crate::request::Request::new(http::Method::GET, "/api/workstation-templates/{name}")
            .with_path_param("name", name)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Update an existing workstation template. Only the owning org/user may edit;
    /// platform templates are immutable via the API.
    ///
    /// `PUT /api/workstation-templates/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update(
        &self,
        name: &str,
        update_workstation_template_request: crate::models::UpdateWorkstationTemplateRequest,
    ) -> crate::api::Call<crate::models::WorkstationTemplateResponse> {
        crate::request::Request::new(http::Method::PUT, "/api/workstation-templates/{name}")
            .with_path_param("name", name)
            .with_body_param(update_workstation_template_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Delete a workstation template. Only the owning org/user may delete.
    ///
    /// `DELETE /api/workstation-templates/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(&self, name: &str) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/workstation-templates/{name}")
            .with_path_param("name", name)
            .with_options(&self.options)
            .empty(&self.cfg)
    }
}
