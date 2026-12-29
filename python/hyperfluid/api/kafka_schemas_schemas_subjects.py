# this file is @generated
"""Kafka schemas schemas subjects API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CheckKafkaSchemaCompatibilityRequest,
    KafkaSchemaCompatibilityCheckResponse,
    KafkaSchemaCompatibilityLevel,
    KafkaSchemaCompatibilityLevelLiteral,
    KafkaSchemaCompatibilityResponse,
    KafkaSchemaReference,
    KafkaSchemaResponse,
    KafkaSchemaSubjectsResponse,
    KafkaSchemaType,
    KafkaSchemaTypeLiteral,
    KafkaSchemaVersionsResponse,
    RegisterKafkaSchemaRequest,
    RegisterKafkaSchemaResponse,
    SetKafkaSchemaCompatibilityRequest,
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
    from ..models import (
        KafkaSchemaReferenceParam,
    )


class AsyncKafkaSchemasSchemasSubjects(ApiBaseAsync):
    """Kafka schemas schemas subjects API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaSchemasSchemasSubjectsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaSchemasSchemasSubjectsWithRawResponse(self)

    async def list(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaSchemaSubjectsResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects",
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
        return decode_response(response, KafkaSchemaSubjectsResponse)

    async def update_compatibility(
        self,
        kafka_service_id: UUID,
        subject: str,
        *,
        level: KafkaSchemaCompatibilityLevel | KafkaSchemaCompatibilityLevelLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaSchemaCompatibilityResponse:
        """`PUT /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "subject": subject,
                },
                json_body=to_json_value(
                    SetKafkaSchemaCompatibilityRequest(
                        level=level,
                    ),
                    SetKafkaSchemaCompatibilityRequest,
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
        return decode_response(response, KafkaSchemaCompatibilityResponse)

    async def check_kafka_compatibility(
        self,
        kafka_service_id: UUID,
        subject: str,
        *,
        schema: str,
        schema_type: KafkaSchemaType | KafkaSchemaTypeLiteral,
        references: t.Sequence[KafkaSchemaReference | KafkaSchemaReferenceParam]
        | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaSchemaCompatibilityCheckResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "subject": subject,
                },
                json_body=to_json_value(
                    CheckKafkaSchemaCompatibilityRequest(
                        references=references,
                        schema=schema,
                        schema_type=schema_type,
                    ),
                    CheckKafkaSchemaCompatibilityRequest,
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
        return decode_response(response, KafkaSchemaCompatibilityCheckResponse)

    async def list_versions(
        self,
        kafka_service_id: UUID,
        subject: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaSchemaVersionsResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "subject": subject,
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
        return decode_response(response, KafkaSchemaVersionsResponse)

    async def create_version(
        self,
        kafka_service_id: UUID,
        subject: str,
        *,
        schema: str,
        schema_type: KafkaSchemaType | KafkaSchemaTypeLiteral,
        references: t.Sequence[KafkaSchemaReference | KafkaSchemaReferenceParam]
        | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegisterKafkaSchemaResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "subject": subject,
                },
                json_body=to_json_value(
                    RegisterKafkaSchemaRequest(
                        references=references,
                        schema=schema,
                        schema_type=schema_type,
                    ),
                    RegisterKafkaSchemaRequest,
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
        return decode_response(response, RegisterKafkaSchemaResponse)

    async def retrieve_version(
        self,
        kafka_service_id: UUID,
        subject: str,
        version: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaSchemaResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "subject": subject,
                    "version": version,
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
        return decode_response(response, KafkaSchemaResponse)


class AsyncKafkaSchemasSchemasSubjectsWithRawResponse:
    """The methods of :class:`AsyncKafkaSchemasSchemasSubjects`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaSchemasSchemasSubjects) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update_compatibility = async_to_raw_response_wrapper(
            resource.update_compatibility
        )
        self.check_kafka_compatibility = async_to_raw_response_wrapper(
            resource.check_kafka_compatibility
        )
        self.list_versions = async_to_raw_response_wrapper(resource.list_versions)
        self.create_version = async_to_raw_response_wrapper(resource.create_version)
        self.retrieve_version = async_to_raw_response_wrapper(resource.retrieve_version)


class KafkaSchemasSchemasSubjects(ApiBaseSync):
    """Kafka schemas schemas subjects API."""

    @property
    def with_raw_response(self) -> KafkaSchemasSchemasSubjectsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaSchemasSchemasSubjectsWithRawResponse(self)

    def list(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaSchemaSubjectsResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects",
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
        return decode_response(response, KafkaSchemaSubjectsResponse)

    def update_compatibility(
        self,
        kafka_service_id: UUID,
        subject: str,
        *,
        level: KafkaSchemaCompatibilityLevel | KafkaSchemaCompatibilityLevelLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaSchemaCompatibilityResponse:
        """`PUT /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "subject": subject,
                },
                json_body=to_json_value(
                    SetKafkaSchemaCompatibilityRequest(
                        level=level,
                    ),
                    SetKafkaSchemaCompatibilityRequest,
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
        return decode_response(response, KafkaSchemaCompatibilityResponse)

    def check_kafka_compatibility(
        self,
        kafka_service_id: UUID,
        subject: str,
        *,
        schema: str,
        schema_type: KafkaSchemaType | KafkaSchemaTypeLiteral,
        references: t.Sequence[KafkaSchemaReference | KafkaSchemaReferenceParam]
        | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaSchemaCompatibilityCheckResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "subject": subject,
                },
                json_body=to_json_value(
                    CheckKafkaSchemaCompatibilityRequest(
                        references=references,
                        schema=schema,
                        schema_type=schema_type,
                    ),
                    CheckKafkaSchemaCompatibilityRequest,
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
        return decode_response(response, KafkaSchemaCompatibilityCheckResponse)

    def list_versions(
        self,
        kafka_service_id: UUID,
        subject: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaSchemaVersionsResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "subject": subject,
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
        return decode_response(response, KafkaSchemaVersionsResponse)

    def create_version(
        self,
        kafka_service_id: UUID,
        subject: str,
        *,
        schema: str,
        schema_type: KafkaSchemaType | KafkaSchemaTypeLiteral,
        references: t.Sequence[KafkaSchemaReference | KafkaSchemaReferenceParam]
        | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegisterKafkaSchemaResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "subject": subject,
                },
                json_body=to_json_value(
                    RegisterKafkaSchemaRequest(
                        references=references,
                        schema=schema,
                        schema_type=schema_type,
                    ),
                    RegisterKafkaSchemaRequest,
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
        return decode_response(response, RegisterKafkaSchemaResponse)

    def retrieve_version(
        self,
        kafka_service_id: UUID,
        subject: str,
        version: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaSchemaResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "subject": subject,
                    "version": version,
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
        return decode_response(response, KafkaSchemaResponse)


class KafkaSchemasSchemasSubjectsWithRawResponse:
    """The methods of :class:`KafkaSchemasSchemasSubjects`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaSchemasSchemasSubjects) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.update_compatibility = to_raw_response_wrapper(
            resource.update_compatibility
        )
        self.check_kafka_compatibility = to_raw_response_wrapper(
            resource.check_kafka_compatibility
        )
        self.list_versions = to_raw_response_wrapper(resource.list_versions)
        self.create_version = to_raw_response_wrapper(resource.create_version)
        self.retrieve_version = to_raw_response_wrapper(resource.retrieve_version)
