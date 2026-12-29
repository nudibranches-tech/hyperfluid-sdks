// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The security policies API, from the client's
/// [`security_policies`](crate::api::Hyperfluid::security_policies).
#[derive(Clone)]
pub struct SecurityPolicies {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SecurityPolicies {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SecurityPolicies")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SecurityPolicies {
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

    /// The inference rules API, with the options of this one.
    #[must_use]
    pub fn inference_rules(&self) -> super::SecurityPoliciesInferenceRules {
        super::SecurityPoliciesInferenceRules::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// Effective security policies for the organization.
    ///
    /// `GET /api/v1/orgs/{organization_id}/security-policies`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrgSecurityPoliciesResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/security-policies",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
