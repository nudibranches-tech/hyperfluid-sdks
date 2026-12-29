// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The virtual desktops API, from the client's
/// [`virtual_desktops`](crate::api::Hyperfluid::virtual_desktops).
#[derive(Clone)]
pub struct VirtualDesktops {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for VirtualDesktops {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("VirtualDesktops")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl VirtualDesktops {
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

    /// The channel rules API, with the options of this one.
    #[must_use]
    pub fn channel_rules(&self) -> super::VirtualDesktopsChannelRules {
        super::VirtualDesktopsChannelRules::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The virtual desktops the caller owns in one environment, with whether each
    /// can be opened now.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-desktops`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ListMyVirtualDesktopsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-desktops",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Opens a Bluewarp session on the caller's own desktop.
    ///
    /// The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and is
    /// verified by the desktop's host; there is no username and no password. Never cached.
    ///
    /// `POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/bluewarp-sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 429, 500, 503).
    pub fn create_organization_virtual_machine_bluewarp_session(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        open_virtual_desktop_bluewarp_session_body: crate::models::OpenVirtualDesktopBluewarpSessionBody,
    ) -> crate::api::Call<crate::models::OpenVirtualDesktopBluewarpSessionResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/bluewarp-sessions")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_body_param(open_virtual_desktop_bluewarp_session_body)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Renews the caller's running Bluewarp session.
    ///
    /// Runs the same checks as the creation of the session. The new token keeps the session,
    /// its end and its host, and its rights can only narrow. A refusal answers its code, and
    /// the session ends when its lease runs out.
    ///
    /// `POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/bluewarp-sessions/{session_id}/renew`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 500, 503).
    pub fn renew_organization_virtual_machine_bluewarp_session(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        session_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RenewVirtualDesktopBluewarpSessionResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/bluewarp-sessions/{session_id}/renew")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Turns channels off on an existing desktop, for good.
    ///
    /// `{"clipboard": false}`, `{"file_transfer": false}` (which also turns the
    /// shared folder off) or both. A desktop can only turn a channel off: nothing
    /// turns it back on, whatever the organization's channel rule says. The
    /// desktop does not restart; its next session gets the change, and a running
    /// session at its next renewal, within about two minutes. Turning off what is
    /// already off changes nothing and answers the same. Audited
    /// (`virtual_machine_change`, action `desktop_channels_opted_out`) before it is
    /// made.
    ///
    /// `PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop/channels`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 500, 503).
    pub fn update_organization_virtual_machine_desktop_channels(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        opt_out_of_desktop_channels_body: crate::models::OptOutOfDesktopChannelsBody,
    ) -> crate::api::Call<crate::models::VirtualMachineDesktopResponse> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop/channels")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_body_param(opt_out_of_desktop_channels_body)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
