# this file is @generated
"""Get invitation preview API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    InvitationPreview,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)


class AsyncGetInvitationPreview(ApiBaseAsync):
    """Get invitation preview API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncGetInvitationPreviewWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncGetInvitationPreviewWithRawResponse(self)

    async def preview_invitation(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InvitationPreview:
        """`GET /api/v1/invitations/{token}/preview`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/invitations/{token}/preview",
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
        return decode_response(response, InvitationPreview)


class AsyncGetInvitationPreviewWithRawResponse:
    """The methods of :class:`AsyncGetInvitationPreview`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncGetInvitationPreview) -> None:
        self.preview_invitation = async_to_raw_response_wrapper(
            resource.preview_invitation
        )


class GetInvitationPreview(ApiBaseSync):
    """Get invitation preview API."""

    @property
    def with_raw_response(self) -> GetInvitationPreviewWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return GetInvitationPreviewWithRawResponse(self)

    def preview_invitation(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InvitationPreview:
        """`GET /api/v1/invitations/{token}/preview`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/invitations/{token}/preview",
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
        return decode_response(response, InvitationPreview)


class GetInvitationPreviewWithRawResponse:
    """The methods of :class:`GetInvitationPreview`, returning an :class:`APIResponse`."""

    def __init__(self, resource: GetInvitationPreview) -> None:
        self.preview_invitation = to_raw_response_wrapper(resource.preview_invitation)
