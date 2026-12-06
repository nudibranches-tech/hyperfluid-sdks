# this file is @generated
"""Access requests requests API."""

from __future__ import annotations

import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    AccessCheckItem,
    AccessExplanation,
    AccessRequestImpact,
    AccessRequestListResponse,
    AccessRequestPreview,
    AccessRequestRegisterItem,
    AccessRequestRegisterPage,
    AccessRequestResponse,
    AccessRequestSummary,
    CreateAccessRequestBody,
    DecideAccessRequestBody,
    ExplainAccessBody,
    NarrowAccessRequestBody,
    PermissionRequest,
    RegisterRoute,
    RegisterRouteLiteral,
    RejectAccessRequestBody,
    RenewAccessRequestBody,
    RequestChannel,
    RequestChannelLiteral,
    RequestKind,
    RequestKindLiteral,
    RequestPayload,
    RequestState,
    RequestStateLiteral,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AccessRequestsRequestsListRegisterPage,
    AsyncAccessRequestsRequestsListRegisterPage,
)
from ._pagination import (
    AsyncPaginator,
    CursorPaging,
)
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)

if t.TYPE_CHECKING:
    from ..models import (
        AccessCheckItemParam,
        PermissionRequestParam,
        RequestPayloadParam,
    )


class AsyncAccessRequestsRequests(ApiBaseAsync):
    """Access requests requests API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAccessRequestsRequestsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAccessRequestsRequestsWithRawResponse(self)

    async def create(
        self,
        organization_id: UUID,
        *,
        justification: str,
        payload: RequestPayload | RequestPayloadParam,
        channel: RequestChannel | RequestChannelLiteral | None | Unset = UNSET,
        origin_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Opens an access request.

        A request for a permission or a role, optionally limited in scope and in
        time, for a product, for a higher limit, or for a change of an approval
        rule. A product or a limit is endorsed by the organization's admins, then
        decided by the platform team. The caller can only ask for themselves. When an equal request is already open it is returned instead,
        with `folded` set and status 200. A request nobody could approve is refused
        at once (`NOT_ENOUGH_APPROVERS`) instead of being left to expire.

        :param justification: Why the access is needed, 1 to 2000 characters. Shown to the approvers in the console; never copied into an email or the audit log.
        :param origin_path: The console page the request was asked from, so the requester can be sent back: a harbor-relative path of `[a-z0-9/_\\-.$]`, at most 512 characters, with no scheme, no host and no `..`. One leading `/` is dropped. Anything else is refused with 400."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAccessRequestBody(
                        channel=channel,
                        justification=justification,
                        origin_path=origin_path,
                        payload=payload,
                    ),
                    CreateAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    async def explain(
        self,
        organization_id: UUID,
        *,
        checks: t.Sequence[AccessCheckItem | AccessCheckItemParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AccessExplanation]:
        """Whether you may do each of up to 50 things, and why not.

        For each `(action, resource)`: the answer of the authorization engine for
        you (`allowed`, and `reason`: no grant, an explicit deny, a guardrail, or
        the engine unavailable), the roles you hold there, the role tier the
        permission belongs to, whether asking for it is possible, how many members
        could approve (0, 1, 2, or 3 for "3 or more"; absent on an environment you
        cannot read, whether or not it exists), and your own open request for it.
        It reports and never grants, and is not audited. Each item counts against
        100 checks a minute per member, across all replicas.

        :param checks: 1 to 50 checks. Each one counts against 100 checks a minute."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/explain",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ExplainAccessBody(
                        checks=checks,
                    ),
                    ExplainAccessBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[AccessExplanation])

    async def list_mine(
        self,
        organization_id: UUID,
        *,
        state: RequestState | RequestStateLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestListResponse:
        """The requests the caller opened.

        :param state: Only the requests in this state."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/requests/mine",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "state": state,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestListResponse)

    async def preview(
        self,
        organization_id: UUID,
        *,
        justification: str,
        payload: RequestPayload | RequestPayloadParam,
        channel: RequestChannel | RequestChannelLiteral | None | Unset = UNSET,
        origin_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestPreview:
        """What opening a request would do, without opening it.

        Runs the same plan as the creation, so the answer is the one creating the
        request would give: how many approvers it needs, how many members could
        approve it (0, 1, 2 or 3 for "3 or more", counted at the chip duration at or
        above the one asked), what the keys risk, what you already hold. For an
        environment you cannot read the answer is the same whether or not it exists:
        only what depends on the request and the organization's rule is returned.
        A duration above the organization's maximum or a request with no end the
        organization does not allow is `refused` (`DURATION_ABOVE_ORG_MAX`,
        `PERMANENT_NOT_ALLOWED`), as `create` refuses it with a 422.
        At most 30 per minute per member, across all replicas.

        :param justification: Why the access is needed, 1 to 2000 characters. Shown to the approvers in the console; never copied into an email or the audit log.
        :param origin_path: The console page the request was asked from, so the requester can be sent back: a harbor-relative path of `[a-z0-9/_\\-.$]`, at most 512 characters, with no scheme, no host and no `..`. One leading `/` is dropped. Anything else is refused with 400."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/preview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAccessRequestBody(
                        channel=channel,
                        justification=justification,
                        origin_path=origin_path,
                        payload=payload,
                    ),
                    CreateAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestPreview)

    def list_register(
        self,
        organization_id: UUID,
        *,
        cursor: str | None = None,
        limit: int | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        kind: RequestKind | RequestKindLiteral | None = None,
        state: RequestState | RequestStateLiteral | None = None,
        route: RegisterRoute | RegisterRouteLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        AccessRequestRegisterItem, AsyncAccessRequestsRequestsListRegisterPage
    ]:
        """The register of access evidence: every request and every change of access
        made outside one, newest first.

        For a holder of `request:audit`, who can read and change nothing else
        through it. An entry keeps the name and address of the people it names as
        they were when they acted, and the organization's name, so it survives the
        deletion of a member or of the organization. `kind` and `state` belong to
        requests: asking for one leaves out the direct changes. Pages are keyed on
        `(created_at, id)`: pass `next_cursor` as `cursor`.

        :param cursor: The `next_cursor` of the previous page.
        :param limit: Entries per page: 50 by default, 100 at most.
        :param from_: Entries created at or after this time.
        :param to: Entries created at or before this time.
        :param kind: Only requests of this kind; leaves out the direct changes.
        :param state: Only requests in this state; leaves out the direct changes.
        :param route: Only requests, or only the changes made outside a request."""

        async def fetch(page_param: str | None) -> AccessRequestRegisterPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/requests/register",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "cursor": page_param,
                            "limit": limit,
                            "from": from_,
                            "to": to,
                            "kind": kind,
                            "state": state,
                            "route": route,
                        },
                    ),
                    error_types={
                        "default": _models.ApiErrorBody,
                    },
                    extra_headers=extra_headers,
                    extra_query=extra_query,
                    extra_body=extra_body,
                    timeout=timeout,
                    max_retries=max_retries,
                )
            )
            return decode_response(response, AccessRequestRegisterPage)

        paging = CursorPaging[AccessRequestRegisterPage, AccessRequestRegisterItem](
            items=lambda body: body.items,
            next_cursor=lambda body: body.next_cursor,
        )
        return AsyncPaginator(
            lambda: AsyncAccessRequestsRequestsListRegisterPage._first(
                fetch, cursor, paging
            )
        )

    async def retrieve_summary(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestSummary:
        """What the top-bar button of the caller shows: how many requests wait on them,
        how many are sensitive or close within 48 hours, how many wait on someone with
        more access, their own open requests and the access of theirs that ends soon.

        Counts only: nothing here names a requester, a reason or an approver.
        Other people's requests are counted only while `request:read` is not denied
        to the caller; their own are always. `to_review_hidden_need_owner` counts
        the open requests on a scope the caller can grant on that they are not
        eligible to decide, so the console can say that an owner has to."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/requests/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestSummary)

    async def list_to_review(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestListResponse:
        """The open requests the caller could decide.

        Filtered by eligibility: only the requests whose grant the caller holds
        themselves, and never their own."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/requests/to-review",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestListResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """One request, with its approvals.

        Visible to its requester whatever their roles; to a member who could decide it
        and to a member who approved it, provided `request:read` is not denied to them;
        anyone else gets 404."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    async def approve(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        comment: str | None | Unset = UNSET,
        impact_hash: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Approves a request.

        The caller must hold everything the request would grant (`NOT_ELIGIBLE_APPROVER`
        otherwise) and cannot be the requester (`SELF_APPROVAL`). Each approver counts
        once (`ALREADY_APPROVED`). Once the number of approvers the rule asks for is
        reached, the request is applied within seconds.

        A decision needs a recent login (`STEP_UP_REQUIRED` when the token's
        `auth_time` is older than the window the impact states) and, for a request
        for access, the `impact_hash` of the impact the caller read (`IMPACT_CHANGED`
        when it is stale).

        :param comment: An optional note kept with the approval, at most 2000 characters.
        :param impact_hash: The `impact_hash` of the impact you read for this request (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when the request, or what approving it would do, is no longer what it was. Required for a request for access; a request of another kind has no impact and ignores it."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/approve",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DecideAccessRequestBody(
                        comment=comment,
                        impact_hash=impact_hash,
                    ),
                    DecideAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    async def cancel(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Withdraws a request. Only its requester can, and only before it is approved,
        whatever roles they hold."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/cancel",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    async def retrieve_impact(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestImpact:
        """What approving a request would do, and what a decider needs to know.

        Visible like the request itself: to its requester, and to a member who
        approved it or could decide it while `request:read` is not denied to them;
        anyone else, and a request that does not exist, get the same 404. It
        states the grant or binding approving would write (new, lengthened, made
        permanent, already held, or refused because the slot is held at another
        resource pin), the keys it confers with their risk tags, and the rule it
        falls under now. The panels that help to decide (what the requester holds,
        who already holds the access, why you may decide, how the requester and you
        approved each other) are present only for a member who could decide the
        request, and the names of the holders also need `grant:read` on the scope.
        For a requester whose environment they cannot read, the answer is the same
        whether or not it exists: the environment and the number of other approvers
        are absent. Only a request for access has an impact (400 otherwise)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/impact",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestImpact)

    async def narrow(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        comment: str,
        payload: PermissionRequest | PermissionRequestParam,
        impact_hash: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Approves a request for less than was asked.

        The value is checked against what the request says now: the same permission
        or role, or a key the role gives at that scope; the same scope or deeper; the
        same resource type or one beneath it, never dropped; the resource it was
        pinned to; no longer than asked, and never without the end that was asked
        (`NARROWING_NOT_SUBSET`). A value equal to what was asked is refused
        (`NOTHING_TO_NARROW`). The caller must hold what the narrower value would
        grant and cannot be the requester. Every approval already given stops counting
        (it stays in the record, `invalidated_approvals`) and the caller's is the
        first for the narrower value; the class and the number of approvers never go
        down. What is applied is the narrower value; the asked one stays in
        `asked_payload`.

        :param comment: Why it is approved for less, 1 to 2000 characters. Kept with the approval and shown to the requester.
        :param impact_hash: The `impact_hash` of the impact you read for this request (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when the request, or what approving it would do, is no longer what it was. The impact of the request as it stands, not of the narrower value."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/narrow",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    NarrowAccessRequestBody(
                        comment=comment,
                        impact_hash=impact_hash,
                        payload=payload,
                    ),
                    NarrowAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    async def reject(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        reason: str,
        impact_hash: str | None | Unset = UNSET,
        suggestion: PermissionRequest | PermissionRequestParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Rejects a request, or an approved one whose application failed. A
        `suggestion` proposes what the approver would approve instead; it only
        pre-fills the requester's next ask.

        :param impact_hash: The `impact_hash` of the impact you read for this request (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when the request, or what approving it would do, is no longer what it was. Optional: rejecting is safe on a changed request, but a digest that is sent is checked.
        :param reason: Why it is rejected, 1 to 2000 characters. Shown to the requester."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/reject",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RejectAccessRequestBody(
                        impact_hash=impact_hash,
                        reason=reason,
                        suggestion=suggestion,
                    ),
                    RejectAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    async def relinquish(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Gives back the access a request wrote.

        In one step the renewals of this request that are still open or approved are
        cancelled, so an approved renewal cannot bring the access back, and what the
        request and its renewals wrote is undone: when an earlier writer outside the
        chain (a direct grant, another request) still holds the access its end comes
        back, otherwise the grant is deleted. Giving back twice answers
        `NOT_RELINQUISHABLE`. Only the member's own applied request for access."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/relinquish",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    async def remind(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Reminds the approvers of your open request.

        Sends the approvers who have not decided the same notice they got when it was
        opened. Allowed a day after the request was opened and a day after each
        reminder, and for at most 5 reminders a day across your requests; `429
        REMIND_TOO_SOON` otherwise, with `available_at` in the message. Only while the
        request waits on the organization's approvers."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/remind",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def renew(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        duration_hours: int,
        justification: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Asks for a request's access again, for a new duration.

        Opens a new request for the same access, linked to this one by
        `parent_request_id`: it is checked like any ask (the open and per-hour
        limits, the organization's duration rule) and by the slot's extension cap,
        3 extensions or 720 hours of temporary access in 90 days. Nothing approved on
        this request carries over, and the current end stays until the renewal is
        approved and applied. Only for the member's own applied request for access.

        :param duration_hours: Hours the access lasts from the moment the renewal is applied, 1 to 720.
        :param justification: Why the access is still needed, 1 to 2000 characters. Shown to the approvers in the console; never copied into an email or the audit log."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/renew",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RenewAccessRequestBody(
                        duration_hours=duration_hours,
                        justification=justification,
                    ),
                    RenewAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    async def replace(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        justification: str,
        payload: RequestPayload | RequestPayloadParam,
        channel: RequestChannel | RequestChannelLiteral | None | Unset = UNSET,
        origin_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Replaces one of your open requests with a new one.

        For a request whose terms were wrong (another scope, a shorter duration, a
        better reason): the new request is checked exactly like a new ask (the open
        and per-hour limits apply, the old request counts as one of the open ones
        until it closes) and takes its place in one step. The old request closes as
        cancelled with `superseded_by` pointing at the new one; nothing approved on it
        carries over, and the approvers who had acted are told. If the new request
        cannot be opened, the old one stays open.

        :param justification: Why the access is needed, 1 to 2000 characters. Shown to the approvers in the console; never copied into an email or the audit log.
        :param origin_path: The console page the request was asked from, so the requester can be sent back: a harbor-relative path of `[a-z0-9/_\\-.$]`, at most 512 characters, with no scheme, no host and no `..`. One leading `/` is dropped. Anything else is refused with 400."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/replace",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAccessRequestBody(
                        channel=channel,
                        justification=justification,
                        origin_path=origin_path,
                        payload=payload,
                    ),
                    CreateAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    async def retry(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Queues an approved request whose application failed to be applied again."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/retry",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)


class AsyncAccessRequestsRequestsWithRawResponse:
    """The methods of :class:`AsyncAccessRequestsRequests`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAccessRequestsRequests) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.explain = async_to_raw_response_wrapper(resource.explain)
        self.list_mine = async_to_raw_response_wrapper(resource.list_mine)
        self.preview = async_to_raw_response_wrapper(resource.preview)
        self.list_register = async_to_raw_response_wrapper(resource.list_register)
        self.retrieve_summary = async_to_raw_response_wrapper(resource.retrieve_summary)
        self.list_to_review = async_to_raw_response_wrapper(resource.list_to_review)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.approve = async_to_raw_response_wrapper(resource.approve)
        self.cancel = async_to_raw_response_wrapper(resource.cancel)
        self.retrieve_impact = async_to_raw_response_wrapper(resource.retrieve_impact)
        self.narrow = async_to_raw_response_wrapper(resource.narrow)
        self.reject = async_to_raw_response_wrapper(resource.reject)
        self.relinquish = async_to_raw_response_wrapper(resource.relinquish)
        self.remind = async_to_raw_response_wrapper(resource.remind)
        self.renew = async_to_raw_response_wrapper(resource.renew)
        self.replace = async_to_raw_response_wrapper(resource.replace)
        self.retry = async_to_raw_response_wrapper(resource.retry)


class AccessRequestsRequests(ApiBaseSync):
    """Access requests requests API."""

    @property
    def with_raw_response(self) -> AccessRequestsRequestsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AccessRequestsRequestsWithRawResponse(self)

    def create(
        self,
        organization_id: UUID,
        *,
        justification: str,
        payload: RequestPayload | RequestPayloadParam,
        channel: RequestChannel | RequestChannelLiteral | None | Unset = UNSET,
        origin_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Opens an access request.

        A request for a permission or a role, optionally limited in scope and in
        time, for a product, for a higher limit, or for a change of an approval
        rule. A product or a limit is endorsed by the organization's admins, then
        decided by the platform team. The caller can only ask for themselves. When an equal request is already open it is returned instead,
        with `folded` set and status 200. A request nobody could approve is refused
        at once (`NOT_ENOUGH_APPROVERS`) instead of being left to expire.

        :param justification: Why the access is needed, 1 to 2000 characters. Shown to the approvers in the console; never copied into an email or the audit log.
        :param origin_path: The console page the request was asked from, so the requester can be sent back: a harbor-relative path of `[a-z0-9/_\\-.$]`, at most 512 characters, with no scheme, no host and no `..`. One leading `/` is dropped. Anything else is refused with 400."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAccessRequestBody(
                        channel=channel,
                        justification=justification,
                        origin_path=origin_path,
                        payload=payload,
                    ),
                    CreateAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    def explain(
        self,
        organization_id: UUID,
        *,
        checks: t.Sequence[AccessCheckItem | AccessCheckItemParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AccessExplanation]:
        """Whether you may do each of up to 50 things, and why not.

        For each `(action, resource)`: the answer of the authorization engine for
        you (`allowed`, and `reason`: no grant, an explicit deny, a guardrail, or
        the engine unavailable), the roles you hold there, the role tier the
        permission belongs to, whether asking for it is possible, how many members
        could approve (0, 1, 2, or 3 for "3 or more"; absent on an environment you
        cannot read, whether or not it exists), and your own open request for it.
        It reports and never grants, and is not audited. Each item counts against
        100 checks a minute per member, across all replicas.

        :param checks: 1 to 50 checks. Each one counts against 100 checks a minute."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/explain",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ExplainAccessBody(
                        checks=checks,
                    ),
                    ExplainAccessBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[AccessExplanation])

    def list_mine(
        self,
        organization_id: UUID,
        *,
        state: RequestState | RequestStateLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestListResponse:
        """The requests the caller opened.

        :param state: Only the requests in this state."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/requests/mine",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "state": state,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestListResponse)

    def preview(
        self,
        organization_id: UUID,
        *,
        justification: str,
        payload: RequestPayload | RequestPayloadParam,
        channel: RequestChannel | RequestChannelLiteral | None | Unset = UNSET,
        origin_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestPreview:
        """What opening a request would do, without opening it.

        Runs the same plan as the creation, so the answer is the one creating the
        request would give: how many approvers it needs, how many members could
        approve it (0, 1, 2 or 3 for "3 or more", counted at the chip duration at or
        above the one asked), what the keys risk, what you already hold. For an
        environment you cannot read the answer is the same whether or not it exists:
        only what depends on the request and the organization's rule is returned.
        A duration above the organization's maximum or a request with no end the
        organization does not allow is `refused` (`DURATION_ABOVE_ORG_MAX`,
        `PERMANENT_NOT_ALLOWED`), as `create` refuses it with a 422.
        At most 30 per minute per member, across all replicas.

        :param justification: Why the access is needed, 1 to 2000 characters. Shown to the approvers in the console; never copied into an email or the audit log.
        :param origin_path: The console page the request was asked from, so the requester can be sent back: a harbor-relative path of `[a-z0-9/_\\-.$]`, at most 512 characters, with no scheme, no host and no `..`. One leading `/` is dropped. Anything else is refused with 400."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/preview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAccessRequestBody(
                        channel=channel,
                        justification=justification,
                        origin_path=origin_path,
                        payload=payload,
                    ),
                    CreateAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestPreview)

    def list_register(
        self,
        organization_id: UUID,
        *,
        cursor: str | None = None,
        limit: int | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        kind: RequestKind | RequestKindLiteral | None = None,
        state: RequestState | RequestStateLiteral | None = None,
        route: RegisterRoute | RegisterRouteLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestsRequestsListRegisterPage:
        """The register of access evidence: every request and every change of access
        made outside one, newest first.

        For a holder of `request:audit`, who can read and change nothing else
        through it. An entry keeps the name and address of the people it names as
        they were when they acted, and the organization's name, so it survives the
        deletion of a member or of the organization. `kind` and `state` belong to
        requests: asking for one leaves out the direct changes. Pages are keyed on
        `(created_at, id)`: pass `next_cursor` as `cursor`.

        :param cursor: The `next_cursor` of the previous page.
        :param limit: Entries per page: 50 by default, 100 at most.
        :param from_: Entries created at or after this time.
        :param to: Entries created at or before this time.
        :param kind: Only requests of this kind; leaves out the direct changes.
        :param state: Only requests in this state; leaves out the direct changes.
        :param route: Only requests, or only the changes made outside a request."""

        def fetch(page_param: str | None) -> AccessRequestRegisterPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/requests/register",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "cursor": page_param,
                            "limit": limit,
                            "from": from_,
                            "to": to,
                            "kind": kind,
                            "state": state,
                            "route": route,
                        },
                    ),
                    error_types={
                        "default": _models.ApiErrorBody,
                    },
                    extra_headers=extra_headers,
                    extra_query=extra_query,
                    extra_body=extra_body,
                    timeout=timeout,
                    max_retries=max_retries,
                )
            )
            return decode_response(response, AccessRequestRegisterPage)

        paging = CursorPaging[AccessRequestRegisterPage, AccessRequestRegisterItem](
            items=lambda body: body.items,
            next_cursor=lambda body: body.next_cursor,
        )
        return AccessRequestsRequestsListRegisterPage._first(fetch, cursor, paging)

    def retrieve_summary(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestSummary:
        """What the top-bar button of the caller shows: how many requests wait on them,
        how many are sensitive or close within 48 hours, how many wait on someone with
        more access, their own open requests and the access of theirs that ends soon.

        Counts only: nothing here names a requester, a reason or an approver.
        Other people's requests are counted only while `request:read` is not denied
        to the caller; their own are always. `to_review_hidden_need_owner` counts
        the open requests on a scope the caller can grant on that they are not
        eligible to decide, so the console can say that an owner has to."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/requests/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestSummary)

    def list_to_review(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestListResponse:
        """The open requests the caller could decide.

        Filtered by eligibility: only the requests whose grant the caller holds
        themselves, and never their own."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/requests/to-review",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestListResponse)

    def retrieve(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """One request, with its approvals.

        Visible to its requester whatever their roles; to a member who could decide it
        and to a member who approved it, provided `request:read` is not denied to them;
        anyone else gets 404."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    def approve(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        comment: str | None | Unset = UNSET,
        impact_hash: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Approves a request.

        The caller must hold everything the request would grant (`NOT_ELIGIBLE_APPROVER`
        otherwise) and cannot be the requester (`SELF_APPROVAL`). Each approver counts
        once (`ALREADY_APPROVED`). Once the number of approvers the rule asks for is
        reached, the request is applied within seconds.

        A decision needs a recent login (`STEP_UP_REQUIRED` when the token's
        `auth_time` is older than the window the impact states) and, for a request
        for access, the `impact_hash` of the impact the caller read (`IMPACT_CHANGED`
        when it is stale).

        :param comment: An optional note kept with the approval, at most 2000 characters.
        :param impact_hash: The `impact_hash` of the impact you read for this request (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when the request, or what approving it would do, is no longer what it was. Required for a request for access; a request of another kind has no impact and ignores it."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/approve",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DecideAccessRequestBody(
                        comment=comment,
                        impact_hash=impact_hash,
                    ),
                    DecideAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    def cancel(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Withdraws a request. Only its requester can, and only before it is approved,
        whatever roles they hold."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/cancel",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    def retrieve_impact(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestImpact:
        """What approving a request would do, and what a decider needs to know.

        Visible like the request itself: to its requester, and to a member who
        approved it or could decide it while `request:read` is not denied to them;
        anyone else, and a request that does not exist, get the same 404. It
        states the grant or binding approving would write (new, lengthened, made
        permanent, already held, or refused because the slot is held at another
        resource pin), the keys it confers with their risk tags, and the rule it
        falls under now. The panels that help to decide (what the requester holds,
        who already holds the access, why you may decide, how the requester and you
        approved each other) are present only for a member who could decide the
        request, and the names of the holders also need `grant:read` on the scope.
        For a requester whose environment they cannot read, the answer is the same
        whether or not it exists: the environment and the number of other approvers
        are absent. Only a request for access has an impact (400 otherwise)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/impact",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestImpact)

    def narrow(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        comment: str,
        payload: PermissionRequest | PermissionRequestParam,
        impact_hash: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Approves a request for less than was asked.

        The value is checked against what the request says now: the same permission
        or role, or a key the role gives at that scope; the same scope or deeper; the
        same resource type or one beneath it, never dropped; the resource it was
        pinned to; no longer than asked, and never without the end that was asked
        (`NARROWING_NOT_SUBSET`). A value equal to what was asked is refused
        (`NOTHING_TO_NARROW`). The caller must hold what the narrower value would
        grant and cannot be the requester. Every approval already given stops counting
        (it stays in the record, `invalidated_approvals`) and the caller's is the
        first for the narrower value; the class and the number of approvers never go
        down. What is applied is the narrower value; the asked one stays in
        `asked_payload`.

        :param comment: Why it is approved for less, 1 to 2000 characters. Kept with the approval and shown to the requester.
        :param impact_hash: The `impact_hash` of the impact you read for this request (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when the request, or what approving it would do, is no longer what it was. The impact of the request as it stands, not of the narrower value."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/narrow",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    NarrowAccessRequestBody(
                        comment=comment,
                        impact_hash=impact_hash,
                        payload=payload,
                    ),
                    NarrowAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    def reject(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        reason: str,
        impact_hash: str | None | Unset = UNSET,
        suggestion: PermissionRequest | PermissionRequestParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Rejects a request, or an approved one whose application failed. A
        `suggestion` proposes what the approver would approve instead; it only
        pre-fills the requester's next ask.

        :param impact_hash: The `impact_hash` of the impact you read for this request (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when the request, or what approving it would do, is no longer what it was. Optional: rejecting is safe on a changed request, but a digest that is sent is checked.
        :param reason: Why it is rejected, 1 to 2000 characters. Shown to the requester."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/reject",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RejectAccessRequestBody(
                        impact_hash=impact_hash,
                        reason=reason,
                        suggestion=suggestion,
                    ),
                    RejectAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    def relinquish(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Gives back the access a request wrote.

        In one step the renewals of this request that are still open or approved are
        cancelled, so an approved renewal cannot bring the access back, and what the
        request and its renewals wrote is undone: when an earlier writer outside the
        chain (a direct grant, another request) still holds the access its end comes
        back, otherwise the grant is deleted. Giving back twice answers
        `NOT_RELINQUISHABLE`. Only the member's own applied request for access."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/relinquish",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    def remind(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Reminds the approvers of your open request.

        Sends the approvers who have not decided the same notice they got when it was
        opened. Allowed a day after the request was opened and a day after each
        reminder, and for at most 5 reminders a day across your requests; `429
        REMIND_TOO_SOON` otherwise, with `available_at` in the message. Only while the
        request waits on the organization's approvers."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/remind",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def renew(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        duration_hours: int,
        justification: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Asks for a request's access again, for a new duration.

        Opens a new request for the same access, linked to this one by
        `parent_request_id`: it is checked like any ask (the open and per-hour
        limits, the organization's duration rule) and by the slot's extension cap,
        3 extensions or 720 hours of temporary access in 90 days. Nothing approved on
        this request carries over, and the current end stays until the renewal is
        approved and applied. Only for the member's own applied request for access.

        :param duration_hours: Hours the access lasts from the moment the renewal is applied, 1 to 720.
        :param justification: Why the access is still needed, 1 to 2000 characters. Shown to the approvers in the console; never copied into an email or the audit log."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/renew",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RenewAccessRequestBody(
                        duration_hours=duration_hours,
                        justification=justification,
                    ),
                    RenewAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    def replace(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        justification: str,
        payload: RequestPayload | RequestPayloadParam,
        channel: RequestChannel | RequestChannelLiteral | None | Unset = UNSET,
        origin_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Replaces one of your open requests with a new one.

        For a request whose terms were wrong (another scope, a shorter duration, a
        better reason): the new request is checked exactly like a new ask (the open
        and per-hour limits apply, the old request counts as one of the open ones
        until it closes) and takes its place in one step. The old request closes as
        cancelled with `superseded_by` pointing at the new one; nothing approved on it
        carries over, and the approvers who had acted are told. If the new request
        cannot be opened, the old one stays open.

        :param justification: Why the access is needed, 1 to 2000 characters. Shown to the approvers in the console; never copied into an email or the audit log.
        :param origin_path: The console page the request was asked from, so the requester can be sent back: a harbor-relative path of `[a-z0-9/_\\-.$]`, at most 512 characters, with no scheme, no host and no `..`. One leading `/` is dropped. Anything else is refused with 400."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/replace",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAccessRequestBody(
                        channel=channel,
                        justification=justification,
                        origin_path=origin_path,
                        payload=payload,
                    ),
                    CreateAccessRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)

    def retry(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Queues an approved request whose application failed to be applied again."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/requests/{request_id}/retry",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "request_id": encode_path_param(
                        "request_id", request_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AccessRequestResponse)


class AccessRequestsRequestsWithRawResponse:
    """The methods of :class:`AccessRequestsRequests`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AccessRequestsRequests) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.explain = to_raw_response_wrapper(resource.explain)
        self.list_mine = to_raw_response_wrapper(resource.list_mine)
        self.preview = to_raw_response_wrapper(resource.preview)
        self.list_register = to_raw_response_wrapper(resource.list_register)
        self.retrieve_summary = to_raw_response_wrapper(resource.retrieve_summary)
        self.list_to_review = to_raw_response_wrapper(resource.list_to_review)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.approve = to_raw_response_wrapper(resource.approve)
        self.cancel = to_raw_response_wrapper(resource.cancel)
        self.retrieve_impact = to_raw_response_wrapper(resource.retrieve_impact)
        self.narrow = to_raw_response_wrapper(resource.narrow)
        self.reject = to_raw_response_wrapper(resource.reject)
        self.relinquish = to_raw_response_wrapper(resource.relinquish)
        self.remind = to_raw_response_wrapper(resource.remind)
        self.renew = to_raw_response_wrapper(resource.renew)
        self.replace = to_raw_response_wrapper(resource.replace)
        self.retry = to_raw_response_wrapper(resource.retry)
