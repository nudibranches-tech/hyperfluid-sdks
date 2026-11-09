# this file is @generated
"""Register invitation API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    RegisterInvitationRequest,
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


class AsyncRegisterInvitation(ApiBaseAsync):
    """Register invitation API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRegisterInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRegisterInvitationWithRawResponse(self)

    async def register_invitation(
        self,
        token: str,
        *,
        first_name: str,
        last_name: str,
        password: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/invitations/{token}/register`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/invitations/{token}/register",
                path_params={
                    "token": token,
                },
                security=[],
                json_body=to_json_value(
                    RegisterInvitationRequest(
                        first_name=first_name,
                        last_name=last_name,
                        password=password,
                    ),
                    RegisterInvitationRequest,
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


class AsyncRegisterInvitationWithRawResponse:
    """The methods of :class:`AsyncRegisterInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRegisterInvitation) -> None:
        self.register_invitation = async_to_raw_response_wrapper(
            resource.register_invitation
        )


class RegisterInvitation(ApiBaseSync):
    """Register invitation API."""

    @property
    def with_raw_response(self) -> RegisterInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RegisterInvitationWithRawResponse(self)

    def register_invitation(
        self,
        token: str,
        *,
        first_name: str,
        last_name: str,
        password: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/invitations/{token}/register`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/invitations/{token}/register",
                path_params={
                    "token": token,
                },
                security=[],
                json_body=to_json_value(
                    RegisterInvitationRequest(
                        first_name=first_name,
                        last_name=last_name,
                        password=password,
                    ),
                    RegisterInvitationRequest,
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


class RegisterInvitationWithRawResponse:
    """The methods of :class:`RegisterInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RegisterInvitation) -> None:
        self.register_invitation = to_raw_response_wrapper(resource.register_invitation)
