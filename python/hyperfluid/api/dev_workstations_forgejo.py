# this file is @generated
"""Dev workstations forgejo API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ForgejoRepoEntry,
)
from ..serialization import UNSET, Unset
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


class AsyncDevWorkstationsForgejo(ApiBaseAsync):
    """Dev workstations forgejo API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsForgejoWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsForgejoWithRawResponse(self)

    async def list_dev_forgejo_repositories(
        self,
        harbor_id: UUID,
        *,
        q: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ForgejoRepoEntry]:
        """`GET /api/dev/forgejo/{harbor_id}/repositories`.

        :param q: Case-insensitive substring filter applied on `full_name`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/forgejo/{harbor_id}/repositories",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
                    },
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
        return decode_response(response, list[ForgejoRepoEntry])

    async def list_dev_forgejo_repository_branches(
        self,
        harbor_id: UUID,
        owner: str,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[str]:
        """`GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "owner": owner,
                    "name": name,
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
        return decode_response(response, list[str])


class AsyncDevWorkstationsForgejoWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsForgejo`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsForgejo) -> None:
        self.list_dev_forgejo_repositories = async_to_raw_response_wrapper(
            resource.list_dev_forgejo_repositories
        )
        self.list_dev_forgejo_repository_branches = async_to_raw_response_wrapper(
            resource.list_dev_forgejo_repository_branches
        )


class DevWorkstationsForgejo(ApiBaseSync):
    """Dev workstations forgejo API."""

    @property
    def with_raw_response(self) -> DevWorkstationsForgejoWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsForgejoWithRawResponse(self)

    def list_dev_forgejo_repositories(
        self,
        harbor_id: UUID,
        *,
        q: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ForgejoRepoEntry]:
        """`GET /api/dev/forgejo/{harbor_id}/repositories`.

        :param q: Case-insensitive substring filter applied on `full_name`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/forgejo/{harbor_id}/repositories",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
                    },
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
        return decode_response(response, list[ForgejoRepoEntry])

    def list_dev_forgejo_repository_branches(
        self,
        harbor_id: UUID,
        owner: str,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[str]:
        """`GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "owner": owner,
                    "name": name,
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
        return decode_response(response, list[str])


class DevWorkstationsForgejoWithRawResponse:
    """The methods of :class:`DevWorkstationsForgejo`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsForgejo) -> None:
        self.list_dev_forgejo_repositories = to_raw_response_wrapper(
            resource.list_dev_forgejo_repositories
        )
        self.list_dev_forgejo_repository_branches = to_raw_response_wrapper(
            resource.list_dev_forgejo_repository_branches
        )
