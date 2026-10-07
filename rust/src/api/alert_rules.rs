// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The alert rules API, from the client's
/// [`alert_rules`](crate::api::Hyperfluid::alert_rules).
#[derive(Clone)]
pub struct AlertRules {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AlertRules {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AlertRules")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AlertRules {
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

    /// `GET /api/v1/organizations/{organization_id}/alerting/alertable-panels`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_alerting_alertable_panels(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::AlertablePanelDto>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/alerting/alertable-panels",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/alerting/rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_alerting_rules(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::AlertRuleDto>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/alerting/rules",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/alerting/rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create_organization_alerting_rule(
        &self,
        organization_id: uuid::Uuid,
        alert_rule_body: crate::models::AlertRuleBody,
    ) -> crate::api::Call<crate::models::AlertRuleDto> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/alerting/rules",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(alert_rule_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_organization_alerting_rule(
        &self,
        organization_id: uuid::Uuid,
        rule_id: uuid::Uuid,
        alert_rule_body: crate::models::AlertRuleBody,
    ) -> crate::api::Call<crate::models::AlertRuleDto> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/alerting/rules/{rule_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("rule_id", &rule_id, "simple", false)
        .with_body_param(alert_rule_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_organization_alerting_rule(
        &self,
        organization_id: uuid::Uuid,
        rule_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/alerting/rules/{rule_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("rule_id", &rule_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
