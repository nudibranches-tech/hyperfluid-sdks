// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The agent verdicts API, from the client's
/// [`agent_verdicts`](crate::api::Hyperfluid::agent_verdicts).
#[derive(Clone)]
pub struct AgentVerdicts {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AgentVerdicts {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AgentVerdicts")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AgentVerdicts {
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

    /// `GET /api/v1/organizations/{organization_id}/agent-verdicts`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::AgentVerdictDto>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/agent-verdicts",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn lift(
        &self,
        organization_id: uuid::Uuid,
        verdict_id: uuid::Uuid,
        lift_agent_verdict_body: crate::models::LiftAgentVerdictBody,
    ) -> crate::api::Call<crate::models::AgentVerdictDto> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("verdict_id", verdict_id, "simple", false)
        .with_body_param(lift_agent_verdict_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
