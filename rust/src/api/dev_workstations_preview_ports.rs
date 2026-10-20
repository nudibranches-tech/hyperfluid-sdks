// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations preview ports API, from the client's
/// [`dev_workstations_preview_ports`](crate::api::Hyperfluid::dev_workstations_preview_ports).
#[derive(Clone)]
pub struct DevWorkstationsPreviewPorts {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsPreviewPorts {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsPreviewPorts")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsPreviewPorts {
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

    /// `GET /api/dev/workstations/{id}/ports`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn list_dev_workstation_ports(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PreviewPortsResponse> {
        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/ports")
            .with_styled_path_param("id", &id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
