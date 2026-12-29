# this file is @generated
"""Alert rule templates API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AlertRuleDto,
    AlertRuleTemplatesResponse,
    InstantiateAlertRuleTemplateBody,
    ResourceKind,
    ResourceKindLiteral,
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

if t.TYPE_CHECKING:
    pass


class AsyncAlertRuleTemplates(ApiBaseAsync):
    """Alert rule templates API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAlertRuleTemplatesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAlertRuleTemplatesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        resource_kind: ResourceKind | ResourceKindLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AlertRuleTemplatesResponse:
        """`GET /api/v1/organizations/{organization_id}/alert-rule-templates`.

        :param resource_kind: Only the templates of this resource kind."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alert-rule-templates",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "resource_kind": resource_kind,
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
        return decode_response(response, AlertRuleTemplatesResponse)

    async def instantiate(
        self,
        organization_id: UUID,
        template_id: str,
        *,
        resource_ref: str,
        channel_ids: builtins.list[UUID] | None = None,
        critical_value: float | None | Unset = UNSET,
        for_seconds: int | None | Unset = UNSET,
        resource_name: str | None | Unset = UNSET,
        warning_value: float | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AlertRuleDto:
        """`POST /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate`.

        :param channel_ids: Channels of the organization to deliver to. Empty or omitted: the organization's default routing.
        :param for_seconds: The template's own duration when omitted.
        :param resource_name: Display name of the resource on the alert. The id when omitted.
        :param resource_ref: The id of the watched resource: the Kafka service, stream connector, Flink deployment or database the template's kind names.
        :param warning_value: Omit both tiers for the template's defaults. Setting one sets exactly the tiers given."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "template_id": template_id,
                },
                json_body=to_json_value(
                    InstantiateAlertRuleTemplateBody(
                        channel_ids=channel_ids,
                        critical_value=critical_value,
                        for_seconds=for_seconds,
                        resource_name=resource_name,
                        resource_ref=resource_ref,
                        warning_value=warning_value,
                    ),
                    InstantiateAlertRuleTemplateBody,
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
        return decode_response(response, AlertRuleDto)


class AsyncAlertRuleTemplatesWithRawResponse:
    """The methods of :class:`AsyncAlertRuleTemplates`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAlertRuleTemplates) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.instantiate = async_to_raw_response_wrapper(resource.instantiate)


class AlertRuleTemplates(ApiBaseSync):
    """Alert rule templates API."""

    @property
    def with_raw_response(self) -> AlertRuleTemplatesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AlertRuleTemplatesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        resource_kind: ResourceKind | ResourceKindLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AlertRuleTemplatesResponse:
        """`GET /api/v1/organizations/{organization_id}/alert-rule-templates`.

        :param resource_kind: Only the templates of this resource kind."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alert-rule-templates",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "resource_kind": resource_kind,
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
        return decode_response(response, AlertRuleTemplatesResponse)

    def instantiate(
        self,
        organization_id: UUID,
        template_id: str,
        *,
        resource_ref: str,
        channel_ids: builtins.list[UUID] | None = None,
        critical_value: float | None | Unset = UNSET,
        for_seconds: int | None | Unset = UNSET,
        resource_name: str | None | Unset = UNSET,
        warning_value: float | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AlertRuleDto:
        """`POST /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate`.

        :param channel_ids: Channels of the organization to deliver to. Empty or omitted: the organization's default routing.
        :param for_seconds: The template's own duration when omitted.
        :param resource_name: Display name of the resource on the alert. The id when omitted.
        :param resource_ref: The id of the watched resource: the Kafka service, stream connector, Flink deployment or database the template's kind names.
        :param warning_value: Omit both tiers for the template's defaults. Setting one sets exactly the tiers given."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "template_id": template_id,
                },
                json_body=to_json_value(
                    InstantiateAlertRuleTemplateBody(
                        channel_ids=channel_ids,
                        critical_value=critical_value,
                        for_seconds=for_seconds,
                        resource_name=resource_name,
                        resource_ref=resource_ref,
                        warning_value=warning_value,
                    ),
                    InstantiateAlertRuleTemplateBody,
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
        return decode_response(response, AlertRuleDto)


class AlertRuleTemplatesWithRawResponse:
    """The methods of :class:`AlertRuleTemplates`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AlertRuleTemplates) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.instantiate = to_raw_response_wrapper(resource.instantiate)
