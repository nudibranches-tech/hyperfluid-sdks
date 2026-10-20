// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations egress allowlists API, from the client's
/// [`dev_workstations_egress_allowlists`](crate::api::Hyperfluid::dev_workstations_egress_allowlists).
#[derive(Clone)]
pub struct DevWorkstationsEgressAllowlists {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsEgressAllowlists {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsEgressAllowlists")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsEgressAllowlists {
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

    /// List every `EgressAllowlist` in a harbor's workstation namespace.
    ///
    /// `GET /api/dev/harbors/{harbor_id}/egress-allowlists`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_dev_harbor_egress_allowlists(
        &self,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::EgressAllowlistResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/harbors/{harbor_id}/egress-allowlists",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a new `EgressAllowlist` in a harbor's workstation namespace.
    ///
    /// `POST /api/dev/harbors/{harbor_id}/egress-allowlists`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn create_dev_harbor_egress_allowlist(
        &self,
        harbor_id: uuid::Uuid,
        create_or_update_egress_allowlist_request: crate::models::CreateOrUpdateEgressAllowlistRequest,
    ) -> crate::api::Call<crate::models::EgressAllowlistResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/harbors/{harbor_id}/egress-allowlists",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(create_or_update_egress_allowlist_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get a single `EgressAllowlist` by name.
    ///
    /// `GET /api/dev/harbors/{harbor_id}/egress-allowlists/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_dev_harbor_egress_allowlist(
        &self,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::EgressAllowlistResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/harbors/{harbor_id}/egress-allowlists/{name}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Replace an existing `EgressAllowlist`'s `display_name`/`description`/`fqdns`.
    /// The name (`{name}` path segment) is immutable.
    ///
    /// `PUT /api/dev/harbors/{harbor_id}/egress-allowlists/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_dev_harbor_egress_allowlist(
        &self,
        harbor_id: uuid::Uuid,
        name: &str,
        create_or_update_egress_allowlist_request: crate::models::CreateOrUpdateEgressAllowlistRequest,
    ) -> crate::api::Call<crate::models::EgressAllowlistResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/dev/harbors/{harbor_id}/egress-allowlists/{name}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(create_or_update_egress_allowlist_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete an `EgressAllowlist` by name. Not idempotent: 404 if it does not
    /// exist (unlike most CRD deletes in this module) so a caller removing a
    /// workstation's reference can distinguish "already gone" from a typo.
    ///
    /// Refuses (409) when a `DevWorkstation` or `ForgejoRunner` still references
    /// this name: deleting it out from under them used to be silent — the CR kept
    /// the dangling name, the operator narrowed the egress policy without
    /// telling anyone, and PATCHing the workload to fix it hit the very
    /// existence check this delete should have applied. The 409 body's `fields`
    /// names every still-referencing resource as `"workstation:<name>"` /
    /// `"runner:<name>"`.
    ///
    /// `DELETE /api/dev/harbors/{harbor_id}/egress-allowlists/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete_dev_harbor_egress_allowlist(
        &self,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/dev/harbors/{harbor_id}/egress-allowlists/{name}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
