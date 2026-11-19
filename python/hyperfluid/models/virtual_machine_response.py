# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .install_media import InstallMedia
    from .virtual_machine_network_response import VirtualMachineNetworkResponse


@dataclasses.dataclass(kw_only=True)
class VirtualMachineResponse(BaseModel):
    """The `VirtualMachineResponse` object."""

    cpu: str

    created_at: datetime

    disk: str

    harbor_id: UUID

    id: UUID

    image_key: str

    image_source_ref: str

    memory: str

    name: str

    network: VirtualMachineNetworkResponse

    organization_id: UUID

    running: bool

    slug: str

    tags: list[str]

    updated_at: datetime

    capabilities: t.Any = None
    """Observed guest capabilities: which consoles are attached, whether the
    guest agent is connected, and the guest OS when it reports one. `None`
    until the operator has seen a `VirtualMachineInstance`."""

    conditions: t.Any = None

    description: str | None = None

    import_progress: int | None = None
    """Percentage of the root disk imported so far; present only while the
    import runs."""

    install_media: InstallMedia | None = None

    ip_address: str | None = None

    phase: str | None = None

    user_data_secret_name: str | None = None

    vmi_name: str | None = None
