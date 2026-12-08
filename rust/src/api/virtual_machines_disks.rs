// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`VirtualMachinesDisks::detach`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct VirtualMachinesDisksDetachOptions {
    /// Why the disk of a desktop that is not yours is detached (1 to 500
    /// characters). Required when the virtual machine is a desktop and the
    /// caller is not its owner, where the change is break-glass (ADR-0078,
    /// C-BG-1) and is audited with it; ignored otherwise.
    pub reason: Option<String>,
    /// `restart` (absent) stages the detach until the next restart; `now`
    /// detaches it from a running guest at once and applies every other
    /// pending data-disk change with it.
    pub apply: Option<DiskApplyMode>,
}

impl VirtualMachinesDisksDetachOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            reason: None,
            apply: None,
        }
    }

    /// Sets the `reason` query parameter.
    #[must_use]
    pub fn reason(mut self, reason: impl Into<String>) -> Self {
        self.reason = Some(reason.into());
        self
    }

    /// Sets the `reason` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_reason(mut self, reason: Option<String>) -> Self {
        self.reason = reason;
        self
    }

    /// Sets the `apply` query parameter.
    #[must_use]
    pub fn apply(mut self, apply: impl Into<DiskApplyMode>) -> Self {
        self.apply = Some(apply.into());
        self
    }

    /// Sets the `apply` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_apply(mut self, apply: Option<DiskApplyMode>) -> Self {
        self.apply = apply;
        self
    }
}

/// The virtual machines disks API, from
/// [`VirtualMachines::disks`](crate::api::VirtualMachines::disks).
#[derive(Clone)]
pub struct VirtualMachinesDisks {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for VirtualMachinesDisks {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("VirtualMachinesDisks")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl VirtualMachinesDisks {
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

    /// `POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500, 503).
    pub fn attach(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        attach_virtual_machine_disk_request_body: crate::models::AttachVirtualMachineDiskRequestBody,
    ) -> crate::api::Call<crate::models::VirtualMachineResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_body_param(attach_virtual_machine_disk_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500, 503).
    pub fn detach(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        volume_name: &str,
        options: impl Into<Option<VirtualMachinesDisksDetachOptions>>,
    ) -> crate::api::Call<crate::models::VirtualMachineResponse> {
        let VirtualMachinesDisksDetachOptions { reason, apply } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_path_param("volume_name", volume_name)
            .with_optional_query_param("reason", reason)
            .with_optional_query_param("apply", apply)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
