# this file is @generated
"""Create signup request API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    CreateSignupRequestBody,
    CreateSignupRequestResponse,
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

if t.TYPE_CHECKING:
    pass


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
        requested_size: str,
        intended_use: str | None | Unset = UNSET,
        organization_name: str | None | Unset = UNSET,
        requester_kind: str | None | Unset = UNSET,
        use_case: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateSignupRequestResponse:
        """Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit
        email verification code; the id returned here is used by
        `/signup-requests/{id}/verify`.

        :param intended_use: The `key` of one of the "trial use" options the settings offer.
        :param organization_name: Required (at most 128 characters) when the chosen requester kind asks for an organization name; ignored otherwise.
        :param requested_size: The `key` of one of the size options the signup page settings offer.
        :param requester_kind: The `key` of one of the "signing up as" options the settings offer.
        :param use_case: At most 2000 characters."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/signup-requests",
                security=[],
                json_body=to_json_value(
                    CreateSignupRequestBody(
                        email=email,
                        intended_use=intended_use,
                        organization_name=organization_name,
                        requested_size=requested_size,
                        requester_kind=requester_kind,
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
        requested_size: str,
        intended_use: str | None | Unset = UNSET,
        organization_name: str | None | Unset = UNSET,
        requester_kind: str | None | Unset = UNSET,
        use_case: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateSignupRequestResponse:
        """Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit
        email verification code; the id returned here is used by
        `/signup-requests/{id}/verify`.

        :param intended_use: The `key` of one of the "trial use" options the settings offer.
        :param organization_name: Required (at most 128 characters) when the chosen requester kind asks for an organization name; ignored otherwise.
        :param requested_size: The `key` of one of the size options the signup page settings offer.
        :param requester_kind: The `key` of one of the "signing up as" options the settings offer.
        :param use_case: At most 2000 characters."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/signup-requests",
                security=[],
                json_body=to_json_value(
                    CreateSignupRequestBody(
                        email=email,
                        intended_use=intended_use,
                        organization_name=organization_name,
                        requested_size=requested_size,
                        requester_kind=requester_kind,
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
