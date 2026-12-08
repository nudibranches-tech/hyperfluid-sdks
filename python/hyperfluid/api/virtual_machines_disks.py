# this file is @generated
"""Virtual machines disks API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AttachVirtualMachineDiskRequestBody,
    DiskApplyMode,
    DiskApplyModeLiteral,
    VirtualMachineResponse,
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


class AsyncVirtualMachinesDisks(ApiBaseAsync):
    """Virtual machines disks API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncVirtualMachinesDisksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncVirtualMachinesDisksWithRawResponse(self)

    async def attach(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        serial: str,
        volume_name: str,
        apply: DiskApplyMode | DiskApplyModeLiteral | None | Unset = UNSET,
        reason: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineResponse:
        """`POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks`.

        :param reason: Why the disk of a desktop that is not yours is changed (1 to 500 characters). Required when the virtual machine is a desktop and the caller is not its owner, where the change is break-glass (ADR-0078, C-BG-1) and is audited with it; ignored otherwise.
        :param serial: What the guest finds the disk by, `/dev/disk/by-id/virtio-<serial>`: 1 to 20 characters of letters, digits, `_`, `.`, `+` and `-`, unique on the virtual machine. It belongs to the attachment, not to the volume.
        :param volume_name: Name of a volume of the virtual machine's environment."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AttachVirtualMachineDiskRequestBody(
                        apply=apply,
                        reason=reason,
                        serial=serial,
                        volume_name=volume_name,
                    ),
                    AttachVirtualMachineDiskRequestBody,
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
        return decode_response(response, VirtualMachineResponse)

    async def detach(
        self,
        organization_id: UUID,
        instance_id: UUID,
        volume_name: str,
        *,
        reason: str | None = None,
        apply: DiskApplyMode | DiskApplyModeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineResponse:
        """`DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}`.

        :param reason: Why the disk of a desktop that is not yours is detached (1 to 500 characters). Required when the virtual machine is a desktop and the caller is not its owner, where the change is break-glass (ADR-0078, C-BG-1) and is audited with it; ignored otherwise.
        :param apply: `restart` (absent) stages the detach until the next restart; `now` detaches it from a running guest at once and applies every other pending data-disk change with it."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "volume_name": volume_name,
                },
                query_params=serialize_query_params(
                    {
                        "reason": reason,
                        "apply": apply,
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
        return decode_response(response, VirtualMachineResponse)


class AsyncVirtualMachinesDisksWithRawResponse:
    """The methods of :class:`AsyncVirtualMachinesDisks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVirtualMachinesDisks) -> None:
        self.attach = async_to_raw_response_wrapper(resource.attach)
        self.detach = async_to_raw_response_wrapper(resource.detach)


class VirtualMachinesDisks(ApiBaseSync):
    """Virtual machines disks API."""

    @property
    def with_raw_response(self) -> VirtualMachinesDisksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return VirtualMachinesDisksWithRawResponse(self)

    def attach(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        serial: str,
        volume_name: str,
        apply: DiskApplyMode | DiskApplyModeLiteral | None | Unset = UNSET,
        reason: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineResponse:
        """`POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks`.

        :param reason: Why the disk of a desktop that is not yours is changed (1 to 500 characters). Required when the virtual machine is a desktop and the caller is not its owner, where the change is break-glass (ADR-0078, C-BG-1) and is audited with it; ignored otherwise.
        :param serial: What the guest finds the disk by, `/dev/disk/by-id/virtio-<serial>`: 1 to 20 characters of letters, digits, `_`, `.`, `+` and `-`, unique on the virtual machine. It belongs to the attachment, not to the volume.
        :param volume_name: Name of a volume of the virtual machine's environment."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AttachVirtualMachineDiskRequestBody(
                        apply=apply,
                        reason=reason,
                        serial=serial,
                        volume_name=volume_name,
                    ),
                    AttachVirtualMachineDiskRequestBody,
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
        return decode_response(response, VirtualMachineResponse)

    def detach(
        self,
        organization_id: UUID,
        instance_id: UUID,
        volume_name: str,
        *,
        reason: str | None = None,
        apply: DiskApplyMode | DiskApplyModeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineResponse:
        """`DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}`.

        :param reason: Why the disk of a desktop that is not yours is detached (1 to 500 characters). Required when the virtual machine is a desktop and the caller is not its owner, where the change is break-glass (ADR-0078, C-BG-1) and is audited with it; ignored otherwise.
        :param apply: `restart` (absent) stages the detach until the next restart; `now` detaches it from a running guest at once and applies every other pending data-disk change with it."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "volume_name": volume_name,
                },
                query_params=serialize_query_params(
                    {
                        "reason": reason,
                        "apply": apply,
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
        return decode_response(response, VirtualMachineResponse)


class VirtualMachinesDisksWithRawResponse:
    """The methods of :class:`VirtualMachinesDisks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: VirtualMachinesDisks) -> None:
        self.attach = to_raw_response_wrapper(resource.attach)
        self.detach = to_raw_response_wrapper(resource.detach)
