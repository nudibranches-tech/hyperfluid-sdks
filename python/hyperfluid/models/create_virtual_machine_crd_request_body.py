# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateVirtualMachineCrdRequestBody(BaseModel):
    """The `CreateVirtualMachineCrdRequestBody` object."""

    cpu: str
    """Number of vCPUs, e.g. "2"."""

    disk: str
    """Root disk size, e.g. "40Gi"."""

    image_key: str
    """Object key of an enabled image of that source, from the image catalog."""

    image_source_ref: str
    """Name of the platform image source, from the image catalog."""

    memory: str
    """Guest memory, e.g. "4Gi"."""

    name: str
    """VM name, used as the CRD metadata.name. Must be a valid DNS label."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only)."""

    running: bool | None = None
    """Whether the VM should be running after creation."""

    tags: list[str] | None = None
    """User-defined tags (DB-only)."""

    user_data_secret_name: str | None | Unset = UNSET
    """Name of a secret-manager entry holding cloud-init user-data. Consumed
    once at first boot, so it cannot be changed afterwards."""


class _CreateVirtualMachineCrdRequestBodyParamRequired(t.TypedDict):
    cpu: str
    """Number of vCPUs, e.g. "2"."""

    disk: str
    """Root disk size, e.g. "40Gi"."""

    image_key: str
    """Object key of an enabled image of that source, from the image catalog."""

    image_source_ref: str
    """Name of the platform image source, from the image catalog."""

    memory: str
    """Guest memory, e.g. "4Gi"."""

    name: str
    """VM name, used as the CRD metadata.name. Must be a valid DNS label."""


class CreateVirtualMachineCrdRequestBodyParam(
    _CreateVirtualMachineCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateVirtualMachineCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description (DB-only)."""

    running: bool
    """Whether the VM should be running after creation."""

    tags: list[str]
    """User-defined tags (DB-only)."""

    user_data_secret_name: str | None
    """Name of a secret-manager entry holding cloud-init user-data. Consumed
    once at first boot, so it cannot be changed afterwards."""
