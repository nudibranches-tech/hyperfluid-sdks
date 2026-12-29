# this file is @generated
"""Virtual machines API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateVirtualMachineCrdRequestBody,
    CreateVirtualMachineDesktopBody,
    PatchVirtualMachineCrdRequestBody,
    PlacementEditDto,
    ReleaseRootDiskRequestBody,
    ReleaseRootDiskResponse,
    RestartVirtualMachineResponse,
    SortDir,
    SortDirLiteral,
    TagOptions,
    VirtualMachineBootDiskPatch,
    VirtualMachineImageCatalog,
    VirtualMachineMediaDto,
    VirtualMachinePortDto,
    VirtualMachineResourcesPatch,
    VirtualMachineResponse,
    VirtualMachineSort,
    VirtualMachineSortLiteral,
    VirtualMachinesPage,
    VolumeBackupInput,
    WorkloadEgress,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncVirtualMachinesListPage,
    VirtualMachinesListPage,
)
from ._pagination import (
    AsyncPaginator,
    PagePaging,
)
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
from .virtual_machines_disks import (
    AsyncVirtualMachinesDisks,
    AsyncVirtualMachinesDisksWithRawResponse,
    VirtualMachinesDisks,
    VirtualMachinesDisksWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        CreateVirtualMachineDesktopBodyParam,
        PlacementEditDtoParam,
        VirtualMachineBootDiskPatchParam,
        VirtualMachineMediaDtoParam,
        VirtualMachinePortDtoParam,
        VirtualMachineResourcesPatchParam,
        VolumeBackupInputParam,
        WorkloadEgressParam,
    )


class AsyncVirtualMachines(ApiBaseAsync):
    """Virtual machines API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncVirtualMachinesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncVirtualMachinesWithRawResponse(self)

    @functools.cached_property
    def disks(self) -> AsyncVirtualMachinesDisks:
        """The disks API."""
        return AsyncVirtualMachinesDisks(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        sort: VirtualMachineSort | VirtualMachineSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[VirtualMachineResponse, AsyncVirtualMachinesListPage]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines`: the first page, iterate it for every item.

        :param page: Zero-based page index. Absent or omitted defaults to the first page.
        :param limit: Page size, clamped to `[1, 200]`. Absent defaults to 50.
        :param search: Case-insensitive substring match on the virtual machine name. Absent matches every name.
        :param sort: Column to order by. Absent keeps the default, newest machine first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`.
        :param tags: Keep only the rows carrying at least one of these tags. Repeat the parameter for several (`?tags=a&tags=b`). Absent, or only empty values: no tag filter."""

        async def fetch(page_param: int | None) -> VirtualMachinesPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "harbor_id": encode_path_param(
                            "harbor_id", harbor_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
                            "sort": sort,
                            "dir": dir,
                            "tags": tags,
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
            return decode_response(response, VirtualMachinesPage)

        paging = PagePaging[VirtualMachinesPage, VirtualMachineResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncVirtualMachinesListPage._first(fetch, page, paging)
        )

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        cpu: str,
        disk: str,
        image_key: str,
        image_source_ref: str,
        memory: str,
        name: str,
        description: str | None | Unset = UNSET,
        desktop: CreateVirtualMachineDesktopBody
        | CreateVirtualMachineDesktopBodyParam
        | None
        | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        network_ports: t.Sequence[VirtualMachinePortDto | VirtualMachinePortDtoParam]
        | None
        | Unset = UNSET,
        placement_group: str | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
        root_disk_volume_backend: str | None | Unset = UNSET,
        running: bool | None = None,
        tags: builtins.list[str] | None = None,
        user_data_secret_name: str | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd`.

        :param cpu: Number of vCPUs, e.g. "2".
        :param description: Optional description.
        :param disk: Root disk size, e.g. "40Gi".
        :param image_key: Object key of an enabled image of that source, from the image catalog.
        :param image_source_ref: Name of the platform image source, from the image catalog.
        :param memory: Guest memory, e.g. "4Gi".
        :param name: VM name, a DNS label of at most 60 characters. With a `vm-` prefix, it is also the name the VM is reached by inside its environment.
        :param network_ports: The ports the guest serves. Only declared ports are reachable from the rest of the environment, and the VM gets a stable address (`vm-<name>`). Absent or empty declares none: the VM is closed to its environment until ports are declared.
        :param placement_group: The placement group to run in, `shared-pool` included. Absent takes the defaults, resolved by the platform when the VM is created and never written into the VM. A group that does not exist or that the organization may not use is refused with 422 `PLACEMENT_GROUP_NOT_USABLE`; a root disk that could only land on storage not serving the group with 422 `STORAGE_NOT_SERVING`.
        :param port_forward: Turn port forwarding on for this VM. Absent writes nothing into the spec, which reads as off. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
        :param root_disk_volume_backend: The volume backend of the root disk. Absent lets the platform choose (the environment, organization or platform default, else the cluster's default storage class). Fixed at creation.
        :param running: Whether the VM should be running after creation.
        :param tags: User-defined tags.
        :param user_data_secret_name: Name of a secret-manager entry holding cloud-init user-data. Consumed once at first boot, so it cannot be changed afterwards."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateVirtualMachineCrdRequestBody(
                        cpu=cpu,
                        description=description,
                        desktop=desktop,
                        disk=disk,
                        egress=egress,
                        image_key=image_key,
                        image_source_ref=image_source_ref,
                        memory=memory,
                        name=name,
                        network_ports=network_ports,
                        placement_group=placement_group,
                        port_forward=port_forward,
                        root_disk_volume_backend=root_disk_volume_backend,
                        running=running,
                        tags=tags,
                        user_data_secret_name=user_data_secret_name,
                        volume_backup=volume_backup,
                    ),
                    CreateVirtualMachineCrdRequestBody,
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

    async def retrieve_image_catalog(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineImageCatalog:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, VirtualMachineImageCatalog)

    async def list_tags(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagOptions:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, TagOptions)

    async def retrieve(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineResponse:
        """`GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, VirtualMachineResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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

    async def update_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        boot_disk: VirtualMachineBootDiskPatch
        | VirtualMachineBootDiskPatchParam
        | None
        | Unset = UNSET,
        boot_order: builtins.list[str] | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        media: t.Sequence[VirtualMachineMediaDto | VirtualMachineMediaDtoParam]
        | None
        | Unset = UNSET,
        network_ports: t.Sequence[VirtualMachinePortDto | VirtualMachinePortDtoParam]
        | None
        | Unset = UNSET,
        placement: PlacementEditDto | PlacementEditDtoParam | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
        remove_install_media: bool | None | Unset = UNSET,
        resources: VirtualMachineResourcesPatch
        | VirtualMachineResourcesPatchParam
        | None
        | Unset = UNSET,
        running: bool | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd`.

        :param boot_order: The boot order, replacing the spec's: `rootDisk`, `bootDisk`, `installer` or `media:<name>`, at most 5, distinct. It sets the boot precedence: boot-layout devices it leaves out still boot after it, in the built-in order. Staged. `[]` returns to the built-in order; absent leaves it untouched.
        :param description: Optional description.
        :param media: The ISO images attached as CD-ROMs (at most 2), replacing the spec's. Staged: applied at the next restart or start, each imported as soon as it is staged. `[]` removes them all; absent leaves them untouched. Images come from the media catalogue (`GET …/virtual-machines/{instance_id}/media-catalog`).
        :param network_ports: The ports the guest serves, replacing the declared ones. Only declared ports are reachable from the rest of the environment. Absent leaves the declaration untouched; an empty list closes every port. Takes effect within seconds, without a restart.
        :param port_forward: Turn port forwarding on (`true`) or off (`false`) for this VM. Absent leaves it untouched. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
        :param remove_install_media: Set to `true` to detach the installation media of a VM installed from an installer image. Takes effect at the next restart.
        :param running: Set to `true` to start the VM, `false` to stop it.
        :param tags: User-defined tags."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchVirtualMachineCrdRequestBody(
                        boot_disk=boot_disk,
                        boot_order=boot_order,
                        description=description,
                        egress=egress,
                        media=media,
                        network_ports=network_ports,
                        placement=placement,
                        port_forward=port_forward,
                        remove_install_media=remove_install_media,
                        resources=resources,
                        running=running,
                        tags=tags,
                        volume_backup=volume_backup,
                    ),
                    PatchVirtualMachineCrdRequestBody,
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

    async def retrieve_media_catalog(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineImageCatalog:
        """`GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, VirtualMachineImageCatalog)

    async def delete_pending_changes(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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

    async def restart(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RestartVirtualMachineResponse:
        """`POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, RestartVirtualMachineResponse)

    async def root_disk_release(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        volume_name: str,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ReleaseRootDiskResponse:
        """`POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release`.

        :param description: Optional description of the volume, at most 500 characters.
        :param volume_name: Name of the volume the root disk becomes: a lowercase DNS-1123 label of 1 to 57 characters, unique in the environment, not starting with `vm-` or `hfvol-`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ReleaseRootDiskRequestBody(
                        description=description,
                        volume_name=volume_name,
                    ),
                    ReleaseRootDiskRequestBody,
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
        return decode_response(response, ReleaseRootDiskResponse)


class AsyncVirtualMachinesWithRawResponse:
    """The methods of :class:`AsyncVirtualMachines`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVirtualMachines) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.retrieve_image_catalog = async_to_raw_response_wrapper(
            resource.retrieve_image_catalog
        )
        self.list_tags = async_to_raw_response_wrapper(resource.list_tags)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)
        self.retrieve_media_catalog = async_to_raw_response_wrapper(
            resource.retrieve_media_catalog
        )
        self.delete_pending_changes = async_to_raw_response_wrapper(
            resource.delete_pending_changes
        )
        self.restart = async_to_raw_response_wrapper(resource.restart)
        self.root_disk_release = async_to_raw_response_wrapper(
            resource.root_disk_release
        )

    @property
    def disks(self) -> AsyncVirtualMachinesDisksWithRawResponse:
        """The disks API."""
        return AsyncVirtualMachinesDisksWithRawResponse(self._resource.disks)


class VirtualMachines(ApiBaseSync):
    """Virtual machines API."""

    @property
    def with_raw_response(self) -> VirtualMachinesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return VirtualMachinesWithRawResponse(self)

    @functools.cached_property
    def disks(self) -> VirtualMachinesDisks:
        """The disks API."""
        return VirtualMachinesDisks(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        sort: VirtualMachineSort | VirtualMachineSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachinesListPage:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines`: the first page, iterate it for every item.

        :param page: Zero-based page index. Absent or omitted defaults to the first page.
        :param limit: Page size, clamped to `[1, 200]`. Absent defaults to 50.
        :param search: Case-insensitive substring match on the virtual machine name. Absent matches every name.
        :param sort: Column to order by. Absent keeps the default, newest machine first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`.
        :param tags: Keep only the rows carrying at least one of these tags. Repeat the parameter for several (`?tags=a&tags=b`). Absent, or only empty values: no tag filter."""

        def fetch(page_param: int | None) -> VirtualMachinesPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "harbor_id": encode_path_param(
                            "harbor_id", harbor_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
                            "sort": sort,
                            "dir": dir,
                            "tags": tags,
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
            return decode_response(response, VirtualMachinesPage)

        paging = PagePaging[VirtualMachinesPage, VirtualMachineResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return VirtualMachinesListPage._first(fetch, page, paging)

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        cpu: str,
        disk: str,
        image_key: str,
        image_source_ref: str,
        memory: str,
        name: str,
        description: str | None | Unset = UNSET,
        desktop: CreateVirtualMachineDesktopBody
        | CreateVirtualMachineDesktopBodyParam
        | None
        | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        network_ports: t.Sequence[VirtualMachinePortDto | VirtualMachinePortDtoParam]
        | None
        | Unset = UNSET,
        placement_group: str | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
        root_disk_volume_backend: str | None | Unset = UNSET,
        running: bool | None = None,
        tags: builtins.list[str] | None = None,
        user_data_secret_name: str | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd`.

        :param cpu: Number of vCPUs, e.g. "2".
        :param description: Optional description.
        :param disk: Root disk size, e.g. "40Gi".
        :param image_key: Object key of an enabled image of that source, from the image catalog.
        :param image_source_ref: Name of the platform image source, from the image catalog.
        :param memory: Guest memory, e.g. "4Gi".
        :param name: VM name, a DNS label of at most 60 characters. With a `vm-` prefix, it is also the name the VM is reached by inside its environment.
        :param network_ports: The ports the guest serves. Only declared ports are reachable from the rest of the environment, and the VM gets a stable address (`vm-<name>`). Absent or empty declares none: the VM is closed to its environment until ports are declared.
        :param placement_group: The placement group to run in, `shared-pool` included. Absent takes the defaults, resolved by the platform when the VM is created and never written into the VM. A group that does not exist or that the organization may not use is refused with 422 `PLACEMENT_GROUP_NOT_USABLE`; a root disk that could only land on storage not serving the group with 422 `STORAGE_NOT_SERVING`.
        :param port_forward: Turn port forwarding on for this VM. Absent writes nothing into the spec, which reads as off. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
        :param root_disk_volume_backend: The volume backend of the root disk. Absent lets the platform choose (the environment, organization or platform default, else the cluster's default storage class). Fixed at creation.
        :param running: Whether the VM should be running after creation.
        :param tags: User-defined tags.
        :param user_data_secret_name: Name of a secret-manager entry holding cloud-init user-data. Consumed once at first boot, so it cannot be changed afterwards."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateVirtualMachineCrdRequestBody(
                        cpu=cpu,
                        description=description,
                        desktop=desktop,
                        disk=disk,
                        egress=egress,
                        image_key=image_key,
                        image_source_ref=image_source_ref,
                        memory=memory,
                        name=name,
                        network_ports=network_ports,
                        placement_group=placement_group,
                        port_forward=port_forward,
                        root_disk_volume_backend=root_disk_volume_backend,
                        running=running,
                        tags=tags,
                        user_data_secret_name=user_data_secret_name,
                        volume_backup=volume_backup,
                    ),
                    CreateVirtualMachineCrdRequestBody,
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

    def retrieve_image_catalog(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineImageCatalog:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, VirtualMachineImageCatalog)

    def list_tags(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagOptions:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, TagOptions)

    def retrieve(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineResponse:
        """`GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, VirtualMachineResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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

    def update_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        boot_disk: VirtualMachineBootDiskPatch
        | VirtualMachineBootDiskPatchParam
        | None
        | Unset = UNSET,
        boot_order: builtins.list[str] | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        media: t.Sequence[VirtualMachineMediaDto | VirtualMachineMediaDtoParam]
        | None
        | Unset = UNSET,
        network_ports: t.Sequence[VirtualMachinePortDto | VirtualMachinePortDtoParam]
        | None
        | Unset = UNSET,
        placement: PlacementEditDto | PlacementEditDtoParam | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
        remove_install_media: bool | None | Unset = UNSET,
        resources: VirtualMachineResourcesPatch
        | VirtualMachineResourcesPatchParam
        | None
        | Unset = UNSET,
        running: bool | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd`.

        :param boot_order: The boot order, replacing the spec's: `rootDisk`, `bootDisk`, `installer` or `media:<name>`, at most 5, distinct. It sets the boot precedence: boot-layout devices it leaves out still boot after it, in the built-in order. Staged. `[]` returns to the built-in order; absent leaves it untouched.
        :param description: Optional description.
        :param media: The ISO images attached as CD-ROMs (at most 2), replacing the spec's. Staged: applied at the next restart or start, each imported as soon as it is staged. `[]` removes them all; absent leaves them untouched. Images come from the media catalogue (`GET …/virtual-machines/{instance_id}/media-catalog`).
        :param network_ports: The ports the guest serves, replacing the declared ones. Only declared ports are reachable from the rest of the environment. Absent leaves the declaration untouched; an empty list closes every port. Takes effect within seconds, without a restart.
        :param port_forward: Turn port forwarding on (`true`) or off (`false`) for this VM. Absent leaves it untouched. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
        :param remove_install_media: Set to `true` to detach the installation media of a VM installed from an installer image. Takes effect at the next restart.
        :param running: Set to `true` to start the VM, `false` to stop it.
        :param tags: User-defined tags."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchVirtualMachineCrdRequestBody(
                        boot_disk=boot_disk,
                        boot_order=boot_order,
                        description=description,
                        egress=egress,
                        media=media,
                        network_ports=network_ports,
                        placement=placement,
                        port_forward=port_forward,
                        remove_install_media=remove_install_media,
                        resources=resources,
                        running=running,
                        tags=tags,
                        volume_backup=volume_backup,
                    ),
                    PatchVirtualMachineCrdRequestBody,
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

    def retrieve_media_catalog(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineImageCatalog:
        """`GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, VirtualMachineImageCatalog)

    def delete_pending_changes(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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

    def restart(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RestartVirtualMachineResponse:
        """`POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, RestartVirtualMachineResponse)

    def root_disk_release(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        volume_name: str,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ReleaseRootDiskResponse:
        """`POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release`.

        :param description: Optional description of the volume, at most 500 characters.
        :param volume_name: Name of the volume the root disk becomes: a lowercase DNS-1123 label of 1 to 57 characters, unique in the environment, not starting with `vm-` or `hfvol-`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ReleaseRootDiskRequestBody(
                        description=description,
                        volume_name=volume_name,
                    ),
                    ReleaseRootDiskRequestBody,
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
        return decode_response(response, ReleaseRootDiskResponse)


class VirtualMachinesWithRawResponse:
    """The methods of :class:`VirtualMachines`, returning an :class:`APIResponse`."""

    def __init__(self, resource: VirtualMachines) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.retrieve_image_catalog = to_raw_response_wrapper(
            resource.retrieve_image_catalog
        )
        self.list_tags = to_raw_response_wrapper(resource.list_tags)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
        self.retrieve_media_catalog = to_raw_response_wrapper(
            resource.retrieve_media_catalog
        )
        self.delete_pending_changes = to_raw_response_wrapper(
            resource.delete_pending_changes
        )
        self.restart = to_raw_response_wrapper(resource.restart)
        self.root_disk_release = to_raw_response_wrapper(resource.root_disk_release)

    @property
    def disks(self) -> VirtualMachinesDisksWithRawResponse:
        """The disks API."""
        return VirtualMachinesDisksWithRawResponse(self._resource.disks)
