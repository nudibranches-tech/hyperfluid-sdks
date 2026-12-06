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

/// Query and header parameters of [`AccessRequestsRequests::list_register`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AccessRequestsRequestsListRegisterOptions {
    /// The `next_cursor` of the previous page.
    pub cursor: Option<String>,
    /// Entries per page: 50 by default, 100 at most.
    pub limit: Option<i32>,
    /// Entries created at or after this time.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// Entries created at or before this time.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
    /// Only requests of this kind; leaves out the direct changes.
    pub kind: Option<RequestKind>,
    /// Only requests in this state; leaves out the direct changes.
    pub state: Option<RequestState>,
    /// Only requests, or only the changes made outside a request.
    pub route: Option<RegisterRoute>,
}

impl AccessRequestsRequestsListRegisterOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cursor: None,
            limit: None,
            from: None,
            to: None,
            kind: None,
            state: None,
            route: None,
        }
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

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `from` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_from(mut self, from: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = from;
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `to` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_to(mut self, to: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = to;
        self
    }

    /// Sets the `kind` query parameter.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<RequestKind>) -> Self {
        self.kind = Some(kind.into());
        self
    }

    /// Sets the `kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_kind(mut self, kind: Option<RequestKind>) -> Self {
        self.kind = kind;
        self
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

    /// Sets the `route` query parameter.
    #[must_use]
    pub fn route(mut self, route: impl Into<RegisterRoute>) -> Self {
        self.route = Some(route.into());
        self
    }

    /// Sets the `route` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_route(mut self, route: Option<RegisterRoute>) -> Self {
        self.route = route;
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
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 422, 429, 503).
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

    /// Whether you may do each of up to 50 things, and why not.
    ///
    /// For each `(action, resource)`: the answer of the authorization engine for
    /// you (`allowed`, and `reason`: no grant, an explicit deny, a guardrail, or
    /// the engine unavailable), the roles you hold there, the role tier the
    /// permission belongs to, whether asking for it is possible, how many members
    /// could approve (0, 1, 2, or 3 for "3 or more"; absent on an environment you
    /// cannot read, whether or not it exists), and your own open request for it.
    /// It reports and never grants, and is not audited. Each item counts against
    /// 100 checks a minute per member, across all replicas.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/explain`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 429).
    pub fn explain(
        &self,
        organization_id: uuid::Uuid,
        explain_access_body: crate::models::ExplainAccessBody,
    ) -> crate::api::Call<Vec<crate::models::AccessExplanation>> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/explain",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(explain_access_body)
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

    /// What opening a request would do, without opening it.
    ///
    /// Runs the same plan as the creation, so the answer is the one creating the
    /// request would give: how many approvers it needs, how many members could
    /// approve it (0, 1, 2 or 3 for "3 or more", counted at the chip duration at or
    /// above the one asked), what the keys risk, what you already hold. For an
    /// environment you cannot read the answer is the same whether or not it exists:
    /// only what depends on the request and the organization's rule is returned.
    /// A duration above the organization's maximum or a request with no end the
    /// organization does not allow is `refused` (`DURATION_ABOVE_ORG_MAX`,
    /// `PERMANENT_NOT_ALLOWED`), as `create` refuses it with a 422.
    /// At most 30 per minute per member, across all replicas.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/preview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 429, 503).
    pub fn preview(
        &self,
        organization_id: uuid::Uuid,
        create_access_request_body: crate::models::CreateAccessRequestBody,
    ) -> crate::api::Call<crate::models::AccessRequestPreview> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/preview",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_access_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_register_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AccessRequestsRequestsListRegisterOptions>>,
    ) -> crate::api::Call<crate::models::AccessRequestRegisterPage> {
        let AccessRequestsRequestsListRegisterOptions {
            cursor,
            limit,
            from,
            to,
            kind,
            state,
            route,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/requests/register",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("cursor", cursor)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_optional_query_param("kind", kind)
        .with_optional_query_param("state", state)
        .with_optional_query_param("route", route)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The register of access evidence: every request and every change of access
    /// made outside one, newest first.
    ///
    /// For a holder of `request:audit`, who can read and change nothing else
    /// through it. An entry keeps the name and address of the people it names as
    /// they were when they acted, and the organization's name, so it survives the
    /// deletion of a member or of the organization. `kind` and `state` belong to
    /// requests: asking for one leaves out the direct changes. Pages are keyed on
    /// `(created_at, id)`: pass `next_cursor` as `cursor`.
    ///
    /// `GET /api/v1/organizations/{organization_id}/requests/register`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`AccessRequestRegisterItem`](crate::models::AccessRequestRegisterItem) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn list_register(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AccessRequestsRequestsListRegisterOptions>>,
    ) -> crate::api::PageCall<
        crate::models::AccessRequestRegisterPage,
        crate::models::AccessRequestRegisterItem,
    > {
        static WALK: crate::api::pagination::Walk<AccessRequestsRequestsListRegisterOptions> =
            crate::api::pagination::Walk::Cursor {
                get: |options| options.cursor.clone(),
                set: |options, cursor| options.cursor = Some(cursor),
                before: None,
            };
        let this = self.clone();
        let call = move |options: AccessRequestsRequestsListRegisterOptions| {
            this.list_register_request(organization_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::ACCESS_REQUESTS_REQUESTS_LIST_REGISTER,
            call,
        )
    }

    /// What the top-bar button of the caller shows: how many requests wait on them,
    /// how many are sensitive or close within 48 hours, how many wait on someone with
    /// more access, their own open requests and the access of theirs that ends soon.
    ///
    /// Counts only: nothing here names a requester, a reason or an approver.
    /// Other people's requests are counted only while `request:read` is not denied
    /// to the caller; their own are always. `to_review_hidden_need_owner` counts
    /// the open requests on a scope the caller can grant on that they are not
    /// eligible to decide, so the console can say that an owner has to.
    ///
    /// `GET /api/v1/organizations/{organization_id}/requests/summary`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 503).
    pub fn retrieve_summary(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AccessRequestSummary> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/requests/summary",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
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
    /// Visible to its requester whatever their roles; to a member who could decide it
    /// and to a member who approved it, provided `request:read` is not denied to them;
    /// anyone else gets 404.
    ///
    /// `GET /api/v1/organizations/{organization_id}/requests/{request_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 503).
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
    /// A decision needs a recent login (`STEP_UP_REQUIRED` when the token's
    /// `auth_time` is older than the window the impact states) and, for a request
    /// for access, the `impact_hash` of the impact the caller read (`IMPACT_CHANGED`
    /// when it is stale).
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

    /// Withdraws a request. Only its requester can, and only before it is approved,
    /// whatever roles they hold.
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

    /// What approving a request would do, and what a decider needs to know.
    ///
    /// Visible like the request itself: to its requester, and to a member who
    /// approved it or could decide it while `request:read` is not denied to them;
    /// anyone else, and a request that does not exist, get the same 404. It
    /// states the grant or binding approving would write (new, lengthened, made
    /// permanent, already held, or refused because the slot is held at another
    /// resource pin), the keys it confers with their risk tags, and the rule it
    /// falls under now. The panels that help to decide (what the requester holds,
    /// who already holds the access, why you may decide, how the requester and you
    /// approved each other) are present only for a member who could decide the
    /// request, and the names of the holders also need `grant:read` on the scope.
    /// For a requester whose environment they cannot read, the answer is the same
    /// whether or not it exists: the environment and the number of other approvers
    /// are absent. Only a request for access has an impact (400 otherwise).
    ///
    /// `GET /api/v1/organizations/{organization_id}/requests/{request_id}/impact`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 503).
    pub fn retrieve_impact(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AccessRequestImpact> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/requests/{request_id}/impact",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Approves a request for less than was asked.
    ///
    /// The value is checked against what the request says now: the same permission
    /// or role, or a key the role gives at that scope; the same scope or deeper; the
    /// same resource type or one beneath it, never dropped; the resource it was
    /// pinned to; no longer than asked, and never without the end that was asked
    /// (`NARROWING_NOT_SUBSET`). A value equal to what was asked is refused
    /// (`NOTHING_TO_NARROW`). The caller must hold what the narrower value would
    /// grant and cannot be the requester. Every approval already given stops counting
    /// (it stays in the record, `invalidated_approvals`) and the caller's is the
    /// first for the narrower value; the class and the number of approvers never go
    /// down. What is applied is the narrower value; the asked one stays in
    /// `asked_payload`.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/{request_id}/narrow`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422).
    pub fn narrow(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        narrow_access_request_body: crate::models::NarrowAccessRequestBody,
    ) -> crate::api::Call<crate::models::AccessRequestResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/{request_id}/narrow",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_body_param(narrow_access_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Rejects a request, or an approved one whose application failed. A
    /// `suggestion` proposes what the approver would approve instead; it only
    /// pre-fills the requester's next ask.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/{request_id}/reject`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422).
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

    /// Gives back the access a request wrote.
    ///
    /// In one step the renewals of this request that are still open or approved are
    /// cancelled, so an approved renewal cannot bring the access back, and what the
    /// request and its renewals wrote is undone: when an earlier writer outside the
    /// chain (a direct grant, another request) still holds the access its end comes
    /// back, otherwise the grant is deleted. Giving back twice answers
    /// `NOT_RELINQUISHABLE`. Only the member's own applied request for access.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/{request_id}/relinquish`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn relinquish(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AccessRequestResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/{request_id}/relinquish",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Reminds the approvers of your open request.
    ///
    /// Sends the approvers who have not decided the same notice they got when it was
    /// opened. Allowed a day after the request was opened and a day after each
    /// reminder, and for at most 5 reminders a day across your requests; `429
    /// REMIND_TOO_SOON` otherwise, with `available_at` in the message. Only while the
    /// request waits on the organization's approvers.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/{request_id}/remind`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429).
    pub fn remind(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/{request_id}/remind",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Asks for a request's access again, for a new duration.
    ///
    /// Opens a new request for the same access, linked to this one by
    /// `parent_request_id`: it is checked like any ask (the open and per-hour
    /// limits, the organization's duration rule) and by the slot's extension cap,
    /// 3 extensions or 720 hours of temporary access in 90 days. Nothing approved on
    /// this request carries over, and the current end stays until the renewal is
    /// approved and applied. Only for the member's own applied request for access.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/{request_id}/renew`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 429, 503).
    pub fn renew(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        renew_access_request_body: crate::models::RenewAccessRequestBody,
    ) -> crate::api::Call<crate::models::AccessRequestResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/{request_id}/renew",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_body_param(renew_access_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Replaces one of your open requests with a new one.
    ///
    /// For a request whose terms were wrong (another scope, a shorter duration, a
    /// better reason): the new request is checked exactly like a new ask (the open
    /// and per-hour limits apply, the old request counts as one of the open ones
    /// until it closes) and takes its place in one step. The old request closes as
    /// cancelled with `superseded_by` pointing at the new one; nothing approved on it
    /// carries over, and the approvers who had acted are told. If the new request
    /// cannot be opened, the old one stays open.
    ///
    /// `POST /api/v1/organizations/{organization_id}/requests/{request_id}/replace`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 429, 503).
    pub fn replace(
        &self,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        create_access_request_body: crate::models::CreateAccessRequestBody,
    ) -> crate::api::Call<crate::models::AccessRequestResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/requests/{request_id}/replace",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("request_id", request_id, "simple", false)
        .with_body_param(create_access_request_body)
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
