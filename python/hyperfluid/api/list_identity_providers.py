# this file is @generated
"""List identity providers API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    InvitationIdentityProvider,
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


class AsyncListIdentityProviders(ApiBaseAsync):
    """List identity providers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncListIdentityProvidersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncListIdentityProvidersWithRawResponse(self)

    async def list_invitation_identity_providers(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[InvitationIdentityProvider]:
        """`GET /api/v1/invitations/{token}/identity-providers`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/invitations/{token}/identity-providers",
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
        return decode_response(response, list[InvitationIdentityProvider])


class AsyncListIdentityProvidersWithRawResponse:
    """The methods of :class:`AsyncListIdentityProviders`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncListIdentityProviders) -> None:
        self.list_invitation_identity_providers = async_to_raw_response_wrapper(
            resource.list_invitation_identity_providers
        )


class ListIdentityProviders(ApiBaseSync):
    """List identity providers API."""

    @property
    def with_raw_response(self) -> ListIdentityProvidersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ListIdentityProvidersWithRawResponse(self)

    def list_invitation_identity_providers(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[InvitationIdentityProvider]:
        """`GET /api/v1/invitations/{token}/identity-providers`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/invitations/{token}/identity-providers",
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
        return decode_response(response, list[InvitationIdentityProvider])


class ListIdentityProvidersWithRawResponse:
    """The methods of :class:`ListIdentityProviders`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ListIdentityProviders) -> None:
        self.list_invitation_identity_providers = to_raw_response_wrapper(
            resource.list_invitation_identity_providers
        )
