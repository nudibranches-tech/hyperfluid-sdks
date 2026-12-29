# this file is @generated
"""Kafka services rebalance API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ApproveKafkaRebalanceRequest,
    KafkaRebalanceResponse,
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


class AsyncKafkaServicesRebalance(ApiBaseAsync):
    """Kafka services rebalance API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaServicesRebalanceWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaServicesRebalanceWithRawResponse(self)

    async def retrieve(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaRebalanceResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/rebalance`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/rebalance",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaRebalanceResponse)

    async def create(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaRebalanceResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/rebalance`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/rebalance",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaRebalanceResponse)

    async def approve(
        self,
        kafka_service_id: UUID,
        *,
        request_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaRebalanceResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve`.

        :param request_id: The id the request answered with."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/rebalance/approve",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ApproveKafkaRebalanceRequest(
                        request_id=request_id,
                    ),
                    ApproveKafkaRebalanceRequest,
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
        return decode_response(response, KafkaRebalanceResponse)


class AsyncKafkaServicesRebalanceWithRawResponse:
    """The methods of :class:`AsyncKafkaServicesRebalance`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaServicesRebalance) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.approve = async_to_raw_response_wrapper(resource.approve)


class KafkaServicesRebalance(ApiBaseSync):
    """Kafka services rebalance API."""

    @property
    def with_raw_response(self) -> KafkaServicesRebalanceWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaServicesRebalanceWithRawResponse(self)

    def retrieve(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaRebalanceResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/rebalance`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/rebalance",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaRebalanceResponse)

    def create(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaRebalanceResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/rebalance`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/rebalance",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaRebalanceResponse)

    def approve(
        self,
        kafka_service_id: UUID,
        *,
        request_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaRebalanceResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve`.

        :param request_id: The id the request answered with."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/rebalance/approve",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ApproveKafkaRebalanceRequest(
                        request_id=request_id,
                    ),
                    ApproveKafkaRebalanceRequest,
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
        return decode_response(response, KafkaRebalanceResponse)


class KafkaServicesRebalanceWithRawResponse:
    """The methods of :class:`KafkaServicesRebalance`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaServicesRebalance) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.create = to_raw_response_wrapper(resource.create)
        self.approve = to_raw_response_wrapper(resource.approve)
