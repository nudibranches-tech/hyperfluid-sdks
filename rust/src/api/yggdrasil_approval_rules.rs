// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil approval rules API, from
/// [`Yggdrasil::approval_rules`](crate::api::Yggdrasil::approval_rules).
#[derive(Clone)]
pub struct YggdrasilApprovalRules {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilApprovalRules {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilApprovalRules")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilApprovalRules {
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

    /// The catalog's approval rules in the order they are evaluated. The first read of a catalog writes
    /// its default rules (those of its preset).
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::YggApprovalRule>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Add an approval rule to the catalog. Only a holder of `GroupUpdate` does, as for the settings.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 422).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        rule_draft: crate::models::RuleDraft,
    ) -> crate::api::Call<crate::models::YggApprovalRule> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(rule_draft)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The approvals a version needs under the catalog's rules, with their reasons: a drafted Spec (a
    /// version card of the creation flow) or a Change, against the version its product's Production
    /// runs. `needed` empty: no approval needed. A read: nothing is written but a catalog's default
    /// rules on its first read.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/evaluate`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn evaluate(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        evaluate_rules_request: crate::models::EvaluateRulesRequest,
    ) -> crate::api::Call<crate::models::RulesEvaluation> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/evaluate")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_body_param(evaluate_rules_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Who changed which approval rule, when, and from what: newest first, the last 200 changes.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/history`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_history(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::RuleHistoryEntry>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/history")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Replace an approval rule, as the caller saw it at `version`. A save that changes nothing keeps
    /// the version.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/{rule_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        rule_id: uuid::Uuid,
        update_rule_request: crate::models::UpdateRuleRequest,
    ) -> crate::api::Call<crate::models::YggApprovalRule> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/{rule_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("rule_id", rule_id, "simple", false)
            .with_body_param(update_rule_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete an approval rule; its history stays.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/{rule_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        rule_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/{rule_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("rule_id", rule_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }
}
