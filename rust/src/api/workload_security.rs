// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`WorkloadSecurity::list_restarts`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct WorkloadSecurityListRestartsOptions {
    /// The `window` query parameter.
    pub window: Option<String>,
}

impl WorkloadSecurityListRestartsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { window: None }
    }

    /// Sets the `window` query parameter.
    #[must_use]
    pub fn window(mut self, window: impl Into<String>) -> Self {
        self.window = Some(window.into());
        self
    }

    /// Sets the `window` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_window(mut self, window: Option<String>) -> Self {
        self.window = window;
        self
    }
}

/// The workload security API, from the client's
/// [`workload_security`](crate::api::Hyperfluid::workload_security).
#[derive(Clone)]
pub struct WorkloadSecurity {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for WorkloadSecurity {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("WorkloadSecurity")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl WorkloadSecurity {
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

    /// The cve policies API, with the options of this one.
    #[must_use]
    pub fn cve_policies(&self) -> super::WorkloadSecurityCvePolicies {
        super::WorkloadSecurityCvePolicies::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The settings API, with the options of this one.
    #[must_use]
    pub fn settings(&self) -> super::WorkloadSecuritySettings {
        super::WorkloadSecuritySettings::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The workloads API, with the options of this one.
    #[must_use]
    pub fn workloads(&self) -> super::WorkloadSecurityWorkloads {
        super::WorkloadSecurityWorkloads::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The harbor-aggregate form of the per-workload observed-flow read
    /// (`reads::declared_network_and_observed`) — same Hubble/VictoriaMetrics
    /// PromQL shape (`flows::observed_flows_for_namespaces`, reusing
    /// `flows.rs`), summed across every namespace the harbor's workloads
    /// currently run in (normally one — ADR-0031), and the same `available:
    /// false` degradation when Hubble metrics are absent.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/flows`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_flows(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ObservedFlows> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/flows",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_map_badges(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::MapBadge>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `restart_count`/`last_termination_*` come from the latest inventory
    /// snapshot; `restarts_1h`/`restarts_24h` are read from VictoriaMetrics
    /// (`increase(kube_pod_container_status_restarts_total{...}[window])`),
    /// namespace values gated through `PromIdent` (the same injection guard
    /// every other PromQL builder in this crate uses — see `flows.rs`'s module
    /// doc). `None` for both windows when VictoriaMetrics is unreachable or the
    /// metric is absent — degrades, never 500s.
    ///
    /// `?window=1h` or `?window=24h` runs only that one PromQL query, leaving the
    /// other window `None` in every row (one backend round trip instead of two).
    /// Any other value (including unset) keeps the original both-windows
    /// behaviour — `window` NEVER reaches the PromQL string itself (that stays a
    /// hardcoded `"1h"`/`"24h"` literal either way), only selects which of the
    /// two fixed queries to skip, so this cannot become an injection vector.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/restarts`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_restarts(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<WorkloadSecurityListRestartsOptions>>,
    ) -> crate::api::Call<Vec<crate::models::RestartRow>> {
        let WorkloadSecurityListRestartsOptions { window } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/restarts")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_optional_query_param("window", window)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_image(
        &self,
        organization_id: uuid::Uuid,
        digest: &str,
    ) -> crate::api::Call<crate::models::ImageScanDetail> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/workload-security/images/{digest}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("digest", digest)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/workload-security/overview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn retrieve_overview(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrganizationWorkloadView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/workload-security/overview",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/workload-security/rescan`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 429, 500).
    pub fn rescan(
        &self,
        organization_id: uuid::Uuid,
        org_rescan_request_body: crate::models::OrgRescanRequestBody,
    ) -> crate::api::Call<crate::models::RescanResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/workload-security/rescan",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(org_rescan_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
