# this file is @generated
"""Volumes API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateVolumeCrdRequestBody,
    PatchVolumeCrdRequestBody,
    SortDir,
    SortDirLiteral,
    VolumeBackupInput,
    VolumeResponse,
    VolumeSort,
    VolumeSortLiteral,
    VolumesPage,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncVolumesListPage,
    VolumesListPage,
)
from ._pagination import (
    AsyncPaginator,
    PagePaging,
)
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
    from ..models import (
        VolumeBackupInputParam,
    )


class AsyncVolumes(ApiBaseAsync):
    """Volumes API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncVolumesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncVolumesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        sort: VolumeSort | VolumeSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[VolumeResponse, AsyncVolumesListPage]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes`: the first page, iterate it for every item.

        :param page: Zero-based page index. Absent defaults to the first page.
        :param limit: Page size, clamped to `[1, 200]`. Absent defaults to 50.
        :param search: Case-insensitive substring match on the volume name. Absent matches every name.
        :param sort: Column to order by. Absent keeps the default, newest volume first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        async def fetch(page_param: int | None) -> VolumesPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes",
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
                            "page": page_param,
                            "limit": limit,
                            "search": search,
                            "sort": sort,
                            "dir": dir,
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
            return decode_response(response, VolumesPage)

        paging = PagePaging[VolumesPage, VolumeResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(lambda: AsyncVolumesListPage._first(fetch, page, paging))

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        size_gib: int,
        description: str | None | Unset = UNSET,
        volume_backend: str | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd`.

        :param description: Optional description, at most 500 characters.
        :param name: Volume name, the `HfVolume`'s `metadata.name`: a lowercase DNS-1123 label of 1 to 57 characters, so that `hfvol-<name>` still fits a Kubernetes name. Unique in the environment.
        :param size_gib: Size in GiB, 1 to 65536. A volume can only grow afterwards.
        :param volume_backend: The volume backend to place the volume on. Absent lets the platform choose (the environment, organization or platform default)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateVolumeCrdRequestBody(
                        description=description,
                        name=name,
                        size_gib=size_gib,
                        volume_backend=volume_backend,
                        volume_backup=volume_backup,
                    ),
                    CreateVolumeCrdRequestBody,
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
        return decode_response(response, VolumeResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        volume_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeResponse:
        """`GET /api/v1/organizations/{organization_id}/volumes/{volume_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/volumes/{volume_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "volume_id": encode_path_param(
                        "volume_id", volume_id, "simple", False
                    ),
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
        return decode_response(response, VolumeResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        volume_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/volumes/{volume_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "volume_id": encode_path_param(
                        "volume_id", volume_id, "simple", False
                    ),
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

    async def update_crd(
        self,
        organization_id: UUID,
        volume_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        size_gib: int | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeResponse:
        """`PATCH /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd`.

        :param description: The new description, at most 500 characters. An empty string clears it.
        :param size_gib: The new size in GiB. A volume can only grow, and only when its storage class supports expansion."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/volumes/{volume_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "volume_id": encode_path_param(
                        "volume_id", volume_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchVolumeCrdRequestBody(
                        description=description,
                        size_gib=size_gib,
                        volume_backup=volume_backup,
                    ),
                    PatchVolumeCrdRequestBody,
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
        return decode_response(response, VolumeResponse)


class AsyncVolumesWithRawResponse:
    """The methods of :class:`AsyncVolumes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVolumes) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)


class Volumes(ApiBaseSync):
    """Volumes API."""

    @property
    def with_raw_response(self) -> VolumesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return VolumesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        sort: VolumeSort | VolumeSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumesListPage:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes`: the first page, iterate it for every item.

        :param page: Zero-based page index. Absent defaults to the first page.
        :param limit: Page size, clamped to `[1, 200]`. Absent defaults to 50.
        :param search: Case-insensitive substring match on the volume name. Absent matches every name.
        :param sort: Column to order by. Absent keeps the default, newest volume first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        def fetch(page_param: int | None) -> VolumesPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes",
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
                            "page": page_param,
                            "limit": limit,
                            "search": search,
                            "sort": sort,
                            "dir": dir,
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
            return decode_response(response, VolumesPage)

        paging = PagePaging[VolumesPage, VolumeResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return VolumesListPage._first(fetch, page, paging)

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        size_gib: int,
        description: str | None | Unset = UNSET,
        volume_backend: str | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd`.

        :param description: Optional description, at most 500 characters.
        :param name: Volume name, the `HfVolume`'s `metadata.name`: a lowercase DNS-1123 label of 1 to 57 characters, so that `hfvol-<name>` still fits a Kubernetes name. Unique in the environment.
        :param size_gib: Size in GiB, 1 to 65536. A volume can only grow afterwards.
        :param volume_backend: The volume backend to place the volume on. Absent lets the platform choose (the environment, organization or platform default)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateVolumeCrdRequestBody(
                        description=description,
                        name=name,
                        size_gib=size_gib,
                        volume_backend=volume_backend,
                        volume_backup=volume_backup,
                    ),
                    CreateVolumeCrdRequestBody,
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
        return decode_response(response, VolumeResponse)

    def retrieve(
        self,
        organization_id: UUID,
        volume_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeResponse:
        """`GET /api/v1/organizations/{organization_id}/volumes/{volume_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/volumes/{volume_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "volume_id": encode_path_param(
                        "volume_id", volume_id, "simple", False
                    ),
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
        return decode_response(response, VolumeResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        volume_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/volumes/{volume_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "volume_id": encode_path_param(
                        "volume_id", volume_id, "simple", False
                    ),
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

    def update_crd(
        self,
        organization_id: UUID,
        volume_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        size_gib: int | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeResponse:
        """`PATCH /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd`.

        :param description: The new description, at most 500 characters. An empty string clears it.
        :param size_gib: The new size in GiB. A volume can only grow, and only when its storage class supports expansion."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/volumes/{volume_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "volume_id": encode_path_param(
                        "volume_id", volume_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchVolumeCrdRequestBody(
                        description=description,
                        size_gib=size_gib,
                        volume_backup=volume_backup,
                    ),
                    PatchVolumeCrdRequestBody,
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
        return decode_response(response, VolumeResponse)


class VolumesWithRawResponse:
    """The methods of :class:`Volumes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Volumes) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
