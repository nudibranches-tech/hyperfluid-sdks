# this file is @generated
"""Redeem invitation API."""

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


class AsyncRedeemInvitation(ApiBaseAsync):
    """Redeem invitation API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRedeemInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRedeemInvitationWithRawResponse(self)

    async def redeem_invitation(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/invitations/{token}/redeem`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/invitations/{token}/redeem",
                path_params={
                    "token": token,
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


class AsyncRedeemInvitationWithRawResponse:
    """The methods of :class:`AsyncRedeemInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRedeemInvitation) -> None:
        self.redeem_invitation = async_to_raw_response_wrapper(
            resource.redeem_invitation
        )


class RedeemInvitation(ApiBaseSync):
    """Redeem invitation API."""

    @property
    def with_raw_response(self) -> RedeemInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RedeemInvitationWithRawResponse(self)

    def redeem_invitation(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/invitations/{token}/redeem`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/invitations/{token}/redeem",
                path_params={
                    "token": token,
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


class RedeemInvitationWithRawResponse:
    """The methods of :class:`RedeemInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RedeemInvitation) -> None:
        self.redeem_invitation = to_raw_response_wrapper(resource.redeem_invitation)
