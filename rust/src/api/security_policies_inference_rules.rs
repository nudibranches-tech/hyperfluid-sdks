// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The security policies inference rules API, from
/// [`SecurityPolicies::inference_rules`](crate::api::SecurityPolicies::inference_rules).
#[derive(Clone)]
pub struct SecurityPoliciesInferenceRules {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SecurityPoliciesInferenceRules {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SecurityPoliciesInferenceRules")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SecurityPoliciesInferenceRules {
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

    /// The organization's inference routing rules: the value in force of each, where it comes from,
    /// whether the organization may set it, and the platform vocabulary a certification comes from.
    ///
    /// `GET /api/v1/orgs/{organization_id}/security-policies/inference-rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::InferenceRulesView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/security-policies/inference-rules",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Set the organization's inference routing rules. Requires `organization:set_inference_rules`.
    ///
    /// Only the fields sent change; they are written in dependency order (overflow to the federation
    /// before overflow to external providers), and each change is recorded in the organization's
    /// audit log as `SecurityRuleChanged`. A value equal to the one in force is not written.
    /// Federation must be enabled on the installation; external overflow turns on only while
    /// federation overflow is on after the save; a certification comes from the platform vocabulary,
    /// and the certifications the platform requires of every organization stay.
    ///
    /// `PUT /api/v1/orgs/{organization_id}/security-policies/inference-rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 503).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        set_inference_rules_body: crate::models::SetInferenceRulesBody,
    ) -> crate::api::Call<crate::models::InferenceRulesView> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/orgs/{organization_id}/security-policies/inference-rules",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(set_inference_rules_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
