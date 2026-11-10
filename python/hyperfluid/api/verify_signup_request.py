# this file is @generated
"""Verify signup request API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    VerifySignupRequestBody,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    encode_path_param,
)

if t.TYPE_CHECKING:
    pass


class AsyncVerifySignupRequest(ApiBaseAsync):
    """Verify signup request API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncVerifySignupRequestWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncVerifySignupRequestWithRawResponse(self)

    async def verify_signup_request(
        self,
        id: UUID,
        *,
        code: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Redeem the emailed 6-digit code. Errors are deliberately generic 4xx
        messages (invalid/expired code) — never confirming or denying whether a
        given id/email exists beyond what the caller already knows (they hold the
        id returned by the create call)."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/signup-requests/{id}/verify",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                security=[],
                json_body=to_json_value(
                    VerifySignupRequestBody(
                        code=code,
                    ),
                    VerifySignupRequestBody,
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


class AsyncVerifySignupRequestWithRawResponse:
    """The methods of :class:`AsyncVerifySignupRequest`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVerifySignupRequest) -> None:
        self.verify_signup_request = async_to_raw_response_wrapper(
            resource.verify_signup_request
        )


class VerifySignupRequest(ApiBaseSync):
    """Verify signup request API."""

    @property
    def with_raw_response(self) -> VerifySignupRequestWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return VerifySignupRequestWithRawResponse(self)

    def verify_signup_request(
        self,
        id: UUID,
        *,
        code: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Redeem the emailed 6-digit code. Errors are deliberately generic 4xx
        messages (invalid/expired code) — never confirming or denying whether a
        given id/email exists beyond what the caller already knows (they hold the
        id returned by the create call)."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/signup-requests/{id}/verify",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                security=[],
                json_body=to_json_value(
                    VerifySignupRequestBody(
                        code=code,
                    ),
                    VerifySignupRequestBody,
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


class VerifySignupRequestWithRawResponse:
    """The methods of :class:`VerifySignupRequest`, returning an :class:`APIResponse`."""

    def __init__(self, resource: VerifySignupRequest) -> None:
        self.verify_signup_request = to_raw_response_wrapper(
            resource.verify_signup_request
        )
