# this file is @generated
"""Nextflow API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateNextflowCrdRequestBody,
    NextflowCrdResponse,
    NextflowDefaultsResponse,
    NextflowEgressRequest,
    NextflowHeadRequest,
    NextflowResponse,
    NextflowScmRequest,
    NextflowStorageRequest,
    NextflowTaskQuotaRequest,
    PatchNextflowCrdRequestBody,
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
from .nextflow_runs import (
    AsyncNextflowRuns,
    AsyncNextflowRunsWithRawResponse,
    NextflowRuns,
    NextflowRunsWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        NextflowEgressRequestParam,
        NextflowHeadRequestParam,
        NextflowScmRequestParam,
        NextflowStorageRequestParam,
        NextflowTaskQuotaRequestParam,
    )


class AsyncNextflow(ApiBaseAsync):
    """Nextflow API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncNextflowWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncNextflowWithRawResponse(self)

    @functools.cached_property
    def runs(self) -> AsyncNextflowRuns:
        """The runs API."""
        return AsyncNextflowRuns(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NextflowResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows",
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
                        "slug": slug,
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
        return decode_response(response, list[NextflowResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        buckets: builtins.list[str] | None = None,
        config: str | None = None,
        description: str | None | Unset = UNSET,
        egress: NextflowEgressRequest
        | NextflowEgressRequestParam
        | None
        | Unset = UNSET,
        head: NextflowHeadRequest | NextflowHeadRequestParam | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        scm: NextflowScmRequest | NextflowScmRequestParam | None | Unset = UNSET,
        storage: NextflowStorageRequest
        | NextflowStorageRequestParam
        | None
        | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        task_quota: NextflowTaskQuotaRequest
        | NextflowTaskQuotaRequestParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd`.

        :param buckets: Harbor buckets the head may read and write.
        :param config: Nextflow configuration applied to every run of the environment. At most 64 KiB.
        :param description: Optional description.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param runtime_image: Override the platform Nextflow runtime image. When omitted, the platform's image is used. Replaces the platform image wholesale, including its launch wrapper and plugin allowlist.
        :param tags: User-defined tags, under the platform tag rule: at most 20, each 1 to 64 bytes."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateNextflowCrdRequestBody(
                        buckets=buckets,
                        config=config,
                        description=description,
                        egress=egress,
                        head=head,
                        name=name,
                        runtime_image=runtime_image,
                        scm=scm,
                        storage=storage,
                        tags=tags,
                        task_quota=task_quota,
                    ),
                    CreateNextflowCrdRequestBody,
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
        return decode_response(response, NextflowResponse)

    async def list_defaults(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowDefaultsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, NextflowDefaultsResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowResponse:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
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
        return decode_response(response, NextflowResponse)

    async def retrieve_crd(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowCrdResponse:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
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
        return decode_response(response, NextflowCrdResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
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
        nextflow_id: UUID,
        *,
        buckets: builtins.list[str] | None | Unset = UNSET,
        config: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: NextflowEgressRequest
        | NextflowEgressRequestParam
        | None
        | Unset = UNSET,
        head: NextflowHeadRequest | NextflowHeadRequestParam | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        scm: NextflowScmRequest | NextflowScmRequestParam | None | Unset = UNSET,
        storage: NextflowStorageRequest
        | NextflowStorageRequestParam
        | None
        | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        task_quota: NextflowTaskQuotaRequest
        | NextflowTaskQuotaRequestParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`.

        :param buckets: Replace the environment's bucket list. Omitted = unchanged; an empty list clears it.
        :param config: Replace the environment's Nextflow config text. Omitted = unchanged; `null` (or an empty string) clears it.
        :param description: Optional description.
        :param runtime_image: Override the platform Nextflow runtime image. Omitted = unchanged; `null` (or an empty string) clears the pin back to the platform default.
        :param tags: User-defined tags, under the platform tag rule: at most 20, each 1 to 64 bytes; the tags already stored are accepted as they are."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchNextflowCrdRequestBody(
                        buckets=buckets,
                        config=config,
                        description=description,
                        egress=egress,
                        head=head,
                        runtime_image=runtime_image,
                        scm=scm,
                        storage=storage,
                        tags=tags,
                        task_quota=task_quota,
                    ),
                    PatchNextflowCrdRequestBody,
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


class AsyncNextflowWithRawResponse:
    """The methods of :class:`AsyncNextflow`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncNextflow) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.list_defaults = async_to_raw_response_wrapper(resource.list_defaults)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)

    @property
    def runs(self) -> AsyncNextflowRunsWithRawResponse:
        """The runs API."""
        return AsyncNextflowRunsWithRawResponse(self._resource.runs)


class Nextflow(ApiBaseSync):
    """Nextflow API."""

    @property
    def with_raw_response(self) -> NextflowWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return NextflowWithRawResponse(self)

    @functools.cached_property
    def runs(self) -> NextflowRuns:
        """The runs API."""
        return NextflowRuns(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NextflowResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows",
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
                        "slug": slug,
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
        return decode_response(response, list[NextflowResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        buckets: builtins.list[str] | None = None,
        config: str | None = None,
        description: str | None | Unset = UNSET,
        egress: NextflowEgressRequest
        | NextflowEgressRequestParam
        | None
        | Unset = UNSET,
        head: NextflowHeadRequest | NextflowHeadRequestParam | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        scm: NextflowScmRequest | NextflowScmRequestParam | None | Unset = UNSET,
        storage: NextflowStorageRequest
        | NextflowStorageRequestParam
        | None
        | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        task_quota: NextflowTaskQuotaRequest
        | NextflowTaskQuotaRequestParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd`.

        :param buckets: Harbor buckets the head may read and write.
        :param config: Nextflow configuration applied to every run of the environment. At most 64 KiB.
        :param description: Optional description.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param runtime_image: Override the platform Nextflow runtime image. When omitted, the platform's image is used. Replaces the platform image wholesale, including its launch wrapper and plugin allowlist.
        :param tags: User-defined tags, under the platform tag rule: at most 20, each 1 to 64 bytes."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateNextflowCrdRequestBody(
                        buckets=buckets,
                        config=config,
                        description=description,
                        egress=egress,
                        head=head,
                        name=name,
                        runtime_image=runtime_image,
                        scm=scm,
                        storage=storage,
                        tags=tags,
                        task_quota=task_quota,
                    ),
                    CreateNextflowCrdRequestBody,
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
        return decode_response(response, NextflowResponse)

    def list_defaults(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowDefaultsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, NextflowDefaultsResponse)

    def retrieve(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowResponse:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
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
        return decode_response(response, NextflowResponse)

    def retrieve_crd(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowCrdResponse:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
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
        return decode_response(response, NextflowCrdResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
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
        nextflow_id: UUID,
        *,
        buckets: builtins.list[str] | None | Unset = UNSET,
        config: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: NextflowEgressRequest
        | NextflowEgressRequestParam
        | None
        | Unset = UNSET,
        head: NextflowHeadRequest | NextflowHeadRequestParam | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        scm: NextflowScmRequest | NextflowScmRequestParam | None | Unset = UNSET,
        storage: NextflowStorageRequest
        | NextflowStorageRequestParam
        | None
        | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        task_quota: NextflowTaskQuotaRequest
        | NextflowTaskQuotaRequestParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`.

        :param buckets: Replace the environment's bucket list. Omitted = unchanged; an empty list clears it.
        :param config: Replace the environment's Nextflow config text. Omitted = unchanged; `null` (or an empty string) clears it.
        :param description: Optional description.
        :param runtime_image: Override the platform Nextflow runtime image. Omitted = unchanged; `null` (or an empty string) clears the pin back to the platform default.
        :param tags: User-defined tags, under the platform tag rule: at most 20, each 1 to 64 bytes; the tags already stored are accepted as they are."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchNextflowCrdRequestBody(
                        buckets=buckets,
                        config=config,
                        description=description,
                        egress=egress,
                        head=head,
                        runtime_image=runtime_image,
                        scm=scm,
                        storage=storage,
                        tags=tags,
                        task_quota=task_quota,
                    ),
                    PatchNextflowCrdRequestBody,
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


class NextflowWithRawResponse:
    """The methods of :class:`Nextflow`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Nextflow) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.list_defaults = to_raw_response_wrapper(resource.list_defaults)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)

    @property
    def runs(self) -> NextflowRunsWithRawResponse:
        """The runs API."""
        return NextflowRunsWithRawResponse(self._resource.runs)
