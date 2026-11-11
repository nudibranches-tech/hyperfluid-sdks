// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The decisions API, from the client's
/// [`decisions`](crate::api::Hyperfluid::decisions).
#[derive(Clone)]
pub struct Decisions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Decisions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Decisions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Decisions {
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

    /// Ask an organization's own decision `ModelServing` one or more closed
    /// questions about a state.
    ///
    /// `POST /api/v1/organizations/{organization_id}/model-servings/{name}/decisions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 402, 403, 404, 429, 502, 503, 504).
    pub fn decide_model_serving(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        system_one_request: crate::models::SystemOneRequest,
    ) -> crate::api::Call<crate::models::SystemOneResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/model-servings/{name}/decisions",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(system_one_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Ask a platform shared decision model (e.g. `decide-s`) one or more closed
    /// questions about a state. Metered and, when priced, debited per decision
    /// to the calling organization by the gateway (§7).
    ///
    /// `POST /api/v1/organizations/{organization_id}/shared-models/{name}/decisions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 402, 403, 404, 429, 502, 503, 504).
    pub fn decide_shared_model(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        system_one_request: crate::models::SystemOneRequest,
    ) -> crate::api::Call<crate::models::SystemOneResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/shared-models/{name}/decisions",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(system_one_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
