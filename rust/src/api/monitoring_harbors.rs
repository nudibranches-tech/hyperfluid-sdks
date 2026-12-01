// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`MonitoringHarbors::retrieve_container_apps_usage`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringHarborsRetrieveContainerAppsUsageOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
}

impl MonitoringHarborsRetrieveContainerAppsUsageOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            from: None,
            to: None,
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
    }

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `from` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_from(mut self, from: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = from;
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `to` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_to(mut self, to: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = to;
        self
    }
}

/// Query and header parameters of [`MonitoringHarbors::retrieve_virtual_machines_usage`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringHarborsRetrieveVirtualMachinesUsageOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
}

impl MonitoringHarborsRetrieveVirtualMachinesUsageOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            from: None,
            to: None,
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
    }

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `from` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_from(mut self, from: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = from;
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `to` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_to(mut self, to: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = to;
        self
    }
}

/// The monitoring harbors API, from
/// [`Monitoring::harbors`](crate::api::Monitoring::harbors).
#[derive(Clone)]
pub struct MonitoringHarbors {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for MonitoringHarbors {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("MonitoringHarbors")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl MonitoringHarbors {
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

    /// The github runners API, with the options of this one.
    #[must_use]
    pub fn github_runners(&self) -> super::MonitoringHarborsGithubRunners {
        super::MonitoringHarborsGithubRunners::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// Resource usage of every container app of an environment.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/container-apps/usage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn retrieve_container_apps_usage(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<MonitoringHarborsRetrieveContainerAppsUsageOptions>>,
    ) -> crate::api::Call<crate::models::ContainerAppsUsageResponse> {
        let MonitoringHarborsRetrieveContainerAppsUsageOptions { range, from, to } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/container-apps/usage")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_optional_query_param("range", range)
            .with_optional_query_param("from", from)
            .with_optional_query_param("to", to)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// CPU and memory of every virtual machine of an environment.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/virtual-machines/usage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn retrieve_virtual_machines_usage(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<MonitoringHarborsRetrieveVirtualMachinesUsageOptions>>,
    ) -> crate::api::Call<crate::models::VirtualMachinesUsageResponse> {
        let MonitoringHarborsRetrieveVirtualMachinesUsageOptions { range, from, to } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/virtual-machines/usage")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_optional_query_param("range", range)
            .with_optional_query_param("from", from)
            .with_optional_query_param("to", to)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Current fill of every volume of an environment.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/volumes/usage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn retrieve_volumes_usage(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::VolumesUsageResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/volumes/usage",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
