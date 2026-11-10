// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`WorkloadSecurityCvePolicies::list_enforcements`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct WorkloadSecurityCvePoliciesListEnforcementsOptions {
    /// Only violations still open (default true).
    pub include_released: Option<bool>,
}

impl WorkloadSecurityCvePoliciesListEnforcementsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            include_released: None,
        }
    }

    /// Sets the `include_released` query parameter.
    #[must_use]
    pub fn include_released(mut self, include_released: impl Into<bool>) -> Self {
        self.include_released = Some(include_released.into());
        self
    }

    /// Sets the `include_released` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_include_released(mut self, include_released: Option<bool>) -> Self {
        self.include_released = include_released;
        self
    }
}

/// The workload security cve policies API, from
/// [`WorkloadSecurity::cve_policies`](crate::api::WorkloadSecurity::cve_policies).
#[derive(Clone)]
pub struct WorkloadSecurityCvePolicies {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for WorkloadSecurityCvePolicies {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("WorkloadSecurityCvePolicies")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl WorkloadSecurityCvePolicies {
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

    /// The rules API, with the options of this one.
    #[must_use]
    pub fn rules(&self) -> super::WorkloadSecurityCvePoliciesRules {
        super::WorkloadSecurityCvePoliciesRules::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// The CVE policy rules that apply to the organization: the platform's
    /// (read-only) and its own.
    ///
    /// `GET /api/v1/organizations/{organization_id}/workload-security/cve-policies`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrgCvePolicyView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/workload-security/cve-policies",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The organization's CVE policy violations and what was done about them.
    ///
    /// `GET /api/v1/organizations/{organization_id}/workload-security/cve-policies/enforcements`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_enforcements(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<WorkloadSecurityCvePoliciesListEnforcementsOptions>>,
    ) -> crate::api::Call<Vec<crate::models::CveEnforcement>> {
        let WorkloadSecurityCvePoliciesListEnforcementsOptions { include_released } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/workload-security/cve-policies/enforcements",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("include_released", include_released)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
