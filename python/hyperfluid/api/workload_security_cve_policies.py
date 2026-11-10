# this file is @generated
"""Workload security cve policies API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CveEnforcement,
    OrgCvePolicyView,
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
    serialize_query_params,
)
from .workload_security_cve_policies_rules import (
    AsyncWorkloadSecurityCvePoliciesRules,
    AsyncWorkloadSecurityCvePoliciesRulesWithRawResponse,
    WorkloadSecurityCvePoliciesRules,
    WorkloadSecurityCvePoliciesRulesWithRawResponse,
)


class AsyncWorkloadSecurityCvePolicies(ApiBaseAsync):
    """Workload security cve policies API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncWorkloadSecurityCvePoliciesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncWorkloadSecurityCvePoliciesWithRawResponse(self)

    @functools.cached_property
    def rules(self) -> AsyncWorkloadSecurityCvePoliciesRules:
        """The rules API."""
        return AsyncWorkloadSecurityCvePoliciesRules(self._cfg, self._httpx_client)

    async def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgCvePolicyView:
        """The CVE policy rules that apply to the organization: the platform's
        (read-only) and its own."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/cve-policies",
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
        return decode_response(response, OrgCvePolicyView)

    async def list_enforcements(
        self,
        organization_id: UUID,
        *,
        include_released: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[CveEnforcement]:
        """The organization's CVE policy violations and what was done about them.

        :param include_released: Only violations still open (default true)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/cve-policies/enforcements",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "include_released": include_released,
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
        return decode_response(response, list[CveEnforcement])


class AsyncWorkloadSecurityCvePoliciesWithRawResponse:
    """The methods of :class:`AsyncWorkloadSecurityCvePolicies`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncWorkloadSecurityCvePolicies) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.list_enforcements = async_to_raw_response_wrapper(
            resource.list_enforcements
        )

    @property
    def rules(self) -> AsyncWorkloadSecurityCvePoliciesRulesWithRawResponse:
        """The rules API."""
        return AsyncWorkloadSecurityCvePoliciesRulesWithRawResponse(
            self._resource.rules
        )


class WorkloadSecurityCvePolicies(ApiBaseSync):
    """Workload security cve policies API."""

    @property
    def with_raw_response(self) -> WorkloadSecurityCvePoliciesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return WorkloadSecurityCvePoliciesWithRawResponse(self)

    @functools.cached_property
    def rules(self) -> WorkloadSecurityCvePoliciesRules:
        """The rules API."""
        return WorkloadSecurityCvePoliciesRules(self._cfg, self._httpx_client)

    def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgCvePolicyView:
        """The CVE policy rules that apply to the organization: the platform's
        (read-only) and its own."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/cve-policies",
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
        return decode_response(response, OrgCvePolicyView)

    def list_enforcements(
        self,
        organization_id: UUID,
        *,
        include_released: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[CveEnforcement]:
        """The organization's CVE policy violations and what was done about them.

        :param include_released: Only violations still open (default true)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/cve-policies/enforcements",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "include_released": include_released,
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
        return decode_response(response, list[CveEnforcement])


class WorkloadSecurityCvePoliciesWithRawResponse:
    """The methods of :class:`WorkloadSecurityCvePolicies`, returning an :class:`APIResponse`."""

    def __init__(self, resource: WorkloadSecurityCvePolicies) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.list_enforcements = to_raw_response_wrapper(resource.list_enforcements)

    @property
    def rules(self) -> WorkloadSecurityCvePoliciesRulesWithRawResponse:
        """The rules API."""
        return WorkloadSecurityCvePoliciesRulesWithRawResponse(self._resource.rules)
