# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .code_profile_sharing_dto import (
        CodeProfileSharingDto,
        CodeProfileSharingDtoLiteral,
    )
    from .code_sandbox_size_dto import CodeSandboxSizeDto, CodeSandboxSizeDtoLiteral
    from .code_secret_ref_dto import CodeSecretRefDto, CodeSecretRefDtoParam
    from .code_secret_variable_dto import (
        CodeSecretVariableDto,
        CodeSecretVariableDtoParam,
    )
    from .code_variable_dto import CodeVariableDto, CodeVariableDtoParam
    from .skill_registry_ref_dto import SkillRegistryRefDto, SkillRegistryRefDtoParam
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class UpsertCodeProfileRequest(BaseModel):
    """The `UpsertCodeProfileRequest` object."""

    display_name: str

    sharing: CodeProfileSharingDto | CodeProfileSharingDtoLiteral

    description: str | None | Unset = UNSET

    docker: bool | None | Unset = UNSET

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    idle_timeout_minutes: int | None | Unset = UNSET

    name: str | None | Unset = UNSET
    """DNS label (`[a-z0-9-]`, at most 63). Required on create, ignored on
    update."""

    openrouter_key: CodeSecretRefDto | CodeSecretRefDtoParam | None | Unset = UNSET

    secrets: t.Sequence[CodeSecretVariableDto | CodeSecretVariableDtoParam] | None = (
        None
    )

    service_account: str | None | Unset = UNSET

    setup_script: str | None | Unset = UNSET

    size: CodeSandboxSizeDto | CodeSandboxSizeDtoLiteral | None | Unset = UNSET

    skill_registries: (
        t.Sequence[SkillRegistryRefDto | SkillRegistryRefDtoParam] | None | Unset
    ) = UNSET
    """Absent = the platform essentials and the environment's auto-attached
    registries, written out explicitly on the profile."""

    variables: t.Sequence[CodeVariableDto | CodeVariableDtoParam] | None = None


class _UpsertCodeProfileRequestParamRequired(t.TypedDict):
    display_name: str

    sharing: CodeProfileSharingDto | CodeProfileSharingDtoLiteral


class UpsertCodeProfileRequestParam(
    _UpsertCodeProfileRequestParamRequired, total=False
):
    """The JSON of :class:`UpsertCodeProfileRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    docker: bool | None

    egress: WorkloadEgress | WorkloadEgressParam | None

    idle_timeout_minutes: int | None

    name: str | None
    """DNS label (`[a-z0-9-]`, at most 63). Required on create, ignored on
    update."""

    openrouter_key: CodeSecretRefDto | CodeSecretRefDtoParam | None

    secrets: t.Sequence[CodeSecretVariableDto | CodeSecretVariableDtoParam]

    service_account: str | None

    setup_script: str | None

    size: CodeSandboxSizeDto | CodeSandboxSizeDtoLiteral | None

    skill_registries: t.Sequence[SkillRegistryRefDto | SkillRegistryRefDtoParam] | None
    """Absent = the platform essentials and the environment's auto-attached
    registries, written out explicitly on the profile."""

    variables: t.Sequence[CodeVariableDto | CodeVariableDtoParam]
