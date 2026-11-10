// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The workload security cve policies rules API, from
/// [`WorkloadSecurityCvePolicies::rules`](crate::api::WorkloadSecurityCvePolicies::rules).
#[derive(Clone)]
pub struct WorkloadSecurityCvePoliciesRules {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for WorkloadSecurityCvePoliciesRules {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("WorkloadSecurityCvePoliciesRules")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl WorkloadSecurityCvePoliciesRules {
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

    /// Add an organization rule. It applies on top of the platform's: an
    /// organization can tighten its posture, never loosen it.
    ///
    /// `POST /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        cve_rule_input: crate::models::CveRuleInput,
    ) -> crate::api::Call<crate::models::CveRule> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(cve_rule_input)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        rule_id: uuid::Uuid,
        cve_rule_input: crate::models::CveRuleInput,
    ) -> crate::api::Call<crate::models::CveRule> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("rule_id", rule_id, "simple", false)
            .with_body_param(cve_rule_input)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(&self, organization_id: uuid::Uuid, rule_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("rule_id", rule_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
