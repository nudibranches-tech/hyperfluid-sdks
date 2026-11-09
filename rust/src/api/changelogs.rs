// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The changelogs API, from the client's
/// [`changelogs`](crate::api::Hyperfluid::changelogs).
#[derive(Clone)]
pub struct Changelogs {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Changelogs {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Changelogs")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Changelogs {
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

    /// Published release notes, newest first.
    ///
    /// Platform-wide, so there is no organization in the path and no membership to
    /// check: every authenticated user of the deployment sees the same list.
    /// Drafts never appear — the repository selects on `published` server-side.
    ///
    /// `GET /api/v1/changelogs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(&self) -> crate::api::Call<crate::models::ListChangelogsResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/changelogs")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Marks release notes as read for the calling user.
    ///
    /// Idempotent. Ids that are not published entries (drafts, deleted rows,
    /// invented ids) are ignored rather than rejected, so a stale console cannot
    /// make the call fail.
    ///
    /// `POST /api/v1/changelogs/acknowledgements`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn create_acknowledgement(
        &self,
        acknowledge_changelogs_request: crate::models::AcknowledgeChangelogsRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/changelogs/acknowledgements")
            .with_body_param(acknowledge_changelogs_request)
            .with_options(&self.options)
            .empty(&self.cfg)
    }
}
