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

    /// Opens a session on the caller's own desktop.
    ///
    /// Every check runs first (README 1.8). The session is written and its
    /// `Authorized` audit row acknowledged before the 60-second token is signed;
    /// the response carries the one-session guest password and is never cached.
    ///
    /// `POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop-sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429, 500, 503).
    pub fn create_organization_virtual_machine_desktop_session(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OpenVirtualDesktopSessionResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop-sessions")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("instance_id", instance_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
