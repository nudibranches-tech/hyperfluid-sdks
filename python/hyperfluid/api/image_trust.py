# this file is @generated
"""Image trust API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DigestSignaturesRequest,
    DigestSignaturesResponse,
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
)

if t.TYPE_CHECKING:
    pass


class AsyncImageTrust(ApiBaseAsync):
    """Image trust API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncImageTrustWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncImageTrustWithRawResponse(self)

    async def create_digest(
        self,
        organization_id: UUID,
        *,
        digests: list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DigestSignaturesResponse:
        """Whether each digest is signed by a signer trusted for the organization,
        and by whom.

        :param digests: Image manifest digests (`sha256:…`), at most 200."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/image-trust/digests",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DigestSignaturesRequest(
                        digests=digests,
                    ),
                    DigestSignaturesRequest,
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
        return decode_response(response, DigestSignaturesResponse)


class AsyncImageTrustWithRawResponse:
    """The methods of :class:`AsyncImageTrust`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncImageTrust) -> None:
        self.create_digest = async_to_raw_response_wrapper(resource.create_digest)


class ImageTrust(ApiBaseSync):
    """Image trust API."""

    @property
    def with_raw_response(self) -> ImageTrustWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ImageTrustWithRawResponse(self)

    def create_digest(
        self,
        organization_id: UUID,
        *,
        digests: list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DigestSignaturesResponse:
        """Whether each digest is signed by a signer trusted for the organization,
        and by whom.

        :param digests: Image manifest digests (`sha256:…`), at most 200."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/image-trust/digests",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DigestSignaturesRequest(
                        digests=digests,
                    ),
                    DigestSignaturesRequest,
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
        return decode_response(response, DigestSignaturesResponse)


class ImageTrustWithRawResponse:
    """The methods of :class:`ImageTrust`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ImageTrust) -> None:
        self.create_digest = to_raw_response_wrapper(resource.create_digest)
