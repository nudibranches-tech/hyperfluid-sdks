// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations ai API, from the client's
/// [`dev_workstations_ai`](crate::api::Hyperfluid::dev_workstations_ai).
#[derive(Clone)]
pub struct DevWorkstationsAi {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsAi {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsAi")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsAi {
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

    /// `POST /api/dev/workstations/{id}/ai/edit`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn edit_dev_workstation(
        &self,
        id: uuid::Uuid,
        ai_edit_request: crate::models::AiEditRequest,
    ) -> crate::api::Call<crate::models::AiEditResponse> {
        crate::request::Request::new(http::Method::POST, "/api/dev/workstations/{id}/ai/edit")
            .with_styled_path_param("id", &id, "simple", false)
            .with_body_param(ai_edit_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
