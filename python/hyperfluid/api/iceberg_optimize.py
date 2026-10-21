# this file is @generated
"""Iceberg optimize API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    IcebergOptimizeConfig,
    IcebergOptimizeRun,
    IcebergOptimizeRunsPage,
    IcebergOptimizeSummary,
    UpsertOptimizeConfigRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncIcebergOptimizeListDataContainerOptimizeHistoryPage,
    IcebergOptimizeListDataContainerOptimizeHistoryPage,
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
from .iceberg_optimize_runs import (
    AsyncIcebergOptimizeRuns,
    AsyncIcebergOptimizeRunsWithRawResponse,
    IcebergOptimizeRuns,
    IcebergOptimizeRunsWithRawResponse,
)


class AsyncIcebergOptimize(ApiBaseAsync):
    """Iceberg optimize API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergOptimizeWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergOptimizeWithRawResponse(self)

    @functools.cached_property
    def runs(self) -> AsyncIcebergOptimizeRuns:
        """The runs API."""
        return AsyncIcebergOptimizeRuns(self._cfg, self._httpx_client)

    async def retrieve_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeConfig:
        """`GET /api/v1/data-containers/{data_container_id}/optimize`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeConfig)

    async def update_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        analyze_statistics_enabled: bool | None = None,
        compact_files_enabled: bool | None = None,
        compact_files_size_threshold: str | None | Unset = UNSET,
        exclude_patterns: list[str] | None = None,
        expire_snapshots_enabled: bool | None = None,
        expire_snapshots_retention: str | None | Unset = UNSET,
        include_patterns: list[str] | None = None,
        max_duration_minutes: int | None | Unset = UNSET,
        max_parallel_tables: int | None = None,
        remove_orphan_files_enabled: bool | None = None,
        remove_orphan_files_retention: str | None | Unset = UNSET,
        schedule: str | None = None,
        skip_unchanged: bool | None = None,
        suspend: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeConfig:
        """`PUT /api/v1/data-containers/{data_container_id}/optimize`.

        :param analyze_statistics_enabled: Collect table statistics with `ANALYZE` on every run. Off by default."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpsertOptimizeConfigRequest(
                        analyze_statistics_enabled=analyze_statistics_enabled,
                        compact_files_enabled=compact_files_enabled,
                        compact_files_size_threshold=compact_files_size_threshold,
                        exclude_patterns=exclude_patterns,
                        expire_snapshots_enabled=expire_snapshots_enabled,
                        expire_snapshots_retention=expire_snapshots_retention,
                        include_patterns=include_patterns,
                        max_duration_minutes=max_duration_minutes,
                        max_parallel_tables=max_parallel_tables,
                        remove_orphan_files_enabled=remove_orphan_files_enabled,
                        remove_orphan_files_retention=remove_orphan_files_retention,
                        schedule=schedule,
                        skip_unchanged=skip_unchanged,
                        suspend=suspend,
                    ),
                    UpsertOptimizeConfigRequest,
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
        return decode_response(response, IcebergOptimizeConfig)

    async def delete_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/{data_container_id}/optimize`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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

    def list_data_container_optimize_history(
        self,
        data_container_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        IcebergOptimizeRun, AsyncIcebergOptimizeListDataContainerOptimizeHistoryPage
    ]:
        """`GET /api/v1/data-containers/{data_container_id}/optimize/history`: the first page, iterate it for every item.

        :param page: Zero-based page index (default 0).
        :param limit: Page size, clamped to 1–200 (default 20)."""

        async def fetch(page_param: int | None) -> IcebergOptimizeRunsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/data-containers/{data_container_id}/optimize/history",
                    path_params={
                        "data_container_id": encode_path_param(
                            "data_container_id", data_container_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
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
            return decode_response(response, IcebergOptimizeRunsPage)

        paging = PagePaging[IcebergOptimizeRunsPage, IcebergOptimizeRun](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncIcebergOptimizeListDataContainerOptimizeHistoryPage._first(
                fetch, page, paging
            )
        )

    async def retrieve_data_container_optimize_summary(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeSummary:
        """Rolling outcome of this catalog's maintenance.

        Read from the runs the console recorded, not from the metrics store: the
        runner is a batch pod that is gone by the time anyone looks, so what it did
        is reported to us and kept rather than scraped."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize/summary",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeSummary)

    async def optimize_trigger_data_container(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeRun:
        """`POST /api/v1/data-containers/{data_container_id}/optimize/trigger`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/{data_container_id}/optimize/trigger",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeRun)


class AsyncIcebergOptimizeWithRawResponse:
    """The methods of :class:`AsyncIcebergOptimize`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergOptimize) -> None:
        self._resource = resource
        self.retrieve_data_container_optimize = async_to_raw_response_wrapper(
            resource.retrieve_data_container_optimize
        )
        self.update_data_container_optimize = async_to_raw_response_wrapper(
            resource.update_data_container_optimize
        )
        self.delete_data_container_optimize = async_to_raw_response_wrapper(
            resource.delete_data_container_optimize
        )
        self.list_data_container_optimize_history = async_to_raw_response_wrapper(
            resource.list_data_container_optimize_history
        )
        self.retrieve_data_container_optimize_summary = async_to_raw_response_wrapper(
            resource.retrieve_data_container_optimize_summary
        )
        self.optimize_trigger_data_container = async_to_raw_response_wrapper(
            resource.optimize_trigger_data_container
        )

    @property
    def runs(self) -> AsyncIcebergOptimizeRunsWithRawResponse:
        """The runs API."""
        return AsyncIcebergOptimizeRunsWithRawResponse(self._resource.runs)


class IcebergOptimize(ApiBaseSync):
    """Iceberg optimize API."""

    @property
    def with_raw_response(self) -> IcebergOptimizeWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergOptimizeWithRawResponse(self)

    @functools.cached_property
    def runs(self) -> IcebergOptimizeRuns:
        """The runs API."""
        return IcebergOptimizeRuns(self._cfg, self._httpx_client)

    def retrieve_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeConfig:
        """`GET /api/v1/data-containers/{data_container_id}/optimize`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeConfig)

    def update_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        analyze_statistics_enabled: bool | None = None,
        compact_files_enabled: bool | None = None,
        compact_files_size_threshold: str | None | Unset = UNSET,
        exclude_patterns: list[str] | None = None,
        expire_snapshots_enabled: bool | None = None,
        expire_snapshots_retention: str | None | Unset = UNSET,
        include_patterns: list[str] | None = None,
        max_duration_minutes: int | None | Unset = UNSET,
        max_parallel_tables: int | None = None,
        remove_orphan_files_enabled: bool | None = None,
        remove_orphan_files_retention: str | None | Unset = UNSET,
        schedule: str | None = None,
        skip_unchanged: bool | None = None,
        suspend: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeConfig:
        """`PUT /api/v1/data-containers/{data_container_id}/optimize`.

        :param analyze_statistics_enabled: Collect table statistics with `ANALYZE` on every run. Off by default."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpsertOptimizeConfigRequest(
                        analyze_statistics_enabled=analyze_statistics_enabled,
                        compact_files_enabled=compact_files_enabled,
                        compact_files_size_threshold=compact_files_size_threshold,
                        exclude_patterns=exclude_patterns,
                        expire_snapshots_enabled=expire_snapshots_enabled,
                        expire_snapshots_retention=expire_snapshots_retention,
                        include_patterns=include_patterns,
                        max_duration_minutes=max_duration_minutes,
                        max_parallel_tables=max_parallel_tables,
                        remove_orphan_files_enabled=remove_orphan_files_enabled,
                        remove_orphan_files_retention=remove_orphan_files_retention,
                        schedule=schedule,
                        skip_unchanged=skip_unchanged,
                        suspend=suspend,
                    ),
                    UpsertOptimizeConfigRequest,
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
        return decode_response(response, IcebergOptimizeConfig)

    def delete_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/{data_container_id}/optimize`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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

    def list_data_container_optimize_history(
        self,
        data_container_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeListDataContainerOptimizeHistoryPage:
        """`GET /api/v1/data-containers/{data_container_id}/optimize/history`: the first page, iterate it for every item.

        :param page: Zero-based page index (default 0).
        :param limit: Page size, clamped to 1–200 (default 20)."""

        def fetch(page_param: int | None) -> IcebergOptimizeRunsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/data-containers/{data_container_id}/optimize/history",
                    path_params={
                        "data_container_id": encode_path_param(
                            "data_container_id", data_container_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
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
            return decode_response(response, IcebergOptimizeRunsPage)

        paging = PagePaging[IcebergOptimizeRunsPage, IcebergOptimizeRun](
            items=lambda body: body.data,
            first_page=0,
        )
        return IcebergOptimizeListDataContainerOptimizeHistoryPage._first(
            fetch, page, paging
        )

    def retrieve_data_container_optimize_summary(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeSummary:
        """Rolling outcome of this catalog's maintenance.

        Read from the runs the console recorded, not from the metrics store: the
        runner is a batch pod that is gone by the time anyone looks, so what it did
        is reported to us and kept rather than scraped."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize/summary",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeSummary)

    def optimize_trigger_data_container(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeRun:
        """`POST /api/v1/data-containers/{data_container_id}/optimize/trigger`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/{data_container_id}/optimize/trigger",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeRun)


class IcebergOptimizeWithRawResponse:
    """The methods of :class:`IcebergOptimize`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergOptimize) -> None:
        self._resource = resource
        self.retrieve_data_container_optimize = to_raw_response_wrapper(
            resource.retrieve_data_container_optimize
        )
        self.update_data_container_optimize = to_raw_response_wrapper(
            resource.update_data_container_optimize
        )
        self.delete_data_container_optimize = to_raw_response_wrapper(
            resource.delete_data_container_optimize
        )
        self.list_data_container_optimize_history = to_raw_response_wrapper(
            resource.list_data_container_optimize_history
        )
        self.retrieve_data_container_optimize_summary = to_raw_response_wrapper(
            resource.retrieve_data_container_optimize_summary
        )
        self.optimize_trigger_data_container = to_raw_response_wrapper(
            resource.optimize_trigger_data_container
        )

    @property
    def runs(self) -> IcebergOptimizeRunsWithRawResponse:
        """The runs API."""
        return IcebergOptimizeRunsWithRawResponse(self._resource.runs)
