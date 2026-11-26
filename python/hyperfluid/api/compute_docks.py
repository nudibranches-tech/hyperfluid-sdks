# this file is @generated
"""Compute docks API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AutoSuspendInput,
    ComputeDockCrdSpecResponse,
    ComputeDockResponse,
    ComputeEngineInput,
    ComputeEngineInputLiteral,
    CreateComputeDockCrdRequestBody,
    PartitionInput,
    PatchComputeDockCrdRequestBody,
    PatchComputeDockCrdResponse,
    SignComputeDockSshKeyRequest,
    SignComputeDockSshKeyResponse,
    VolumeBackupInput,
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
        AutoSuspendInputParam,
        PartitionInputParam,
        VolumeBackupInputParam,
    )


class AsyncComputeDocks(ApiBaseAsync):
    """Compute docks API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncComputeDocksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncComputeDocksWithRawResponse(self)

    async def ssh_sign(
        self,
        organization_id: UUID,
        compute_dock_id: UUID,
        *,
        public_key: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SignComputeDockSshKeyResponse:
        """`POST /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign`.

        :param public_key: The caller's SSH **public** key in OpenSSH authorized-keys format (e.g. `ssh-ed25519 AAAA... user@host`). Never a private key."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "compute_dock_id": encode_path_param(
                        "compute_dock_id", compute_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SignComputeDockSshKeyRequest(
                        public_key=public_key,
                    ),
                    SignComputeDockSshKeyRequest,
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
        return decode_response(response, SignComputeDockSshKeyResponse)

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
    ) -> ComputeDockResponse:
        """`GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/compute-docks/{instance_id}",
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
        return decode_response(response, ComputeDockResponse)

    async def retrieve_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ComputeDockCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd",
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
        return decode_response(response, ComputeDockCrdSpecResponse)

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
        """`DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd",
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
        auto_suspend: AutoSuspendInput | AutoSuspendInputParam | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        home_size: str | None | Unset = UNSET,
        partitions: t.Sequence[PartitionInput | PartitionInputParam]
        | None
        | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        version: str | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PatchComputeDockCrdResponse:
        """`PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`.

        :param description: Optional description (DB-only, not stored in CRD).
        :param enabled: Suspend (`false`) or resume (`true`) the cluster. `None` leaves it as-is.
        :param home_size: Replace the shared `/home` size (K8s `Quantity`). `None` leaves it as-is.
        :param partitions: Replace the partition set (full replace). `None` leaves it as-is; an empty array is rejected — a dock must keep at least one partition.  Note: dropping a name does NOT delete its NodeSet — the compute nodes keep running (and billing) until the operator prunes the now- unreferenced NodeSet on its own schedule. The response's `orphaned_partitions` lists every name this call dropped so the caller never mistakes "removed from spec" for "torn down".
        :param tags: User-defined tags (DB-only, not stored in CRD).
        :param version: Replace the Slinky image tag. `None` leaves it as-is."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchComputeDockCrdRequestBody(
                        auto_suspend=auto_suspend,
                        description=description,
                        enabled=enabled,
                        home_size=home_size,
                        partitions=partitions,
                        tags=tags,
                        version=version,
                        volume_backup=volume_backup,
                    ),
                    PatchComputeDockCrdRequestBody,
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
        return decode_response(response, PatchComputeDockCrdResponse)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ComputeDockResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks",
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
        return decode_response(response, list[ComputeDockResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        partitions: t.Sequence[PartitionInput | PartitionInputParam],
        accounting_enabled: bool | None = None,
        auto_suspend: AutoSuspendInput | AutoSuspendInputParam | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        enabled: bool | None = None,
        engine: ComputeEngineInput | ComputeEngineInputLiteral | None = None,
        home_size: str | None = None,
        home_storage_class: str | None | Unset = UNSET,
        login_enabled: bool | None = None,
        login_replicas: int | None = None,
        oci_jobs: bool | None = None,
        rest_api_enabled: bool | None = None,
        rest_api_replicas: int | None = None,
        tags: builtins.list[str] | None = None,
        version: str | None | Unset = UNSET,
        volume_backend: str | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ComputeDockResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd`.

        :param accounting_enabled: Whether to run `slurmdbd` accounting (`sacct` history). Off by default, and only honoured on a cluster whose operator is configured with an accounting database (ADR-0040).
        :param description: Optional description (DB-only, not stored in the CRD).
        :param enabled: When false, the operator suspends the cluster. Defaults to true.
        :param home_size: Shared `/home` volume size (K8s `Quantity`, e.g. `"20Gi"`).
        :param home_storage_class: RWX StorageClass for `/home`. Falls back to the operator default. Under the `Enforced` volume catalogue the class must belong to a backend granted to the environment (else 422); prefer `volume_backend`. Mutually exclusive with `volume_backend`.
        :param login_enabled: Whether to run an SSH login node. Defaults to true.
        :param login_replicas: Number of load-balanced login replicas.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param oci_jobs: Let jobs run inside their own OCI image via Pyxis/enroot (`srun --container-image=...`). Off by default (ADR-0041).
        :param partitions: Compute partitions. At least one is required.
        :param rest_api_enabled: Whether to run `slurmrestd` (REST submission). Defaults to true.
        :param rest_api_replicas: Number of `slurmrestd` replicas.
        :param tags: User-defined tags (DB-only, not stored in the CRD).
        :param version: Slinky image tag shared by all Slurm components. When omitted the operator uses its configured default.
        :param volume_backend: Volume backend (a `VolumeBackend` id, from `GET /organizations/{id}/volume-backends?product=ComputeDockHome`) for `/home`, which needs `ReadWriteMany`. Absent, the platform resolves the default when the dock is reconciled and nothing is stored. Mutually exclusive with `home_storage_class`; `403` when the backend is not granted to the environment, `422` when it is not ready or is not `ReadWriteMany`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateComputeDockCrdRequestBody(
                        accounting_enabled=accounting_enabled,
                        auto_suspend=auto_suspend,
                        description=description,
                        enabled=enabled,
                        engine=engine,
                        home_size=home_size,
                        home_storage_class=home_storage_class,
                        login_enabled=login_enabled,
                        login_replicas=login_replicas,
                        name=name,
                        oci_jobs=oci_jobs,
                        partitions=partitions,
                        rest_api_enabled=rest_api_enabled,
                        rest_api_replicas=rest_api_replicas,
                        tags=tags,
                        version=version,
                        volume_backend=volume_backend,
                        volume_backup=volume_backup,
                    ),
                    CreateComputeDockCrdRequestBody,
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
        return decode_response(response, ComputeDockResponse)


class AsyncComputeDocksWithRawResponse:
    """The methods of :class:`AsyncComputeDocks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncComputeDocks) -> None:
        self.ssh_sign = async_to_raw_response_wrapper(resource.ssh_sign)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)


class ComputeDocks(ApiBaseSync):
    """Compute docks API."""

    @property
    def with_raw_response(self) -> ComputeDocksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ComputeDocksWithRawResponse(self)

    def ssh_sign(
        self,
        organization_id: UUID,
        compute_dock_id: UUID,
        *,
        public_key: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SignComputeDockSshKeyResponse:
        """`POST /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign`.

        :param public_key: The caller's SSH **public** key in OpenSSH authorized-keys format (e.g. `ssh-ed25519 AAAA... user@host`). Never a private key."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "compute_dock_id": encode_path_param(
                        "compute_dock_id", compute_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SignComputeDockSshKeyRequest(
                        public_key=public_key,
                    ),
                    SignComputeDockSshKeyRequest,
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
        return decode_response(response, SignComputeDockSshKeyResponse)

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
    ) -> ComputeDockResponse:
        """`GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/compute-docks/{instance_id}",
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
        return decode_response(response, ComputeDockResponse)

    def retrieve_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ComputeDockCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd",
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
        return decode_response(response, ComputeDockCrdSpecResponse)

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
        """`DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd",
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
        auto_suspend: AutoSuspendInput | AutoSuspendInputParam | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        home_size: str | None | Unset = UNSET,
        partitions: t.Sequence[PartitionInput | PartitionInputParam]
        | None
        | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        version: str | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PatchComputeDockCrdResponse:
        """`PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`.

        :param description: Optional description (DB-only, not stored in CRD).
        :param enabled: Suspend (`false`) or resume (`true`) the cluster. `None` leaves it as-is.
        :param home_size: Replace the shared `/home` size (K8s `Quantity`). `None` leaves it as-is.
        :param partitions: Replace the partition set (full replace). `None` leaves it as-is; an empty array is rejected — a dock must keep at least one partition.  Note: dropping a name does NOT delete its NodeSet — the compute nodes keep running (and billing) until the operator prunes the now- unreferenced NodeSet on its own schedule. The response's `orphaned_partitions` lists every name this call dropped so the caller never mistakes "removed from spec" for "torn down".
        :param tags: User-defined tags (DB-only, not stored in CRD).
        :param version: Replace the Slinky image tag. `None` leaves it as-is."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchComputeDockCrdRequestBody(
                        auto_suspend=auto_suspend,
                        description=description,
                        enabled=enabled,
                        home_size=home_size,
                        partitions=partitions,
                        tags=tags,
                        version=version,
                        volume_backup=volume_backup,
                    ),
                    PatchComputeDockCrdRequestBody,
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
        return decode_response(response, PatchComputeDockCrdResponse)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ComputeDockResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks",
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
        return decode_response(response, list[ComputeDockResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        partitions: t.Sequence[PartitionInput | PartitionInputParam],
        accounting_enabled: bool | None = None,
        auto_suspend: AutoSuspendInput | AutoSuspendInputParam | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        enabled: bool | None = None,
        engine: ComputeEngineInput | ComputeEngineInputLiteral | None = None,
        home_size: str | None = None,
        home_storage_class: str | None | Unset = UNSET,
        login_enabled: bool | None = None,
        login_replicas: int | None = None,
        oci_jobs: bool | None = None,
        rest_api_enabled: bool | None = None,
        rest_api_replicas: int | None = None,
        tags: builtins.list[str] | None = None,
        version: str | None | Unset = UNSET,
        volume_backend: str | None | Unset = UNSET,
        volume_backup: VolumeBackupInput
        | VolumeBackupInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ComputeDockResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd`.

        :param accounting_enabled: Whether to run `slurmdbd` accounting (`sacct` history). Off by default, and only honoured on a cluster whose operator is configured with an accounting database (ADR-0040).
        :param description: Optional description (DB-only, not stored in the CRD).
        :param enabled: When false, the operator suspends the cluster. Defaults to true.
        :param home_size: Shared `/home` volume size (K8s `Quantity`, e.g. `"20Gi"`).
        :param home_storage_class: RWX StorageClass for `/home`. Falls back to the operator default. Under the `Enforced` volume catalogue the class must belong to a backend granted to the environment (else 422); prefer `volume_backend`. Mutually exclusive with `volume_backend`.
        :param login_enabled: Whether to run an SSH login node. Defaults to true.
        :param login_replicas: Number of load-balanced login replicas.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param oci_jobs: Let jobs run inside their own OCI image via Pyxis/enroot (`srun --container-image=...`). Off by default (ADR-0041).
        :param partitions: Compute partitions. At least one is required.
        :param rest_api_enabled: Whether to run `slurmrestd` (REST submission). Defaults to true.
        :param rest_api_replicas: Number of `slurmrestd` replicas.
        :param tags: User-defined tags (DB-only, not stored in the CRD).
        :param version: Slinky image tag shared by all Slurm components. When omitted the operator uses its configured default.
        :param volume_backend: Volume backend (a `VolumeBackend` id, from `GET /organizations/{id}/volume-backends?product=ComputeDockHome`) for `/home`, which needs `ReadWriteMany`. Absent, the platform resolves the default when the dock is reconciled and nothing is stored. Mutually exclusive with `home_storage_class`; `403` when the backend is not granted to the environment, `422` when it is not ready or is not `ReadWriteMany`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateComputeDockCrdRequestBody(
                        accounting_enabled=accounting_enabled,
                        auto_suspend=auto_suspend,
                        description=description,
                        enabled=enabled,
                        engine=engine,
                        home_size=home_size,
                        home_storage_class=home_storage_class,
                        login_enabled=login_enabled,
                        login_replicas=login_replicas,
                        name=name,
                        oci_jobs=oci_jobs,
                        partitions=partitions,
                        rest_api_enabled=rest_api_enabled,
                        rest_api_replicas=rest_api_replicas,
                        tags=tags,
                        version=version,
                        volume_backend=volume_backend,
                        volume_backup=volume_backup,
                    ),
                    CreateComputeDockCrdRequestBody,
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
        return decode_response(response, ComputeDockResponse)


class ComputeDocksWithRawResponse:
    """The methods of :class:`ComputeDocks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ComputeDocks) -> None:
        self.ssh_sign = to_raw_response_wrapper(resource.ssh_sign)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
