// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The virtual desktops channel rules API, from
/// [`VirtualDesktops::channel_rules`](crate::api::VirtualDesktops::channel_rules).
#[derive(Clone)]
pub struct VirtualDesktopsChannelRules {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for VirtualDesktopsChannelRules {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("VirtualDesktopsChannelRules")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl VirtualDesktopsChannelRules {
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

    /// The organization's rule on the session channels of its virtual desktops.
    ///
    /// Returns the stored rule (no rights when the organization never set one:
    /// nothing is allowed), the ceiling of the installation and the platform for
    /// this organization, and the effective rights and limits within it. Each
    /// desktop (its flags) and its host may narrow them further. `updated_by` is
    /// only there for a caller who may change the rule (`organization:update`).
    ///
    /// `GET /api/v1/orgs/{organization_id}/virtual-desktops/channel-rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::VirtualDesktopChannelRulesResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/virtual-desktops/channel-rules",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Replaces the organization's rule on the session channels of its virtual
    /// desktops.
    ///
    /// Rights are grant names, direction by direction (`clipboard_to_host` is
    /// the user's paste into the desktop, `clipboard_from_host` the desktop's
    /// text leaving it…); `drive_from_host` needs `drive_to_host`. A right or a
    /// limit above the ceiling of the installation or the platform is refused
    /// with the layer that closes it. The body carries the `revision` the form
    /// was loaded with (0 when the organization had no rule): when the rule
    /// changed since, nothing is saved and the answer is `409`
    /// `CHANNEL_RULE_CHANGED`, so that a form opened earlier never puts back a
    /// right another administrator turned off. The change is audited
    /// (`virtual_desktop_channel_rules`, before and after) before it is stored,
    /// and refused when the audit pipeline cannot take it in `failClosed` mode.
    /// New sessions get the rule; a right turned off reaches running sessions at
    /// their next renewal, within about two minutes.
    ///
    /// `PUT /api/v1/orgs/{organization_id}/virtual-desktops/channel-rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 422, 500, 503).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        put_virtual_desktop_channel_rules_body: crate::models::PutVirtualDesktopChannelRulesBody,
    ) -> crate::api::Call<crate::models::VirtualDesktopChannelRulesResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/orgs/{organization_id}/virtual-desktops/channel-rules",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(put_virtual_desktop_channel_rules_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
