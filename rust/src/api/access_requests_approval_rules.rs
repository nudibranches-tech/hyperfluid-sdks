// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The access requests approval rules API, from
/// [`AccessRequests::approval_rules`](crate::api::AccessRequests::approval_rules).
#[derive(Clone)]
pub struct AccessRequestsApprovalRules {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AccessRequestsApprovalRules {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AccessRequestsApprovalRules")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AccessRequestsApprovalRules {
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

    /// How many approvers each kind of request needs in this organization.
    ///
    /// A rule never set reads as the built-in count of 1 with `is_default` set.
    ///
    /// `GET /api/v1/organizations/{organization_id}/approval-rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ApprovalRulesResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/approval-rules",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The applied changes of the organization's approval rules, newest first.
    ///
    /// Each entry says the rule, its count before and after, when it was applied
    /// and how many approvals the change carried. Who asked and who approved are
    /// named, without an address, only for a caller who holds `organization:update`
    /// or `request:audit`; for anyone else those fields are absent. A service
    /// account is refused.
    ///
    /// `GET /api/v1/organizations/{organization_id}/approval-rules/history`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_history(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ApprovalRuleHistoryEntry>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/approval-rules/history",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Proposes the recommended approval preset: one `approval_rule_change` request
    /// per rule whose count differs. Each is decided like any other request.
    ///
    /// `POST /api/v1/organizations/{organization_id}/approval-rules/preset`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 422).
    pub fn preset(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ApplyApprovalPresetResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/approval-rules/preset",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
