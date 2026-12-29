# this file is @generated
"""Security policies inference rules API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    InferenceRulesView,
    SetInferenceRulesBody,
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


class AsyncSecurityPoliciesInferenceRules(ApiBaseAsync):
    """Security policies inference rules API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSecurityPoliciesInferenceRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSecurityPoliciesInferenceRulesWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InferenceRulesView:
        """The organization's inference routing rules: the value in force of each, where it comes from,
        whether the organization may set it, and the platform vocabulary a certification comes from."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/security-policies/inference-rules",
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
        return decode_response(response, InferenceRulesView)

    async def update(
        self,
        organization_id: UUID,
        *,
        client_tags: bool | None | Unset = UNSET,
        overflow_external: bool | None | Unset = UNSET,
        overflow_federation: bool | None | Unset = UNSET,
        required_certifications: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InferenceRulesView:
        """Set the organization's inference routing rules. Requires `organization:set_inference_rules`.

        Only the fields sent change; they are written in dependency order (overflow to the federation
        before overflow to external providers), and each change is recorded in the organization's
        audit log as `SecurityRuleChanged`. A value equal to the one in force is not written.
        Federation must be enabled on the installation; external overflow turns on only while
        federation overflow is on after the save; a certification comes from the platform vocabulary,
        and the certifications the platform requires of every organization stay.

        :param overflow_external: Can be turned on only while overflow to the federation is on after the save.
        :param required_certifications: The whole list. New names come from the platform vocabulary; the platform's own certifications stay."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/orgs/{organization_id}/security-policies/inference-rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetInferenceRulesBody(
                        client_tags=client_tags,
                        overflow_external=overflow_external,
                        overflow_federation=overflow_federation,
                        required_certifications=required_certifications,
                    ),
                    SetInferenceRulesBody,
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
        return decode_response(response, InferenceRulesView)


class AsyncSecurityPoliciesInferenceRulesWithRawResponse:
    """The methods of :class:`AsyncSecurityPoliciesInferenceRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSecurityPoliciesInferenceRules) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)


class SecurityPoliciesInferenceRules(ApiBaseSync):
    """Security policies inference rules API."""

    @property
    def with_raw_response(self) -> SecurityPoliciesInferenceRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SecurityPoliciesInferenceRulesWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InferenceRulesView:
        """The organization's inference routing rules: the value in force of each, where it comes from,
        whether the organization may set it, and the platform vocabulary a certification comes from."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/security-policies/inference-rules",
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
        return decode_response(response, InferenceRulesView)

    def update(
        self,
        organization_id: UUID,
        *,
        client_tags: bool | None | Unset = UNSET,
        overflow_external: bool | None | Unset = UNSET,
        overflow_federation: bool | None | Unset = UNSET,
        required_certifications: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InferenceRulesView:
        """Set the organization's inference routing rules. Requires `organization:set_inference_rules`.

        Only the fields sent change; they are written in dependency order (overflow to the federation
        before overflow to external providers), and each change is recorded in the organization's
        audit log as `SecurityRuleChanged`. A value equal to the one in force is not written.
        Federation must be enabled on the installation; external overflow turns on only while
        federation overflow is on after the save; a certification comes from the platform vocabulary,
        and the certifications the platform requires of every organization stay.

        :param overflow_external: Can be turned on only while overflow to the federation is on after the save.
        :param required_certifications: The whole list. New names come from the platform vocabulary; the platform's own certifications stay."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/orgs/{organization_id}/security-policies/inference-rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetInferenceRulesBody(
                        client_tags=client_tags,
                        overflow_external=overflow_external,
                        overflow_federation=overflow_federation,
                        required_certifications=required_certifications,
                    ),
                    SetInferenceRulesBody,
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
        return decode_response(response, InferenceRulesView)


class SecurityPoliciesInferenceRulesWithRawResponse:
    """The methods of :class:`SecurityPoliciesInferenceRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SecurityPoliciesInferenceRules) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
