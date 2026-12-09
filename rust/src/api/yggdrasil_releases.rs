// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil releases API, from
/// [`Yggdrasil::releases`](crate::api::Yggdrasil::releases).
#[derive(Clone)]
pub struct YggdrasilReleases {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilReleases {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilReleases")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilReleases {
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

    /// A release: its stage, commit, digests, tag, the Changes it carries, its notes, its sign-off and
    /// what it waits for.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        release_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ReleaseView> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("release_id", release_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Approve, on the release itself, an approval its Production pin asks that the Changes it carries
    /// do not hold (a rule edited since, an approval given on an earlier content): the rule at the
    /// version `GET .../rules` gave, on its `subject_hash`, by someone the rule names who wrote none of
    /// what the release carries.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/approvals`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn approve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        release_id: uuid::Uuid,
        approve_change_request: crate::models::ApproveChangeRequest,
    ) -> crate::api::Call<crate::models::ReleaseRules> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/approvals")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("release_id", release_id, "simple", false)
            .with_body_param(approve_change_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// What the Production pin of a release asks under the catalog's approval rules, against what
    /// Production runs: every approval it needs, the ones neither its Changes nor the release itself
    /// hold (`unmet`: the pin is refused with `rules_not_approved` until they are given), the subject an
    /// approval of the release binds to, and the rules the caller may approve on it.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/rules`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_rules(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        release_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ReleaseRules> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/rules")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("release_id", release_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Sign off the release running on Staging ("Validation"): an approval of layer `release` on its
    /// `content_hash` by the product's owner team, while Staging runs it live with its checks recorded,
    /// listing every failing Example it accepts and every Example no check ran.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/sign-off`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn sign_off(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        release_id: uuid::Uuid,
        sign_off_request: crate::models::SignOffRequest,
    ) -> crate::api::Call<crate::models::ReleaseView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/sign-off")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("release_id", release_id, "simple", false)
            .with_body_param(sign_off_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
