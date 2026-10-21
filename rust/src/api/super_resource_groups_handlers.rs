// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The super resource groups handlers API, from the client's
/// [`super_resource_groups_handlers`](crate::api::Hyperfluid::super_resource_groups_handlers).
#[derive(Clone)]
pub struct SuperResourceGroupsHandlers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SuperResourceGroupsHandlers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SuperResourceGroupsHandlers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SuperResourceGroupsHandlers {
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

    /// `GET /api/v1/data-docks/{data_dock_id}/resource-groups`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_data_dock_resource_groups(
        &self,
        data_dock_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DataDockResourceGroupsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-docks/{data_dock_id}/resource-groups",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/data-docks/{data_dock_id}/resource-groups`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_data_dock_resource_groups(
        &self,
        data_dock_id: uuid::Uuid,
        update_data_dock_resource_groups_request_body: crate::models::UpdateDataDockResourceGroupsRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/data-docks/{data_dock_id}/resource-groups",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_body_param(update_data_dock_resource_groups_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
