// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`AccessRequestsRequests::list_mine`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AccessRequestsRequestsListMineOptions {
    /// Only the requests in this state.
    pub state: Option<RequestState>,
}

impl AccessRequestsRequestsListMineOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { state: None }
    }

    /// Sets the `state` query parameter.
    #[must_use]
    pub fn state(mut self, state: impl Into<RequestState>) -> Self {
        self.state = Some(state.into());
        self
    }

    /// Sets the `state` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_state(mut self, state: Option<RequestState>) -> Self {
        self.state = state;
        self
    }
}

/// The access requests requests API, from
/// [`AccessRequests::requests`](crate::api::AccessRequests::requests).
#[derive(Clone)]
pub struct AccessRequestsRequests {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AccessRequestsRequests {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AccessRequestsRequests")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AccessRequestsRequests {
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

    /// Opens an access request.
    ///
    /// A request for a permission or a role, optionally limited in scope and in
    /// time, for a product, for a higher limit, or for a change of an approval
    /// rule. A product or a limit is endorsed by the organization's admins, then
    /// decided by the platform team. The caller can only ask for themselves. When an equal request is already open it is returned instead,
    /// with `folded` set and status 200. A request nobody could approve is refused
    /// at once (`NOT_ENOUGH_APPROVERS`) instead of being left to expire.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 422, 429).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_access_request_body: crate::models::CreateAccessRequestBody,
    ) -> crate::api::Call<crate::models::AccessRequestResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_access_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The requests the caller opened.
    ///
    /// `GET /api/v1/organizations/{organization_id}/requests/mine`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_mine(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AccessRequestsRequestsListMineOptions>>,
    ) -> crate::api::Call<crate::models::AccessRequestListResponse> {
        let AccessRequestsRequestsListMineOptions { state } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/requests/mine",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("state", state)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The open requests the caller could decide.
    ///
    /// Filtered by eligibility: only the requests whose grant the caller holds
    /// themselves, and never their own.
    ///
    /// `GET /api/v1/organizations/{organization_id}/requests/to-review`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_to_review(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AccessRequestListResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/requests/to-review",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One request, with its approvals.
    ///
    /// Visible to its requester, to a member who could decide it and to a member who
    /// approved it; anyone else gets 404.
    ///
    /// `GET /api/v1/organizations/{organization_id}/requests/{request_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AccessRequestResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/requests/{request_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Approves a request.
    ///
    /// The caller must hold everything the request would grant (`NOT_ELIGIBLE_APPROVER`
    /// otherwise) and cannot be the requester (`SELF_APPROVAL`). Each approver counts
    /// once (`ALREADY_APPROVED`). Once the number of approvers the rule asks for is
    /// reached, the request is applied within seconds.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/{request_id}/approve`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn approve(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        decide_access_request_body: crate::models::DecideAccessRequestBody,
    ) -> crate::api::Call<crate::models::AccessRequestResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/{request_id}/approve",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_body_param(decide_access_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Withdraws a request. Only its requester can, and only before it is approved.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/{request_id}/cancel`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn cancel(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AccessRequestResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/{request_id}/cancel",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Rejects a request, or an approved one whose application failed.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/{request_id}/reject`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn reject(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        reject_access_request_body: crate::models::RejectAccessRequestBody,
    ) -> crate::api::Call<crate::models::AccessRequestResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/{request_id}/reject",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_body_param(reject_access_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Queues an approved request whose application failed to be applied again.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/{request_id}/retry`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn retry(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AccessRequestResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/{request_id}/retry",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
