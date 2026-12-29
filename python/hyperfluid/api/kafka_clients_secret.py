# this file is @generated
"""Kafka clients secret API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    KafkaHfClientSecretResponse,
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
)


class AsyncKafkaClientsSecret(ApiBaseAsync):
    """Kafka clients secret API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaClientsSecretWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaClientsSecretWithRawResponse(self)

    async def reveal(
        self,
        client_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfClientSecretResponse:
        """`POST /api/v1/kafka-clients/{client_id}/secret/reveal`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-clients/{client_id}/secret/reveal",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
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
        return decode_response(response, KafkaHfClientSecretResponse)

    async def rotate(
        self,
        client_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/kafka-clients/{client_id}/secret/rotate`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-clients/{client_id}/secret/rotate",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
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


class AsyncKafkaClientsSecretWithRawResponse:
    """The methods of :class:`AsyncKafkaClientsSecret`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaClientsSecret) -> None:
        self.reveal = async_to_raw_response_wrapper(resource.reveal)
        self.rotate = async_to_raw_response_wrapper(resource.rotate)


class KafkaClientsSecret(ApiBaseSync):
    """Kafka clients secret API."""

    @property
    def with_raw_response(self) -> KafkaClientsSecretWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaClientsSecretWithRawResponse(self)

    def reveal(
        self,
        client_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfClientSecretResponse:
        """`POST /api/v1/kafka-clients/{client_id}/secret/reveal`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-clients/{client_id}/secret/reveal",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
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
        return decode_response(response, KafkaHfClientSecretResponse)

    def rotate(
        self,
        client_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/kafka-clients/{client_id}/secret/rotate`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-clients/{client_id}/secret/rotate",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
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


class KafkaClientsSecretWithRawResponse:
    """The methods of :class:`KafkaClientsSecret`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaClientsSecret) -> None:
        self.reveal = to_raw_response_wrapper(resource.reveal)
        self.rotate = to_raw_response_wrapper(resource.rotate)
