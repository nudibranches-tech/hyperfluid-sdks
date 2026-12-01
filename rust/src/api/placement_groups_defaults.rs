// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The placement groups defaults API, from
/// [`PlacementGroups::defaults`](crate::api::PlacementGroups::defaults).
#[derive(Clone)]
pub struct PlacementGroupsDefaults {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for PlacementGroupsDefaults {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("PlacementGroupsDefaults")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl PlacementGroupsDefaults {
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

    /// The defaults the organization has set itself, per product, at
    /// organization level and per harbor.
    ///
    /// `GET /api/v1/organizations/{organization_id}/placement-groups/defaults`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PlacementDefaults> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/placement-groups/defaults",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Set, or clear, the organization's default placement for one product at
    /// organization level or in one harbor.
    ///
    /// The group must already be usable by the organization: a default never
    /// gives access. The default applies to the next workload created without a
    /// choice; nothing running moves or restarts.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/placement-groups/defaults`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        set_placement_default_request: crate::models::SetPlacementDefaultRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/placement-groups/defaults",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(set_placement_default_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
