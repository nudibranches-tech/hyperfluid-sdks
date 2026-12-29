// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The egress lists API, from
/// [`Egress::lists`](crate::api::Egress::lists).
#[derive(Clone)]
pub struct EgressLists {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for EgressLists {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("EgressLists")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl EgressLists {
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

    /// The items API, with the options of this one.
    #[must_use]
    pub fn items(&self) -> super::EgressListsItems {
        super::EgressListsItems::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The environment's egress lists, each with its items' status and who
    /// attaches it.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::EgressListDto>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create an egress list. Each item is proposed until the organization's
    /// list holds it; with `accept: true` a reviewer accepts what the platform
    /// offers in the same step.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_egress_list_request: crate::models::CreateEgressListRequest,
    ) -> crate::api::Call<crate::models::EgressListDto> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_egress_list_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One egress list.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        list_name: &str,
    ) -> crate::api::Call<crate::models::EgressListDto> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("list_name", list_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Replace a list's items and texts. An edited item is a new item: a refusal of the old one no
    /// longer applies, and it is proposed again.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        list_name: &str,
        update_egress_list_request: crate::models::UpdateEgressListRequest,
    ) -> crate::api::Call<crate::models::EgressListDto> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("list_name", list_name)
        .with_body_param(update_egress_list_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a list nothing attaches.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        list_name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("list_name", list_name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// What saving the list touches: every resource that attaches it.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/impact`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_impact(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        list_name: &str,
    ) -> crate::api::Call<crate::models::EgressListImpactResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/impact")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("list_name", list_name)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
