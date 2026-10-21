# this file is @generated
"""Create signup request API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    CreateSignupRequestBody,
    CreateSignupRequestResponse,
    IntendedUse,
    IntendedUseLiteral,
    RequestedSize,
    RequestedSizeLiteral,
    RequesterKind,
    RequesterKindLiteral,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)


class AsyncCreateSignupRequest(ApiBaseAsync):
    """Create signup request API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCreateSignupRequestWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCreateSignupRequestWithRawResponse(self)

    async def create_signup_request(
        self,
        *,
        email: str,
        intended_use: IntendedUse | IntendedUseLiteral,
        requested_size: RequestedSize | RequestedSizeLiteral,
        requester_kind: RequesterKind | RequesterKindLiteral,
        use_case: str,
        organization_name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateSignupRequestResponse:
        """Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit
        email verification code; the id returned here is used by
        `/signup-requests/{id}/verify`.

        :param organization_name: Company/institution name; expected (but not strictly required) when `requester_kind` isn't `personal`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/signup-requests",
                security=[],
                json_body=to_json_value(
                    CreateSignupRequestBody(
                        email=email,
                        intended_use=t.cast("IntendedUse", intended_use),
                        organization_name=organization_name,
                        requested_size=t.cast("RequestedSize", requested_size),
                        requester_kind=t.cast("RequesterKind", requester_kind),
                        use_case=use_case,
                    ),
                    CreateSignupRequestBody,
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
        return decode_response(response, CreateSignupRequestResponse)


class AsyncCreateSignupRequestWithRawResponse:
    """The methods of :class:`AsyncCreateSignupRequest`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCreateSignupRequest) -> None:
        self.create_signup_request = async_to_raw_response_wrapper(
            resource.create_signup_request
        )


class CreateSignupRequest(ApiBaseSync):
    """Create signup request API."""

    @property
    def with_raw_response(self) -> CreateSignupRequestWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CreateSignupRequestWithRawResponse(self)

    def create_signup_request(
        self,
        *,
        email: str,
        intended_use: IntendedUse | IntendedUseLiteral,
        requested_size: RequestedSize | RequestedSizeLiteral,
        requester_kind: RequesterKind | RequesterKindLiteral,
        use_case: str,
        organization_name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateSignupRequestResponse:
        """Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit
        email verification code; the id returned here is used by
        `/signup-requests/{id}/verify`.

        :param organization_name: Company/institution name; expected (but not strictly required) when `requester_kind` isn't `personal`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/signup-requests",
                security=[],
                json_body=to_json_value(
                    CreateSignupRequestBody(
                        email=email,
                        intended_use=t.cast("IntendedUse", intended_use),
                        organization_name=organization_name,
                        requested_size=t.cast("RequestedSize", requested_size),
                        requester_kind=t.cast("RequesterKind", requester_kind),
                        use_case=use_case,
                    ),
                    CreateSignupRequestBody,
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
        return decode_response(response, CreateSignupRequestResponse)


class CreateSignupRequestWithRawResponse:
    """The methods of :class:`CreateSignupRequest`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CreateSignupRequest) -> None:
        self.create_signup_request = to_raw_response_wrapper(
            resource.create_signup_request
        )
