// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The egress lists items API, from
/// [`EgressLists::items`](crate::api::EgressLists::items).
#[derive(Clone)]
pub struct EgressListsItems {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for EgressListsItems {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("EgressListsItems")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl EgressListsItems {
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

    /// Add one item to a list ("Add to a list" from a dropped flow): one
    /// destination with exactly one port entry. Another port of a destination
    /// already in the list is another item; an item the list holds is left as is.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/items`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        list_name: &str,
        add_egress_item_request: crate::models::AddEgressItemRequest,
    ) -> crate::api::Call<crate::models::EgressItemDto> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/items")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("list_name", list_name)
            .with_body_param(add_egress_item_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Remove one destination from a list.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/items/{item_key}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        list_name: &str,
        item_key: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/items/{item_key}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("list_name", list_name)
            .with_path_param("item_key", item_key)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
