# this file is @generated
"""Table classifications API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AiClassifyRequestBody,
    AiClassifyResponseBody,
    ClassificationStatsResponse,
    CreateTableClassificationBody,
    ListTableClassificationsResponse,
    SensitivityLevel,
    SensitivityLevelLiteral,
    TableClassificationResponse,
    UpdateTableClassificationBody,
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


class AsyncTableClassifications(ApiBaseAsync):
    """Table classifications API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncTableClassificationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncTableClassificationsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListTableClassificationsResponse:
        """List table classifications for an organization."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/table-classifications",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, ListTableClassificationsResponse)

    async def create(
        self,
        organization_id: UUID,
        *,
        data_dock_id: UUID,
        sensitivity: SensitivityLevel | SensitivityLevelLiteral,
        table_fqdn: str,
        compliance_tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TableClassificationResponse:
        """Create a new table classification.

        :param table_fqdn: Fully qualified table name: "catalog.schema.table" """
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/table-classifications",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateTableClassificationBody(
                        compliance_tags=compliance_tags,
                        data_dock_id=data_dock_id,
                        sensitivity=t.cast("SensitivityLevel", sensitivity),
                        table_fqdn=table_fqdn,
                    ),
                    CreateTableClassificationBody,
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
        return decode_response(response, TableClassificationResponse)

    async def ai_classify(
        self,
        organization_id: UUID,
        *,
        data_dock_id: UUID,
        table_fqdns: builtins.list[str],
        model_name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiClassifyResponseBody:
        """AI-assisted classification of tables.

        :param model_name: Optional model name (defaults to org's configured model)
        :param table_fqdns: List of fully qualified table names to classify"""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/table-classifications/ai-classify",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AiClassifyRequestBody(
                        data_dock_id=data_dock_id,
                        model_name=model_name,
                        table_fqdns=table_fqdns,
                    ),
                    AiClassifyRequestBody,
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
        return decode_response(response, AiClassifyResponseBody)

    async def list_stats(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ClassificationStatsResponse:
        """Get classification statistics for an organization."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/table-classifications/stats",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, ClassificationStatsResponse)

    async def delete(
        self,
        organization_id: UUID,
        classification_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a table classification."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/table-classifications/{classification_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "classification_id": encode_path_param(
                        "classification_id", classification_id, "simple", False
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

    async def update(
        self,
        organization_id: UUID,
        classification_id: UUID,
        *,
        compliance_tags: builtins.list[str] | None | Unset = UNSET,
        sensitivity: SensitivityLevel | SensitivityLevelLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TableClassificationResponse:
        """Update a table classification."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/table-classifications/{classification_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "classification_id": encode_path_param(
                        "classification_id", classification_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateTableClassificationBody(
                        compliance_tags=compliance_tags,
                        sensitivity=t.cast(
                            "SensitivityLevel | None | Unset", sensitivity
                        ),
                    ),
                    UpdateTableClassificationBody,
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
        return decode_response(response, TableClassificationResponse)


class AsyncTableClassificationsWithRawResponse:
    """The methods of :class:`AsyncTableClassifications`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncTableClassifications) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.ai_classify = async_to_raw_response_wrapper(resource.ai_classify)
        self.list_stats = async_to_raw_response_wrapper(resource.list_stats)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)


class TableClassifications(ApiBaseSync):
    """Table classifications API."""

    @property
    def with_raw_response(self) -> TableClassificationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return TableClassificationsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListTableClassificationsResponse:
        """List table classifications for an organization."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/table-classifications",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, ListTableClassificationsResponse)

    def create(
        self,
        organization_id: UUID,
        *,
        data_dock_id: UUID,
        sensitivity: SensitivityLevel | SensitivityLevelLiteral,
        table_fqdn: str,
        compliance_tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TableClassificationResponse:
        """Create a new table classification.

        :param table_fqdn: Fully qualified table name: "catalog.schema.table" """
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/table-classifications",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateTableClassificationBody(
                        compliance_tags=compliance_tags,
                        data_dock_id=data_dock_id,
                        sensitivity=t.cast("SensitivityLevel", sensitivity),
                        table_fqdn=table_fqdn,
                    ),
                    CreateTableClassificationBody,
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
        return decode_response(response, TableClassificationResponse)

    def ai_classify(
        self,
        organization_id: UUID,
        *,
        data_dock_id: UUID,
        table_fqdns: builtins.list[str],
        model_name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiClassifyResponseBody:
        """AI-assisted classification of tables.

        :param model_name: Optional model name (defaults to org's configured model)
        :param table_fqdns: List of fully qualified table names to classify"""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/table-classifications/ai-classify",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AiClassifyRequestBody(
                        data_dock_id=data_dock_id,
                        model_name=model_name,
                        table_fqdns=table_fqdns,
                    ),
                    AiClassifyRequestBody,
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
        return decode_response(response, AiClassifyResponseBody)

    def list_stats(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ClassificationStatsResponse:
        """Get classification statistics for an organization."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/table-classifications/stats",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, ClassificationStatsResponse)

    def delete(
        self,
        organization_id: UUID,
        classification_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a table classification."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/table-classifications/{classification_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "classification_id": encode_path_param(
                        "classification_id", classification_id, "simple", False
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

    def update(
        self,
        organization_id: UUID,
        classification_id: UUID,
        *,
        compliance_tags: builtins.list[str] | None | Unset = UNSET,
        sensitivity: SensitivityLevel | SensitivityLevelLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TableClassificationResponse:
        """Update a table classification."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/table-classifications/{classification_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "classification_id": encode_path_param(
                        "classification_id", classification_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateTableClassificationBody(
                        compliance_tags=compliance_tags,
                        sensitivity=t.cast(
                            "SensitivityLevel | None | Unset", sensitivity
                        ),
                    ),
                    UpdateTableClassificationBody,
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
        return decode_response(response, TableClassificationResponse)


class TableClassificationsWithRawResponse:
    """The methods of :class:`TableClassifications`, returning an :class:`APIResponse`."""

    def __init__(self, resource: TableClassifications) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.ai_classify = to_raw_response_wrapper(resource.ai_classify)
        self.list_stats = to_raw_response_wrapper(resource.list_stats)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
