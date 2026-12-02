# this file is @generated
"""Manifests API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ApplyManifestsRequest,
    ApplyManifestsResponse,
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
    serialize_query_params,
)

if t.TYPE_CHECKING:
    pass


class AsyncManifests(ApiBaseAsync):
    """Manifests API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncManifestsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManifestsWithRawResponse(self)

    async def apply(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        documents: str,
        dry_run: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ApplyManifestsResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply`.

        :param documents: Multi-document YAML, 1 MiB at most.
        :param dry_run: Plan and validate, create nothing."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "dry_run": dry_run,
                    },
                ),
                json_body=to_json_value(
                    ApplyManifestsRequest(
                        documents=documents,
                    ),
                    ApplyManifestsRequest,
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
        return decode_response(response, ApplyManifestsResponse)


class AsyncManifestsWithRawResponse:
    """The methods of :class:`AsyncManifests`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManifests) -> None:
        self.apply = async_to_raw_response_wrapper(resource.apply)


class Manifests(ApiBaseSync):
    """Manifests API."""

    @property
    def with_raw_response(self) -> ManifestsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManifestsWithRawResponse(self)

    def apply(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        documents: str,
        dry_run: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ApplyManifestsResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply`.

        :param documents: Multi-document YAML, 1 MiB at most.
        :param dry_run: Plan and validate, create nothing."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "dry_run": dry_run,
                    },
                ),
                json_body=to_json_value(
                    ApplyManifestsRequest(
                        documents=documents,
                    ),
                    ApplyManifestsRequest,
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
        return decode_response(response, ApplyManifestsResponse)


class ManifestsWithRawResponse:
    """The methods of :class:`Manifests`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Manifests) -> None:
        self.apply = to_raw_response_wrapper(resource.apply)
