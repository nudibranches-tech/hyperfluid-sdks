# this file is @generated
"""Access requests requests API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AccessRequestListResponse,
    AccessRequestResponse,
    CreateAccessRequestBody,
    DecideAccessRequestBody,
    RejectAccessRequestBody,
    RequestPayload,
    RequestState,
    RequestStateLiteral,
)
from ..serialization import UNSET, Unset, to_json_value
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

        :param justification: Why the access is needed, 1 to 2000 characters. Shown to the approvers in the console; never copied into an email or the audit log."""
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
                        justification=justification,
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

        Visible to its requester, to a member who could decide it and to a member who
        approved it; anyone else gets 404."""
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

        :param comment: An optional note kept with the approval, at most 2000 characters."""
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
        """Withdraws a request. Only its requester can, and only before it is approved."""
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

    async def reject(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Rejects a request, or an approved one whose application failed.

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
                        reason=reason,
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
        self.list_mine = async_to_raw_response_wrapper(resource.list_mine)
        self.list_to_review = async_to_raw_response_wrapper(resource.list_to_review)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.approve = async_to_raw_response_wrapper(resource.approve)
        self.cancel = async_to_raw_response_wrapper(resource.cancel)
        self.reject = async_to_raw_response_wrapper(resource.reject)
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

        :param justification: Why the access is needed, 1 to 2000 characters. Shown to the approvers in the console; never copied into an email or the audit log."""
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
                        justification=justification,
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

        Visible to its requester, to a member who could decide it and to a member who
        approved it; anyone else gets 404."""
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

        :param comment: An optional note kept with the approval, at most 2000 characters."""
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
        """Withdraws a request. Only its requester can, and only before it is approved."""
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

    def reject(
        self,
        organization_id: UUID,
        request_id: UUID,
        *,
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestResponse:
        """Rejects a request, or an approved one whose application failed.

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
                        reason=reason,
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
        self.list_mine = to_raw_response_wrapper(resource.list_mine)
        self.list_to_review = to_raw_response_wrapper(resource.list_to_review)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.approve = to_raw_response_wrapper(resource.approve)
        self.cancel = to_raw_response_wrapper(resource.cancel)
        self.reject = to_raw_response_wrapper(resource.reject)
        self.retry = to_raw_response_wrapper(resource.retry)
