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
    /// Every check runs first, in ADR-0078's order with the Bluewarp steps
    /// (build contract 1.9, ADR-0097). The session is written and its `Authorized` audit
    /// row acknowledged, the relay ticket registered, and only then the
    /// 60-second token signed. The token is bound to the key whose thumbprint the
    /// body names and is verified by the desktop's host; there is no username and
    /// no password. Never cached.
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
    /// Re-runs the mint's checks (membership and permission by the route's
    /// guards; feature, desktop, owner, transport, recording, quarantine here) and
    /// signs a token with the same session, key, hard end and host, whose grants
    /// can only narrow. A refusal answers its code and the host then ends the
    /// session when its lease runs out. Never cached.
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
}
