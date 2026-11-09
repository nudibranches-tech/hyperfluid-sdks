# this file is @generated
"""Open data API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateConnectorIngestRequest,
    ListConnectorsResponse,
    OpenDataCatalogResponse,
    PipelineMetadata,
    PipelineResponseData,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)

if t.TYPE_CHECKING:
    from ..models import (
        PipelineMetadataParam,
    )


class AsyncOpenData(ApiBaseAsync):
    """Open data API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOpenDataWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOpenDataWithRawResponse(self)

    async def retrieve_catalog(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OpenDataCatalogResponse:
        """Returns the open data catalog. No auth required — this endpoint only returns
        static public dataset metadata (names, descriptions, column schemas, public URLs).
        Same pattern as `handle_get_console_config`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/open-data/catalog",
                security=[],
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
        return decode_response(response, OpenDataCatalogResponse)

    async def list_connectors(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListConnectorsResponse:
        """Returns all registered opendata connectors with their params JSON Schema.
        No auth required — this is static public metadata."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/opendata/connectors",
                security=[],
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
        return decode_response(response, ListConnectorsResponse)

    async def create_ingestion(
        self,
        *,
        connector_slug: str,
        data_container_id: UUID,
        params: dict[str, t.Any],
        pipeline: PipelineMetadata | PipelineMetadataParam,
        schema_name: str,
        table_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelineResponseData:
        """Triggers an opendata connector ingestion by creating a Pipeline CRD.
        The connector identified by `connector_slug` fetches data and writes a
        Parquet object to the per-org Ceph RGW bucket resolved from
        `data_container_id`.  Requires org-editor role on the pipeline's org.

        :param connector_slug: Connector slug, e.g. `"world_bank"` or `"overture_places"`.
        :param data_container_id: Destination Iceberg data container UUID; its Trino catalog receives the table the connector data is loaded into.
        :param params: Connector-specific parameters as a JSON object. The shape is described by the connector's `params_schema` field from the `/api/v1/opendata/connectors` endpoint.
        :param schema_name: Trino schema name for the destination table.
        :param table_name: Trino table name to create (full-refresh each run)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/opendata/ingestions",
                json_body=to_json_value(
                    CreateConnectorIngestRequest(
                        connector_slug=connector_slug,
                        data_container_id=data_container_id,
                        params=params,
                        pipeline=pipeline,
                        schema_name=schema_name,
                        table_name=table_name,
                    ),
                    CreateConnectorIngestRequest,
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
        return decode_response(response, PipelineResponseData)


class AsyncOpenDataWithRawResponse:
    """The methods of :class:`AsyncOpenData`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOpenData) -> None:
        self.retrieve_catalog = async_to_raw_response_wrapper(resource.retrieve_catalog)
        self.list_connectors = async_to_raw_response_wrapper(resource.list_connectors)
        self.create_ingestion = async_to_raw_response_wrapper(resource.create_ingestion)


class OpenData(ApiBaseSync):
    """Open data API."""

    @property
    def with_raw_response(self) -> OpenDataWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OpenDataWithRawResponse(self)

    def retrieve_catalog(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OpenDataCatalogResponse:
        """Returns the open data catalog. No auth required — this endpoint only returns
        static public dataset metadata (names, descriptions, column schemas, public URLs).
        Same pattern as `handle_get_console_config`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/open-data/catalog",
                security=[],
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
        return decode_response(response, OpenDataCatalogResponse)

    def list_connectors(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListConnectorsResponse:
        """Returns all registered opendata connectors with their params JSON Schema.
        No auth required — this is static public metadata."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/opendata/connectors",
                security=[],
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
        return decode_response(response, ListConnectorsResponse)

    def create_ingestion(
        self,
        *,
        connector_slug: str,
        data_container_id: UUID,
        params: dict[str, t.Any],
        pipeline: PipelineMetadata | PipelineMetadataParam,
        schema_name: str,
        table_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelineResponseData:
        """Triggers an opendata connector ingestion by creating a Pipeline CRD.
        The connector identified by `connector_slug` fetches data and writes a
        Parquet object to the per-org Ceph RGW bucket resolved from
        `data_container_id`.  Requires org-editor role on the pipeline's org.

        :param connector_slug: Connector slug, e.g. `"world_bank"` or `"overture_places"`.
        :param data_container_id: Destination Iceberg data container UUID; its Trino catalog receives the table the connector data is loaded into.
        :param params: Connector-specific parameters as a JSON object. The shape is described by the connector's `params_schema` field from the `/api/v1/opendata/connectors` endpoint.
        :param schema_name: Trino schema name for the destination table.
        :param table_name: Trino table name to create (full-refresh each run)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/opendata/ingestions",
                json_body=to_json_value(
                    CreateConnectorIngestRequest(
                        connector_slug=connector_slug,
                        data_container_id=data_container_id,
                        params=params,
                        pipeline=pipeline,
                        schema_name=schema_name,
                        table_name=table_name,
                    ),
                    CreateConnectorIngestRequest,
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
        return decode_response(response, PipelineResponseData)


class OpenDataWithRawResponse:
    """The methods of :class:`OpenData`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OpenData) -> None:
        self.retrieve_catalog = to_raw_response_wrapper(resource.retrieve_catalog)
        self.list_connectors = to_raw_response_wrapper(resource.list_connectors)
        self.create_ingestion = to_raw_response_wrapper(resource.create_ingestion)
