# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .skill_registry_ref_dto import SkillRegistryRefDto, SkillRegistryRefDtoParam
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam
    from .workload_egress import WorkloadEgress, WorkloadEgressParam
    from .workstation_repository_input import (
        WorkstationRepositoryInput,
        WorkstationRepositoryInputParam,
    )


@dataclasses.dataclass(kw_only=True)
class CreateDevWorkstationRequest(BaseModel):
    """The `CreateDevWorkstationRequest` object."""

    harbor_id: UUID

    name: str

    repo_url: str

    additional_repositories: (
        t.Sequence[WorkstationRepositoryInput | WorkstationRepositoryInputParam] | None
    ) = None
    """Repositories cloned alongside the primary one, each into its own directory
    under `/workspace`. Every entry must use the same `repo_provider` as the
    primary: one SCM credential covers the whole workstation."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    inference_model: str | None | Unset = UNSET
    """Provider-qualified opencode model id the agent defaults to, e.g.
    `<provider>/<model>`. When omitted,
    the workstation entrypoint's curated default for the provider applies."""

    inference_provider: str | None | Unset = UNSET
    """Inference provider for the agent: `sapience` (in-cluster LLMaaS, default),
    `openrouter` (external), or `claude` (Claude Code as the workstation
    agent, Anthropic API). Omitted/empty falls back to `sapience`."""

    oci_enabled: bool | None | Unset = UNSET
    """Run a Docker engine in the workstation. Omitted takes the platform default;
    `false` opts this workstation out."""

    oci_store_size: str | None | Unset = UNSET
    """Optional size of the Block PVC for the OCI store (e.g. "20Gi"). Defaults to
    "20Gi" when oci_enabled is true and size is unset. Only used when enabled."""

    opencode_anthropic: bool | None | Unset = UNSET
    """With `inference_provider: claude` and a key: the workstation's opencode
    (the agent chat) also answers, through opencode's native `anthropic`
    provider, on that key; `inference_model` is then an Anthropic model id.
    Refused with any other provider or without a key. Omitted is off."""

    openrouter_key_secret_id: UUID | None | Unset = UNSET
    """Id of a Passe Partout secret of type `plaintext` holding the external
    provider API key (`sk-or-...` for OpenRouter, `sk-ant-...` for Claude).
    Required when `inference_provider` is `openrouter`; optional for
    `claude` (without it the user signs in interactively in the TUI)."""

    repo_provider: str | None | Unset = UNSET
    """SCM provider: `github` (external, default), `gitlab` (external) or
    `forgejo` (in-cluster forge). `gitlab` covers gitlab.com and a
    self-managed instance alike; which one is decided by the instance URL on
    the `scm_secret_id` credential, not here."""

    repo_ref: str | None | Unset = UNSET

    restore_workspace_from: str | None | Unset = UNSET
    """A restore point (`GET /volume-backups`) of a workspace to start the new workstation's
    `/workspace` volume from. The restore is started before the workstation
    and holds the volume until it is done. The caller must own the point, or hold
    `volume_backup:manage_workspaces` (audited), and hold `volume_backup:restore`. `409`
    when the point is not complete."""

    scm_secret_id: UUID | None | Unset = UNSET
    """Id of a Passe Partout secret of type `scm_credential` holding the git token.
    Required for `github` and `gitlab`, where it also carries the instance URL
    that identifies a self-managed GitLab; omit for an in-cluster `forgejo`
    workstation — the platform mints a token from the owner's OIDC identity."""

    service_account_id: UUID | None | Unset = UNSET
    """Id of a Hyperfluid Service-Account to authenticate hfctl with inside the
    workstation pod. When set, the platform resolves the SA credentials and
    mounts them at /run/secrets/hfctl/sa.json. Optional."""

    skill_registries: (
        t.Sequence[SkillRegistryRefDto | SkillRegistryRefDtoParam] | None
    ) = None
    """Skill registries to attach, by name + scope. Harbor-scoped
    entries must already exist in this harbor; platform ones are the stock
    registries the chart installs."""

    template_ref: str | None | Unset = UNSET
    """Name of a workstation template to build the environment from. The template
    is read at creation: its base image and setup script are copied into the
    workstation. When absent, the workstation uses the platform default base, no
    extra setup."""

    template_version: str | None | Unset = UNSET
    """Template version to pin. When set alongside `template_ref`, the resolve
    step checks that the template's version matches this value. When absent,
    the current version is used and recorded."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None | Unset = UNSET


class _CreateDevWorkstationRequestParamRequired(t.TypedDict):
    harbor_id: UUID

    name: str

    repo_url: str


class CreateDevWorkstationRequestParam(
    _CreateDevWorkstationRequestParamRequired, total=False
):
    """The JSON of :class:`CreateDevWorkstationRequest` as a dict, keyed by its JSON names: methods take either."""

    additional_repositories: t.Sequence[
        WorkstationRepositoryInput | WorkstationRepositoryInputParam
    ]
    """Repositories cloned alongside the primary one, each into its own directory
    under `/workspace`. Every entry must use the same `repo_provider` as the
    primary: one SCM credential covers the whole workstation."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    inference_model: str | None
    """Provider-qualified opencode model id the agent defaults to, e.g.
    `<provider>/<model>`. When omitted,
    the workstation entrypoint's curated default for the provider applies."""

    inference_provider: str | None
    """Inference provider for the agent: `sapience` (in-cluster LLMaaS, default),
    `openrouter` (external), or `claude` (Claude Code as the workstation
    agent, Anthropic API). Omitted/empty falls back to `sapience`."""

    oci_enabled: bool | None
    """Run a Docker engine in the workstation. Omitted takes the platform default;
    `false` opts this workstation out."""

    oci_store_size: str | None
    """Optional size of the Block PVC for the OCI store (e.g. "20Gi"). Defaults to
    "20Gi" when oci_enabled is true and size is unset. Only used when enabled."""

    opencode_anthropic: bool | None
    """With `inference_provider: claude` and a key: the workstation's opencode
    (the agent chat) also answers, through opencode's native `anthropic`
    provider, on that key; `inference_model` is then an Anthropic model id.
    Refused with any other provider or without a key. Omitted is off."""

    openrouter_key_secret_id: UUID | None
    """Id of a Passe Partout secret of type `plaintext` holding the external
    provider API key (`sk-or-...` for OpenRouter, `sk-ant-...` for Claude).
    Required when `inference_provider` is `openrouter`; optional for
    `claude` (without it the user signs in interactively in the TUI)."""

    repo_provider: str | None
    """SCM provider: `github` (external, default), `gitlab` (external) or
    `forgejo` (in-cluster forge). `gitlab` covers gitlab.com and a
    self-managed instance alike; which one is decided by the instance URL on
    the `scm_secret_id` credential, not here."""

    repo_ref: str | None

    restore_workspace_from: str | None
    """A restore point (`GET /volume-backups`) of a workspace to start the new workstation's
    `/workspace` volume from. The restore is started before the workstation
    and holds the volume until it is done. The caller must own the point, or hold
    `volume_backup:manage_workspaces` (audited), and hold `volume_backup:restore`. `409`
    when the point is not complete."""

    scm_secret_id: UUID | None
    """Id of a Passe Partout secret of type `scm_credential` holding the git token.
    Required for `github` and `gitlab`, where it also carries the instance URL
    that identifies a self-managed GitLab; omit for an in-cluster `forgejo`
    workstation — the platform mints a token from the owner's OIDC identity."""

    service_account_id: UUID | None
    """Id of a Hyperfluid Service-Account to authenticate hfctl with inside the
    workstation pod. When set, the platform resolves the SA credentials and
    mounts them at /run/secrets/hfctl/sa.json. Optional."""

    skill_registries: t.Sequence[SkillRegistryRefDto | SkillRegistryRefDtoParam]
    """Skill registries to attach, by name + scope. Harbor-scoped
    entries must already exist in this harbor; platform ones are the stock
    registries the chart installs."""

    template_ref: str | None
    """Name of a workstation template to build the environment from. The template
    is read at creation: its base image and setup script are copied into the
    workstation. When absent, the workstation uses the platform default base, no
    extra setup."""

    template_version: str | None
    """Template version to pin. When set alongside `template_ref`, the resolve
    step checks that the template's version matches this value. When absent,
    the current version is used and recorded."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None
