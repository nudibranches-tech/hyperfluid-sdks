// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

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
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 500).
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
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn detach(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        volume_name: &str,
    ) -> crate::api::Call<crate::models::VirtualMachineResponse> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_path_param("volume_name", volume_name)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
