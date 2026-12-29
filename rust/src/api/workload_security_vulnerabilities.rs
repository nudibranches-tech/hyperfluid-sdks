// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`WorkloadSecurityVulnerabilities::export_harbor_vulnerabilities`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions {
    /// `json` (default), `csv` or `markdown`.
    pub format: Option<VulnerabilityExportFormat>,
}

impl WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { format: None }
    }

    /// Sets the `format` query parameter.
    #[must_use]
    pub fn format(mut self, format: impl Into<VulnerabilityExportFormat>) -> Self {
        self.format = Some(format.into());
        self
    }

    /// Sets the `format` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_format(mut self, format: Option<VulnerabilityExportFormat>) -> Self {
        self.format = format;
        self
    }
}

/// Query and header parameters of [`WorkloadSecurityVulnerabilities::export_org_vulnerabilities`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions {
    /// `json` (default), `csv` or `markdown`.
    pub format: Option<VulnerabilityExportFormat>,
}

impl WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { format: None }
    }

    /// Sets the `format` query parameter.
    #[must_use]
    pub fn format(mut self, format: impl Into<VulnerabilityExportFormat>) -> Self {
        self.format = Some(format.into());
        self
    }

    /// Sets the `format` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_format(mut self, format: Option<VulnerabilityExportFormat>) -> Self {
        self.format = format;
        self
    }
}

/// The workload security vulnerabilities API, from
/// [`WorkloadSecurity::vulnerabilities`](crate::api::WorkloadSecurity::vulnerabilities).
#[derive(Clone)]
pub struct WorkloadSecurityVulnerabilities {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for WorkloadSecurityVulnerabilities {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("WorkloadSecurityVulnerabilities")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl WorkloadSecurityVulnerabilities {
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

    /// Every vulnerability found in one environment's workloads.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/vulnerabilities/export`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 429, 500).
    pub fn export_harbor_vulnerabilities(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions>>,
    ) -> crate::api::Call<crate::models::VulnerabilityExport> {
        let WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions { format } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/vulnerabilities/export")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_optional_query_param("format", format)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The vulnerabilities of the named workloads of one environment.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/vulnerabilities/export`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 429, 500).
    pub fn export_selected_vulnerabilities(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        vulnerability_export_request: crate::models::VulnerabilityExportRequest,
    ) -> crate::api::Call<crate::models::VulnerabilityExport> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/vulnerabilities/export")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_body_param(vulnerability_export_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every vulnerability found in the organization's workloads, one entry per
    /// CVE, package and installed version, with the workloads it affects. Images
    /// without a usable scan are named in the file.
    ///
    /// `GET /api/v1/organizations/{organization_id}/workload-security/vulnerabilities/export`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 429, 500).
    pub fn export_org_vulnerabilities(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions>>,
    ) -> crate::api::Call<crate::models::VulnerabilityExport> {
        let WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions { format } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/workload-security/vulnerabilities/export",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("format", format)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
