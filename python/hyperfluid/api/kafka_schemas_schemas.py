# this file is @generated
"""Kafka schemas schemas API."""

from __future__ import annotations

import functools

from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)
from .kafka_schemas_schemas_subjects import (
    AsyncKafkaSchemasSchemasSubjects,
    AsyncKafkaSchemasSchemasSubjectsWithRawResponse,
    KafkaSchemasSchemasSubjects,
    KafkaSchemasSchemasSubjectsWithRawResponse,
)


class AsyncKafkaSchemasSchemas(ApiBaseAsync):
    """Kafka schemas schemas API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaSchemasSchemasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaSchemasSchemasWithRawResponse(self)

    @functools.cached_property
    def subjects(self) -> AsyncKafkaSchemasSchemasSubjects:
        """The subjects API."""
        return AsyncKafkaSchemasSchemasSubjects(self._cfg, self._httpx_client)


class AsyncKafkaSchemasSchemasWithRawResponse:
    """The methods of :class:`AsyncKafkaSchemasSchemas`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaSchemasSchemas) -> None:
        self._resource = resource

    @property
    def subjects(self) -> AsyncKafkaSchemasSchemasSubjectsWithRawResponse:
        """The subjects API."""
        return AsyncKafkaSchemasSchemasSubjectsWithRawResponse(self._resource.subjects)


class KafkaSchemasSchemas(ApiBaseSync):
    """Kafka schemas schemas API."""

    @property
    def with_raw_response(self) -> KafkaSchemasSchemasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaSchemasSchemasWithRawResponse(self)

    @functools.cached_property
    def subjects(self) -> KafkaSchemasSchemasSubjects:
        """The subjects API."""
        return KafkaSchemasSchemasSubjects(self._cfg, self._httpx_client)


class KafkaSchemasSchemasWithRawResponse:
    """The methods of :class:`KafkaSchemasSchemas`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaSchemasSchemas) -> None:
        self._resource = resource

    @property
    def subjects(self) -> KafkaSchemasSchemasSubjectsWithRawResponse:
        """The subjects API."""
        return KafkaSchemasSchemasSubjectsWithRawResponse(self._resource.subjects)
