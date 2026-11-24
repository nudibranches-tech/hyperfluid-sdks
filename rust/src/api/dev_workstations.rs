// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstations::delete_dev_workstation`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsDeleteDevWorkstationOptions {
    /// Delete the workstation without taking the final restore point of its workspace
    /// (ADR-0063 D9). The workspace is lost with the workstation. Audited. Defaults to `false`.
    pub skip_final_backup: Option<bool>,
}

impl DevWorkstationsDeleteDevWorkstationOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            skip_final_backup: None,
        }
    }

    /// Sets the `skip_final_backup` query parameter.
    #[must_use]
    pub fn skip_final_backup(mut self, skip_final_backup: impl Into<bool>) -> Self {
        self.skip_final_backup = Some(skip_final_backup.into());
        self
    }

    /// Sets the `skip_final_backup` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_skip_final_backup(mut self, skip_final_backup: Option<bool>) -> Self {
        self.skip_final_backup = skip_final_backup;
        self
    }
}

/// The dev workstations API, from the client's
/// [`dev_workstations`](crate::api::Hyperfluid::dev_workstations).
#[derive(Clone)]
pub struct DevWorkstations {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstations {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstations")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstations {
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

    /// The terminals API, with the options of this one.
    #[must_use]
    pub fn terminals(&self) -> super::DevWorkstationsTerminals {
        super::DevWorkstationsTerminals::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/dev/workstations`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_dev_workstations(
        &self,
    ) -> crate::api::Call<Vec<crate::models::DevWorkstationResponse>> {
        crate::request::Request::new(http::Method::GET, "/api/dev/workstations")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `POST /api/dev/workstations`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 429, 500).
    pub fn create_dev_workstation(
        &self,
        create_dev_workstation_request: crate::models::CreateDevWorkstationRequest,
    ) -> crate::api::Call<crate::models::DevWorkstationResponse> {
        crate::request::Request::new(http::Method::POST, "/api/dev/workstations")
            .with_body_param(create_dev_workstation_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_dev_workstation(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DevWorkstationResponse> {
        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}")
            .with_styled_path_param("id", id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `DELETE /api/dev/workstations/{id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500, 503).
    pub fn delete_dev_workstation(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsDeleteDevWorkstationOptions>>,
    ) -> crate::api::Call<()> {
        let DevWorkstationsDeleteDevWorkstationOptions { skip_final_backup } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::DELETE, "/api/dev/workstations/{id}")
            .with_styled_path_param("id", id, "simple", false)
            .with_optional_query_param("skip_final_backup", skip_final_backup)
            .with_options(&self.options)
            .empty(&self.cfg)
    }

    /// `PATCH /api/dev/workstations/{id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_dev_workstation(
        &self,
        id: uuid::Uuid,
        update_dev_workstation_request: crate::models::UpdateDevWorkstationRequest,
    ) -> crate::api::Call<crate::models::DevWorkstationResponse> {
        crate::request::Request::new(http::Method::PATCH, "/api/dev/workstations/{id}")
            .with_styled_path_param("id", id, "simple", false)
            .with_body_param(update_dev_workstation_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/egress`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_dev_workstation_egress(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DevWorkstationEgressResponse> {
        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/egress")
            .with_styled_path_param("id", id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `PATCH /api/dev/workstations/{id}/network`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_dev_workstation_network(
        &self,
        id: uuid::Uuid,
        update_dev_workstation_network_request: crate::models::UpdateDevWorkstationNetworkRequest,
    ) -> crate::api::Call<crate::models::DevWorkstationEgressResponse> {
        crate::request::Request::new(http::Method::PATCH, "/api/dev/workstations/{id}/network")
            .with_styled_path_param("id", id, "simple", false)
            .with_body_param(update_dev_workstation_network_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// The skill registries this workstation attaches, read straight off its CR.
    ///
    /// `GET /api/dev/workstations/{id}/skill-registries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_dev_workstation_skill_registries(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::WorkstationSkillRegistriesResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/skill-registries",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Replace the workstation's attached skill registries.
    ///
    /// A replace, not a merge: the request carries the complete list, so an empty
    /// one detaches everything. The operator watches the registry CRs and fans a
    /// change out onto the workstations referencing them, so this patch is all the
    /// console has to do — no pod restart, no ConfigMap written from here.
    ///
    /// Follows [`update_dev_workstation_network`]: owner-scoped, validate, patch the
    /// CR, read the result back so the response reflects what the cluster now holds.
    ///
    /// `PATCH /api/dev/workstations/{id}/skill-registries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_dev_workstation_skill_registries(
        &self,
        id: uuid::Uuid,
        update_workstation_skill_registries_request: crate::models::UpdateWorkstationSkillRegistriesRequest,
    ) -> crate::api::Call<crate::models::WorkstationSkillRegistriesResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/dev/workstations/{id}/skill-registries",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_body_param(update_workstation_skill_registries_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
