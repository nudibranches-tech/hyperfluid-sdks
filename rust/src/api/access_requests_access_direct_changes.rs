// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`AccessRequestsAccessDirectChanges::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AccessRequestsAccessDirectChangesListOptions {
    /// Only the acknowledged (`true`) or only the unacknowledged (`false`).
    pub acknowledged: Option<bool>,
    /// The `next_cursor` of the previous page.
    pub cursor: Option<String>,
    /// Changes per page: 50 by default, 200 at most.
    pub limit: Option<i32>,
}

impl AccessRequestsAccessDirectChangesListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            acknowledged: None,
            cursor: None,
            limit: None,
        }
    }

    /// Sets the `acknowledged` query parameter.
    #[must_use]
    pub fn acknowledged(mut self, acknowledged: impl Into<bool>) -> Self {
        self.acknowledged = Some(acknowledged.into());
        self
    }

    /// Sets the `acknowledged` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_acknowledged(mut self, acknowledged: Option<bool>) -> Self {
        self.acknowledged = acknowledged;
        self
    }

    /// Sets the `cursor` query parameter.
    #[must_use]
    pub fn cursor(mut self, cursor: impl Into<String>) -> Self {
        self.cursor = Some(cursor.into());
        self
    }

    /// Sets the `cursor` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_cursor(mut self, cursor: Option<String>) -> Self {
        self.cursor = cursor;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i32>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i32>) -> Self {
        self.limit = limit;
        self
    }
}

/// The access requests access direct changes API, from
/// [`AccessRequestsAccess::direct_changes`](crate::api::AccessRequestsAccess::direct_changes).
#[derive(Clone)]
pub struct AccessRequestsAccessDirectChanges {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AccessRequestsAccessDirectChanges {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AccessRequestsAccessDirectChanges")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AccessRequestsAccessDirectChanges {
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

    fn list_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AccessRequestsAccessDirectChangesListOptions>>,
    ) -> crate::api::Call<crate::models::DirectAccessChangePage> {
        let AccessRequestsAccessDirectChangesListOptions {
            acknowledged,
            cursor,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/access/direct-changes",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("acknowledged", acknowledged)
        .with_optional_query_param("cursor", cursor)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The changes of access made outside a request, newest first.
    ///
    /// Every grant, removal, role binding, group member, role edit, invitation role,
    /// lifted deny, attribute write and guardrail removal an organization
    /// member or service account made without a request, with the approval rule it
    /// stepped around when it handed out access a rule asks two approvers for. What
    /// the member wrote (`reason`, the acknowledgement note) is under
    /// `untrusted_text`. Addresses are never returned.
    ///
    /// `GET /api/v1/organizations/{organization_id}/access/direct-changes`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`DirectAccessChangeResponse`](crate::models::DirectAccessChangeResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AccessRequestsAccessDirectChangesListOptions>>,
    ) -> crate::api::PageCall<
        crate::models::DirectAccessChangePage,
        crate::models::DirectAccessChangeResponse,
    > {
        static WALK: crate::api::pagination::Walk<AccessRequestsAccessDirectChangesListOptions> =
            crate::api::pagination::Walk::Cursor {
                get: |options| options.cursor.clone(),
                set: |options, cursor| options.cursor = Some(cursor),
                before: None,
            };
        let this = self.clone();
        let call = move |options: AccessRequestsAccessDirectChangesListOptions| {
            this.list_request(organization_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::ACCESS_REQUESTS_ACCESS_DIRECT_CHANGES_LIST,
            call,
        )
    }

    /// Acknowledges a change of access made outside a request.
    ///
    /// For a member who holds `grant:read` and `organization:update`. The note says
    /// why the change stands; the member's name and the time are kept with it and
    /// the acknowledgement is audited. The member who made the change cannot
    /// acknowledge it (403 `SELF_ACKNOWLEDGE_REFUSED`), and a change acknowledged
    /// already answers 409 `REQUEST_STATE_CHANGED`.
    ///
    /// `POST /api/v1/organizations/{organization_id}/access/direct-changes/{change_id}/acknowledge`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn acknowledge(
        &self,
        organization_id: uuid::Uuid,
        change_id: uuid::Uuid,
        acknowledge_direct_access_change_body: crate::models::AcknowledgeDirectAccessChangeBody,
    ) -> crate::api::Call<crate::models::DirectAccessChangeResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/access/direct-changes/{change_id}/acknowledge",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("change_id", change_id, "simple", false)
        .with_body_param(acknowledge_direct_access_change_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
