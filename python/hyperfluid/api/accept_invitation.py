# this file is @generated
"""Accept invitation API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    AcceptInvitationBody,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
)

if t.TYPE_CHECKING:
    pass


class AsyncAcceptInvitation(ApiBaseAsync):
    """Accept invitation API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAcceptInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAcceptInvitationWithRawResponse(self)

    async def accept_invitation(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/invitations/{token}/accept`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/invitations/{token}/accept",
                path_params={
                    "token": token,
                },
                json_body=to_json_value(AcceptInvitationBody(), AcceptInvitationBody)
                or None,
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


class AsyncAcceptInvitationWithRawResponse:
    """The methods of :class:`AsyncAcceptInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAcceptInvitation) -> None:
        self.accept_invitation = async_to_raw_response_wrapper(
            resource.accept_invitation
        )


class AcceptInvitation(ApiBaseSync):
    """Accept invitation API."""

    @property
    def with_raw_response(self) -> AcceptInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AcceptInvitationWithRawResponse(self)

    def accept_invitation(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/invitations/{token}/accept`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/invitations/{token}/accept",
                path_params={
                    "token": token,
                },
                json_body=to_json_value(AcceptInvitationBody(), AcceptInvitationBody)
                or None,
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


class AcceptInvitationWithRawResponse:
    """The methods of :class:`AcceptInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AcceptInvitation) -> None:
        self.accept_invitation = to_raw_response_wrapper(resource.accept_invitation)
