# this file is @generated
"""Super internet exposure handlers API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DataDockInternetExposureResponse,
    UpdateDataDockInternetExposureRequestBody,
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


class AsyncSuperInternetExposureHandlers(ApiBaseAsync):
    """Super internet exposure handlers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSuperInternetExposureHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSuperInternetExposureHandlersWithRawResponse(self)

    async def retrieve_data_dock_internet_exposure(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockInternetExposureResponse:
        """`GET /api/v1/data-docks/{data_dock_id}/internet-exposure`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/internet-exposure",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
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
        return decode_response(response, DataDockInternetExposureResponse)

    async def update_data_dock_internet_exposure(
        self,
        data_dock_id: UUID,
        *,
        expose_to_internet: bool,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/data-docks/{data_dock_id}/internet-exposure`.

        :param expose_to_internet: `false` prunes the public Trino Ingress: the URL the console and `hfctl data-docks connect` hand out is cleared on the operator's next reconcile, and native clients (JDBC, DBeaver, the Trino CLI) can no longer reach the coordinator from outside the cluster — Bifrost and every in-cluster consumer are unaffected, they use the Service address. `true` restores it."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-docks/{data_dock_id}/internet-exposure",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateDataDockInternetExposureRequestBody(
                        expose_to_internet=expose_to_internet,
                    ),
                    UpdateDataDockInternetExposureRequestBody,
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


class AsyncSuperInternetExposureHandlersWithRawResponse:
    """The methods of :class:`AsyncSuperInternetExposureHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSuperInternetExposureHandlers) -> None:
        self.retrieve_data_dock_internet_exposure = async_to_raw_response_wrapper(
            resource.retrieve_data_dock_internet_exposure
        )
        self.update_data_dock_internet_exposure = async_to_raw_response_wrapper(
            resource.update_data_dock_internet_exposure
        )


class SuperInternetExposureHandlers(ApiBaseSync):
    """Super internet exposure handlers API."""

    @property
    def with_raw_response(self) -> SuperInternetExposureHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SuperInternetExposureHandlersWithRawResponse(self)

    def retrieve_data_dock_internet_exposure(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockInternetExposureResponse:
        """`GET /api/v1/data-docks/{data_dock_id}/internet-exposure`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/internet-exposure",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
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
        return decode_response(response, DataDockInternetExposureResponse)

    def update_data_dock_internet_exposure(
        self,
        data_dock_id: UUID,
        *,
        expose_to_internet: bool,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/data-docks/{data_dock_id}/internet-exposure`.

        :param expose_to_internet: `false` prunes the public Trino Ingress: the URL the console and `hfctl data-docks connect` hand out is cleared on the operator's next reconcile, and native clients (JDBC, DBeaver, the Trino CLI) can no longer reach the coordinator from outside the cluster — Bifrost and every in-cluster consumer are unaffected, they use the Service address. `true` restores it."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-docks/{data_dock_id}/internet-exposure",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateDataDockInternetExposureRequestBody(
                        expose_to_internet=expose_to_internet,
                    ),
                    UpdateDataDockInternetExposureRequestBody,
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


class SuperInternetExposureHandlersWithRawResponse:
    """The methods of :class:`SuperInternetExposureHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SuperInternetExposureHandlers) -> None:
        self.retrieve_data_dock_internet_exposure = to_raw_response_wrapper(
            resource.retrieve_data_dock_internet_exposure
        )
        self.update_data_dock_internet_exposure = to_raw_response_wrapper(
            resource.update_data_dock_internet_exposure
        )
