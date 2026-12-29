# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_owner_dto import CodeOwnerDto
    from .code_profile_sharing_dto import CodeProfileSharingDto
    from .code_sandbox_size_dto import CodeSandboxSizeDto
    from .code_secret_ref_dto import CodeSecretRefDto
    from .code_secret_variable_dto import CodeSecretVariableDto
    from .code_variable_dto import CodeVariableDto
    from .skill_registry_ref_dto import SkillRegistryRefDto
    from .workload_egress import WorkloadEgress


@dataclasses.dataclass(kw_only=True)
class CodeProfileResponse(BaseModel):
    """The `CodeProfileResponse` object."""

    can_edit: bool
    """The caller may edit and delete it. Never for a managed profile."""

    display_name: str

    name: str

    secrets: list[CodeSecretVariableDto]

    sharing: CodeProfileSharingDto

    variables: list[CodeVariableDto]

    description: str | None = None

    docker: bool | None = None

    egress: WorkloadEgress | None = None

    idle_timeout_minutes: int | None = None

    managed_by: str | None = None
    """The platform feature that keeps this profile in sync itself. It is
    listed only on request (`include_managed`), and the update and delete
    routes refuse it (409 `PROFILE_MANAGED`). Absent on every other profile."""

    openrouter_key: CodeSecretRefDto | None = None

    owner: CodeOwnerDto | None = None

    service_account: str | None = None
    """The service account (by name) sessions run as; absent = one per
    session."""

    setup_script: str | None = None

    size: CodeSandboxSizeDto | None = None

    skill_registries: list[SkillRegistryRefDto] | None = None
    """The registries the profile's sessions mount."""
