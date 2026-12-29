// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`AlertingSettings::list_organization_alerting_events`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AlertingSettingsListOrganizationAlertingEventsOptions {
    /// Page size, 50 by default and at most 500.
    pub limit: Option<i64>,
    /// Id of the last event of the previous page: returns the events older
    /// than it. Omit for the newest ones.
    pub before: Option<uuid::Uuid>,
}

impl AlertingSettingsListOrganizationAlertingEventsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            before: None,
        }
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `before` query parameter.
    #[must_use]
    pub fn before(mut self, before: impl Into<uuid::Uuid>) -> Self {
        self.before = Some(before.into());
        self
    }

    /// Sets the `before` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_before(mut self, before: Option<uuid::Uuid>) -> Self {
        self.before = before;
        self
    }
}

/// The alerting settings API, from the client's
/// [`alerting_settings`](crate::api::Hyperfluid::alerting_settings).
#[derive(Clone)]
pub struct AlertingSettings {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AlertingSettings {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AlertingSettings")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AlertingSettings {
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

    /// The bindings API, with the options of this one.
    #[must_use]
    pub fn bindings(&self) -> super::AlertingSettingsBindings {
        super::AlertingSettingsBindings::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The channels API, with the options of this one.
    #[must_use]
    pub fn channels(&self) -> super::AlertingSettingsChannels {
        super::AlertingSettingsChannels::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The thresholds API, with the options of this one.
    #[must_use]
    pub fn thresholds(&self) -> super::AlertingSettingsThresholds {
        super::AlertingSettingsThresholds::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/alerting/events`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_alerting_events(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AlertingSettingsListOrganizationAlertingEventsOptions>>,
    ) -> crate::api::Call<Vec<crate::models::AlertEventDto>> {
        let AlertingSettingsListOrganizationAlertingEventsOptions { limit, before } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/alerting/events",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("before", before)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
