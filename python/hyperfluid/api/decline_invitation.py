# this file is @generated
"""Decline invitation API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
)


class AsyncDeclineInvitation(ApiBaseAsync):
    """Decline invitation API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDeclineInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDeclineInvitationWithRawResponse(self)

    async def decline_invitation(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/invitations/{token}/decline`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/invitations/{token}/decline",
                path_params={
                    "token": token,
                },
                security=[],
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


class AsyncDeclineInvitationWithRawResponse:
    """The methods of :class:`AsyncDeclineInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDeclineInvitation) -> None:
        self.decline_invitation = async_to_raw_response_wrapper(
            resource.decline_invitation
        )


class DeclineInvitation(ApiBaseSync):
    """Decline invitation API."""

    @property
    def with_raw_response(self) -> DeclineInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DeclineInvitationWithRawResponse(self)

    def decline_invitation(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/invitations/{token}/decline`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/invitations/{token}/decline",
                path_params={
                    "token": token,
                },
                security=[],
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


class DeclineInvitationWithRawResponse:
    """The methods of :class:`DeclineInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DeclineInvitation) -> None:
        self.decline_invitation = to_raw_response_wrapper(resource.decline_invitation)
