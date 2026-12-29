// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`AlertRuleTemplates::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AlertRuleTemplatesListOptions {
    /// Only the templates of this resource kind.
    pub resource_kind: Option<ResourceKind>,
}

impl AlertRuleTemplatesListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            resource_kind: None,
        }
    }

    /// Sets the `resource_kind` query parameter.
    #[must_use]
    pub fn resource_kind(mut self, resource_kind: impl Into<ResourceKind>) -> Self {
        self.resource_kind = Some(resource_kind.into());
        self
    }

    /// Sets the `resource_kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_kind(mut self, resource_kind: Option<ResourceKind>) -> Self {
        self.resource_kind = resource_kind;
        self
    }
}

/// The alert rule templates API, from the client's
/// [`alert_rule_templates`](crate::api::Hyperfluid::alert_rule_templates).
#[derive(Clone)]
pub struct AlertRuleTemplates {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AlertRuleTemplates {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AlertRuleTemplates")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AlertRuleTemplates {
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

    /// `GET /api/v1/organizations/{organization_id}/alert-rule-templates`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AlertRuleTemplatesListOptions>>,
    ) -> crate::api::Call<crate::models::AlertRuleTemplatesResponse> {
        let AlertRuleTemplatesListOptions { resource_kind } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/alert-rule-templates",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("resource_kind", resource_kind)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn instantiate(
        &self,
        organization_id: uuid::Uuid,
        template_id: &str,
        instantiate_alert_rule_template_body: crate::models::InstantiateAlertRuleTemplateBody,
    ) -> crate::api::Call<crate::models::AlertRuleDto> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_path_param("template_id", template_id)
            .with_body_param(instantiate_alert_rule_template_body)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
